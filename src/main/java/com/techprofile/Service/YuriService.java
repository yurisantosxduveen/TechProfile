package com.techprofile.Service;

import com.techprofile.DTO.YuriDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class YuriService {

    public List<YuriDTO> yuri() {
        return List.of(
                new YuriDTO(
                        "Yuri Oliveira Santos",
                        19,
                        "yuriviblation@gmail.com",
                        "Engenharia de Software")
        );
    }
}
