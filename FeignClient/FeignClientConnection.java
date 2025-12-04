package mx.edu.list.uteq.divisiones_service.FeignClient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import mx.edu.list.uteq.divisiones_service.entity.DivisionEntity;

@FeignClient(name = "divisiones-service")
public interface FeignClientConnection {

    @GetMapping("/divisiones")
    List<DivisionEntity> findAll();
}
