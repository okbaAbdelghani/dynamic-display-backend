package com.askme.pakmanager.controller;

import com.askme.pakmanager.model.Layout;
import com.askme.pakmanager.service.LayoutService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/layouts")
public class LayoutController {

    private final LayoutService layoutService;

    public LayoutController(LayoutService layoutService) {
        this.layoutService = layoutService;
    }

    @GetMapping
    public List<Layout> getAll() {
        return layoutService.getAll();
    }

    @GetMapping("/{id}")
    public Layout getById(@PathVariable Long id) {
        return layoutService.getById(id);
    }

    @PostMapping
    public Layout save(@RequestBody Layout layout) {
        return layoutService.save(layout);
    }

    @PutMapping("/{id}")
    public Layout update(@PathVariable Long id, @RequestBody Layout layout) {
        layout.setId(id);
        return layoutService.save(layout);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        layoutService.deleteById(id);
    }
}
