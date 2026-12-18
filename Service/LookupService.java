package com.pup.taguig.Service;

import java.util.List;

import com.pup.taguig.DTO.*;

public interface LookupService {
	public List<OptionDTO> retrieveAllStatuses();

    public List<OptionDTO> retrieveAllCategories();

    public List<OptionDTO> retrieveAllTags();
}
