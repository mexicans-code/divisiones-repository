package com.idgs12.division.divisionms.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.idgs12.division.divisionms.entity.DivisionEntity;
import com.idgs12.division.divisionms.repository.DivisionRepository;
import lombok.NonNull;

@Service
public class DivisionService {

    @Autowired
    private DivisionRepository divisionRepository;

    // CREAR

    public DivisionEntity crear(DivisionEntity division) {
        return divisionRepository.save(division);
    }

    // LISTAR
    public List<DivisionEntity> listar() {
        return divisionRepository.findAll();
    }

    /**
     * Habilitar una división
     * 
     * @author María Fernanda Rosas Briones
     */
    // HABILITAR
    public DivisionEntity habilitar(Long id) {
        Optional<DivisionEntity> divisionExistente = divisionRepository.findById(id);

        if (divisionExistente.isPresent()) {
            DivisionEntity division = divisionExistente.get();
            division.setEstado(true);
            return divisionRepository.save(division);
        } else {
            throw new RuntimeException("División no encontrada con ID: " + id);
        }
    }

    // DESHABILITAR
    public DivisionEntity deshabilitar(Long id) {
        Optional<DivisionEntity> divisionExistente = divisionRepository.findById(id);

        if (divisionExistente.isPresent()) {
            DivisionEntity division = divisionExistente.get();
            division.setEstado(false);
            return divisionRepository.save(division);
        } else {
            throw new RuntimeException("División no encontrada con ID: " + id);
        }
    }

    // EDITAR
    public DivisionEntity editar(Long id, DivisionEntity divisionActualizada) {
        Optional<DivisionEntity> divisionExistente = divisionRepository.findById(id);

        if (divisionExistente.isPresent()) {
            DivisionEntity division = divisionExistente.get();
            division.setNombre(divisionActualizada.getNombre());
            division.setEstado(divisionActualizada.isEstado());
            return divisionRepository.save(division);
        } else {
            throw new RuntimeException("División no encontrada con ID: " + id);
        }
    }

    public Optional<DivisionEntity> obtenerPorId(Long id) {
        return divisionRepository.findById(id);
    }

    public List<DivisionEntity> obtenerPorIds(List<Long> ids) {
        return divisionRepository.findAllById(ids);
    }

}
