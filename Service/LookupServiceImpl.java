package com.pup.taguig.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pup.taguig.DTO.OptionDTO;
import com.pup.taguig.Model.Category;
import com.pup.taguig.Model.Status;
import com.pup.taguig.Model.Tag;
import com.pup.taguig.Repository.CategoryMapper;
import com.pup.taguig.Repository.StatusMapper;
import com.pup.taguig.Repository.TagMapper;

@Service
public class LookupServiceImpl implements LookupService {
	@Autowired
    StatusMapper statusMapper;

    @Autowired
    CategoryMapper categoryMapper;

    @Autowired
    TagMapper tagMapper;

    @Override
    public List<OptionDTO> retrieveAllStatuses() {

        List<Status> statuses = statusMapper.findAll();
        List<OptionDTO> dto = new ArrayList<OptionDTO>();

        for(Status status : statuses) {

            OptionDTO response = new OptionDTO();

            response.setId(status.getId());
            response.setName(status.getName());

            dto.add(response);
        }

        return dto;
    }

    @Override
    public List<OptionDTO> retrieveAllCategories() {

        List<Category> categories = categoryMapper.findAll();
        List<OptionDTO> dto = new ArrayList<OptionDTO>();

        for(Category category : categories) {

            OptionDTO response = new OptionDTO();

            response.setId(category.getId());
            response.setName(category.getName());

            dto.add(response);
        }

        return dto;
    }

    @Override
    public List<OptionDTO> retrieveAllTags() {

        List<Tag> tags = tagMapper.findAll();
        List<OptionDTO> dto = new ArrayList<OptionDTO>();

        for(Tag tag : tags) {

            OptionDTO response = new OptionDTO();

            response.setId(tag.getId());
            response.setName(tag.getName());

            dto.add(response);
        }

        return dto;
    }

}
