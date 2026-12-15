package com.techprofile.Controller;

import com.techprofile.DTO.YuriDTO;
import com.techprofile.Service.YuriService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/Yuri")
public class YuriController {

    private final YuriService yuriService;

    public YuriController(YuriService yuriService) {
        this.yuriService = yuriService;
    }

    @GetMapping
    public List<YuriDTO> yuri() {
        return yuriService.yuri();
    }

}
