package com.idgs12.division.divisionms.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.idgs12.division.divisionms.entity.DivisionEntity;
import com.idgs12.division.divisionms.services.DivisionService;

@RestController
@RequestMapping("/api/divisiones")
@CrossOrigin(origins = "*")
public class DivisionController {

    @Autowired
    private DivisionService divisionService;

    // Obtener división por ID
    @GetMapping("/{id}")
    public ResponseEntity<DivisionEntity> obtenerPorId(@PathVariable Long id) {
        Optional<DivisionEntity> division = divisionService.obtenerPorId(id);
        if (division.isPresent()) {
            return new ResponseEntity<>(division.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // CREAR
    @PostMapping
    public ResponseEntity<DivisionEntity> crear(@RequestBody DivisionEntity division) {
        DivisionEntity nuevaDivision = divisionService.crear(division);
        return new ResponseEntity<>(nuevaDivision, HttpStatus.CREATED);
    }

    // VISUALIZAR TODAS
    @GetMapping
    public ResponseEntity<List<DivisionEntity>> listar() {
        List<DivisionEntity> divisiones = divisionService.listar();
        return new ResponseEntity<>(divisiones, HttpStatus.OK);
    }

    // Obtener divisiones por lista de IDs
    @PostMapping("/by-ids")
    public ResponseEntity<List<DivisionEntity>> obtenerPorIds(@RequestBody List<Long> ids) {
        List<DivisionEntity> divisiones = divisionService.obtenerPorIds(ids);
        return new ResponseEntity<>(divisiones, HttpStatus.OK);
    }

    // HABILITAR
    @PutMapping("/habilitar/{id}")
    public ResponseEntity<DivisionEntity> habilitar(@PathVariable Long id) {
        DivisionEntity division = divisionService.habilitar(id);
        return new ResponseEntity<>(division, HttpStatus.OK);
    }

    // DESHABILITAR
    @PutMapping("/deshabilitar/{id}")
    public ResponseEntity<DivisionEntity> deshabilitar(@PathVariable Long id) {
        DivisionEntity division = divisionService.deshabilitar(id);
        return new ResponseEntity<>(division, HttpStatus.OK);
    }

    // EDITAR
    @PutMapping("/{id}")
    public ResponseEntity<DivisionEntity> editar(@PathVariable Long id, @RequestBody DivisionEntity division) {
        DivisionEntity divisionEditada = divisionService.editar(id, division);
        return new ResponseEntity<>(divisionEditada, HttpStatus.OK);
    }
}