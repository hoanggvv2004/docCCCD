package com.example.frontend_service.controller;

import com.example.frontend_service.dto.TemplateDefinitionDto;
import com.example.frontend_service.dto.TemplateStatsDto;
import com.example.frontend_service.dto.TemplateTimeStatsDto;
import com.example.frontend_service.service.TemplateApiClient;
import com.example.frontend_service.service.TemplateStatsApiClient;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.util.StringUtils;

@Controller
public class TemplatePageController {

    private final TemplateApiClient apiClient;
    private final TemplateStatsApiClient statsApiClient;

    public TemplatePageController(TemplateApiClient apiClient, TemplateStatsApiClient statsApiClient) {
        this.apiClient = apiClient;
        this.statsApiClient = statsApiClient;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/home";
    }

    @GetMapping("/templates")
    public String templates(Model model) {
        try {
            List<TemplateDefinitionDto> templates = apiClient.findAll();
            model.addAttribute("templates", templates);
        } catch (Exception ex) {
            model.addAttribute("templates", Collections.emptyList());
            model.addAttribute("errorMessage", "Không thể tải danh sách mẫu từ mau-service: " + ex.getMessage());
        }
        return "template-list";
    }

    @GetMapping("/templates/create")
    public String createTemplate(Model model) {
        model.addAttribute("template", new TemplateDefinitionDto());
        return "template-create";
    }

    @GetMapping("/templates/edit/{id}")
    public String editTemplate(@PathVariable Long id, Model model) {
        try {
            TemplateDefinitionDto template = apiClient.findById(id);
            model.addAttribute("template", template);
        } catch (Exception ex) {
            // backend may be unreachable or returned error — fall back to empty template and show message
            model.addAttribute("template", new TemplateDefinitionDto());
            model.addAttribute("errorMessage", "Không thể tải dữ liệu mẫu từ dịch vụ backend: " + ex.getMessage());
        }
        return "template-edit";
    }

    // debug page: render edit JSP with an empty template (bypass backend) to test view rendering
    @GetMapping("/templates/edit-test")
    public String editTest(Model model) {
        model.addAttribute("template", new TemplateDefinitionDto());
        model.addAttribute("errorMessage", "(debug) rendering edit page with empty template");
        return "template-edit";
    }

    // debug API proxy: return raw template DTO fetched from backend (useful to check deserialization)
    @GetMapping("/templates/raw/{id}")
    @ResponseBody
    public TemplateDefinitionDto rawTemplate(@PathVariable Long id) {
        return apiClient.findById(id);
    }

    @GetMapping("/templates/stats")
    public String stats(Model model) {
        try {
            TemplateStatsDto summary = statsApiClient.getSummaryStats();
            model.addAttribute("summary", summary);
        } catch (Exception ex) {
            model.addAttribute("errorMessage", "Không thể tải thống kê tổng quan từ tkmau-service: " + ex.getMessage());
        }
        return "stats";
    }

    @GetMapping("/templates/stats/time")
    public String timeStats(@RequestParam(defaultValue = "day") String period,
            Model model) {
        try {
            TemplateTimeStatsDto timeStats = statsApiClient.getTimeStats(period);
            model.addAttribute("timeStats", timeStats);
            model.addAttribute("period", period);
        } catch (Exception ex) {
            model.addAttribute("errorMessage", "Không thể tải thống kê theo thời gian từ tkmau-service: " + ex.getMessage());
            model.addAttribute("period", period);
        }
        return "stats-time";
    }

    @GetMapping("/templates/stats/search")
    public String searchStats(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) Integer minFields,
            @RequestParam(required = false) Integer maxFields,
            @RequestParam(required = false) String createdFrom,
            @RequestParam(required = false) String createdTo,
            Model model) {
        try {
            String normalizedFrom = normalizeDateTime(createdFrom);
            String normalizedTo = normalizeDateTime(createdTo);
            boolean hasFilter = StringUtils.hasText(name)
                    || StringUtils.hasText(description)
                    || minFields != null
                    || maxFields != null
                    || StringUtils.hasText(normalizedFrom)
                    || StringUtils.hasText(normalizedTo);
            List<TemplateDefinitionDto> searchResults = hasFilter
                    ? statsApiClient.searchTemplates(name, description, minFields, maxFields, normalizedFrom, normalizedTo)
                    : Collections.emptyList();

            model.addAttribute("searchResults", searchResults);
            model.addAttribute("hasFilter", hasFilter);
            model.addAttribute("name", name);
            model.addAttribute("description", description);
            model.addAttribute("minFields", minFields);
            model.addAttribute("maxFields", maxFields);
            model.addAttribute("createdFrom", createdFrom);
            model.addAttribute("createdTo", createdTo);
        } catch (Exception ex) {
            model.addAttribute("errorMessage", "Không thể tải dữ liệu tìm kiếm/lọc từ tkmau-service: " + ex.getMessage());
        }
        return "stats-search";
    }

    private String normalizeDateTime(String value) {
        if (!StringUtils.hasText(value)) {
            return null;
        }
        String trimmed = value.trim();
        // HTML datetime-local usually sends yyyy-MM-ddTHH:mm; API expects ISO date-time.
        if (trimmed.length() == 16) {
            return trimmed + ":00";
        }
        return trimmed;
    }

    @GetMapping("/templates/video-ocr")
    public String videoOcr() {
        return "video-ocr";
    }

    @PostMapping("/templates/delete")
    public String deleteTemplate(@RequestParam Long id) {
        apiClient.delete(id);
        return "redirect:/templates";
    }

    @PostMapping("/templates/save")
    public String saveTemplate(@ModelAttribute TemplateDefinitionDto template) {
        if (template.getId() == null) {
            apiClient.create(template);
        } else {
            apiClient.update(template.getId(), template);
        }
        return "redirect:/templates";
    }
}
