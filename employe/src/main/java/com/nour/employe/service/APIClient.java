package com.nour.employe.service;

import com.nour.employe.dto.PosteDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:9090", value = "POSTE")
@FeignClient(name = "poste")
//@FeignClient(name = "poste",fallback = DeptFallBack.class)
public interface APIClient {
    @GetMapping("api/poste/{poste-code}")
    PosteDto getPosByCode(@PathVariable("poste-code")String posteCode);
}
