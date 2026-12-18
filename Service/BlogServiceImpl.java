package com.pup.taguig.Service;

import java.util.ArrayList;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.safety.Safelist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pup.taguig.DTO.BlogDetailResponseDTO;
import com.pup.taguig.DTO.BlogListResponseDTO;
import com.pup.taguig.DTO.BlogRequestDTO;
import com.pup.taguig.DTO.OptionDTO;
import com.pup.taguig.DTO.PageResponseDTO;
import com.pup.taguig.Exceptions.BadRequestException;
import com.pup.taguig.Exceptions.NotFoundException;
import com.pup.taguig.Model.Blog;
import com.pup.taguig.Model.Tag;
import com.pup.taguig.Repository.BlogMapper;
import com.pup.taguig.Repository.CategoryMapper;
import com.pup.taguig.Repository.TagMapper;
import com.pup.taguig.Repository.UserMapper;

@Service
public class BlogServiceImpl implements BlogService {
	@Autowired
    BlogMapper blogMapper;

    @Autowired
    UserMapper userMapper;

    @Autowired
    CategoryMapper categoryMapper;

    @Autowired
    TagMapper tagMapper;

    private static final int PAGE_SIZE = 9;

    @Override
    public PageResponseDTO<BlogListResponseDTO> retrieveBlogs(String q, Long authorId, Long categoryId, Long tagId, int page) {

        if(page < 1) {
            page = 1;
        }

        if(q != null) {
            q = q.trim();
        }

        int offset = (page - 1) * PAGE_SIZE;

        List<Blog> blogs = blogMapper.findAll(q, authorId, categoryId, tagId, PAGE_SIZE, offset);
        int totalItems = blogMapper.countAll(q, authorId, categoryId, tagId);
        int totalPages = (totalItems + PAGE_SIZE - 1) / PAGE_SIZE;

        List<BlogListResponseDTO> items = new ArrayList<BlogListResponseDTO>();

        for(Blog blog : blogs) {

            BlogListResponseDTO response = new BlogListResponseDTO();

            response.setId(blog.getId());
            response.setTitle(blog.getTitle());
            response.setDescription(cutDescription(blog.getDescription()));
            response.setAuthorId(blog.getUserId());
            response.setAuthorName(blog.getAuthorName());
            response.setCategoryId(blog.getCategoryId());
            response.setCategoryName(blog.getCategoryName());
            response.setCreatedAt(blog.getCreatedAt());

            items.add(response);
        }

        PageResponseDTO<BlogListResponseDTO> response = new PageResponseDTO<BlogListResponseDTO>();

        response.setItems(items);
        response.setPage(page);
        response.setTotalPages(totalPages);
        response.setTotalItems(totalItems);

        return response;
    }

    @Override
    public BlogDetailResponseDTO retrieveBlogById(Long id) {

        Blog blog = blogMapper.findById(id);

        if(blog == null) {
            throw new NotFoundException("Blog not found");
        }

        List<Tag> tags = tagMapper.findByBlogId(id);
        List<OptionDTO> tagDtos = new ArrayList<OptionDTO>();

        for(Tag tag : tags) {

            OptionDTO option = new OptionDTO();

            option.setId(tag.getId());
            option.setName(tag.getName());

            tagDtos.add(option);
        }

        BlogDetailResponseDTO response = new BlogDetailResponseDTO();

        response.setId(blog.getId());
        response.setTitle(blog.getTitle());
        response.setDescription(blog.getDescription());
        response.setBody(blog.getBody());
        response.setAuthorId(blog.getUserId());
        response.setAuthorName(blog.getAuthorName());
        response.setCategoryId(blog.getCategoryId());
        response.setCategoryName(blog.getCategoryName());
        response.setTags(tagDtos);
        response.setCreatedAt(blog.getCreatedAt());

        return response;
    }

    @Override
    @Transactional
    public BlogDetailResponseDTO addBlog(BlogRequestDTO request) {

        String cleanBody = checkRequest(request, null);

        Blog blog = new Blog();

        blog.setUserId(request.getUserId());
        blog.setCategoryId(request.getCategoryId());
        blog.setTitle(request.getTitle().trim());
        blog.setDescription(cleanDescription(request.getDescription()));
        blog.setBody(cleanBody);

        blogMapper.insert(blog);

        saveTags(blog.getId(), request.getTagIds());

        return retrieveBlogById(blog.getId());
    }

    @Override
    @Transactional
    public BlogDetailResponseDTO updateBlog(Long id, BlogRequestDTO request) {

        Blog existing = blogMapper.findById(id);

        if(existing == null) {
            throw new NotFoundException("Blog not found");
        }

        String cleanBody = checkRequest(request, existing.getUserId());

        Blog blog = new Blog();

        blog.setId(id);
        blog.setUserId(request.getUserId());
        blog.setCategoryId(request.getCategoryId());
        blog.setTitle(request.getTitle().trim());
        blog.setDescription(cleanDescription(request.getDescription()));
        blog.setBody(cleanBody);

        blogMapper.update(blog);

        // the tags are replaced on every edit
        blogMapper.deleteBlogTags(id);
        saveTags(id, request.getTagIds());

        return retrieveBlogById(id);
    }

    @Override
    public void deleteBlog(Long id) {

        Blog blog = blogMapper.findById(id);

        if(blog == null) {
            throw new NotFoundException("Blog not found");
        }

        blogMapper.softDelete(id);
    }

    // checks author, category, tags and body, returns the cleaned body
    // oldAuthorId is null when creating. When editing, the old author may already be in Trash and that is OK
    private String checkRequest(BlogRequestDTO request, Long oldAuthorId) {

        boolean authorChanged = oldAuthorId == null || !oldAuthorId.equals(request.getUserId());

        if(authorChanged && userMapper.findById(request.getUserId()) == null) {
            throw new BadRequestException("userId", "Author not found");
        }

        if(request.getCategoryId() != null && categoryMapper.findById(request.getCategoryId()) == null) {
            throw new BadRequestException("categoryId", "Category not found");
        }

        if(request.getTagIds() != null) {
            for(Long tagId : request.getTagIds()) {
                if(tagId == null || tagMapper.findById(tagId) == null) {
                    throw new BadRequestException("tagIds", "Tag not found: " + tagId);
                }
            }
        }

        String cleanBody = cleanHtml(request.getBody());

        // for example the body was only a script tag, or an empty editor like <p><br></p>
        if(Jsoup.parse(cleanBody).text().trim().isEmpty()) {
            throw new BadRequestException("body", "Body is required");
        }

        return cleanBody;
    }

    private void saveTags(Long blogId, List<Long> tagIds) {

        if(tagIds == null) {
            return;
        }

        List<Long> saved = new ArrayList<Long>();

        for(Long tagId : tagIds) {

            // skip a tag that was sent two times
            if(saved.contains(tagId)) {
                continue;
            }

            blogMapper.insertBlogTag(blogId, tagId);
            saved.add(tagId);
        }
    }

    // removes unsafe html (script, onclick, javascript: links and so on)
    private String cleanHtml(String html) {

        Safelist safelist = Safelist.relaxed();
        safelist.addTags("s", "del");
        safelist.addEnforcedAttribute("a", "rel", "nofollow noopener noreferrer");

        Document.OutputSettings settings = new Document.OutputSettings();
        settings.prettyPrint(false);

        return Jsoup.clean(html, "", safelist, settings);
    }

    private String cleanDescription(String description) {

        if(description == null || description.trim().isEmpty()) {
            return null;
        }

        return description.trim();
    }

    // the card shows about 90 characters
    private String cutDescription(String description) {

        if(description == null) {
            return null;
        }

        if(description.length() > 90) {
            return description.substring(0, 90) + "...";
        }

        return description;
    }

}
