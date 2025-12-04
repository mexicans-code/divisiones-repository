package com.idgs12.division.divisionms.FeignClient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.idgs12.division.divisionms.entity.DivisionEntity;

@FeignClient(name = "divisionms")
public interface FeignClientConnection {

    @GetMapping("/divisiones")
    List<DivisionEntity> findAll();
}
