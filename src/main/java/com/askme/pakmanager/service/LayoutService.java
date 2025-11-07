package com.askme.pakmanager.service;

import com.askme.pakmanager.model.Layout;
import com.askme.pakmanager.repository.LayoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LayoutService {
    @Autowired
    private final LayoutRepository layoutRepository;

    public LayoutService(LayoutRepository layoutRepository) {
        this.layoutRepository = layoutRepository;
    }

    public List<Layout> getAll() {
        return layoutRepository.findAll();
    }

    public Layout getById(Long id) {
        return layoutRepository.findById(id).orElse(null);
    }

    public Layout save(Layout layout) {
        if (layout.getId() != null) {
            Layout existing = layoutRepository.findById(layout.getId())
                    .orElse(null);
            assert existing != null;
            existing.setName(layout.getName());
            existing.setContent(layout.getContent());
            return layoutRepository.save(existing);
        } else  {
            return layoutRepository.save(layout);
        }
    }

    public void deleteById(Long id) {
        layoutRepository.deleteById(id);
    }
}
