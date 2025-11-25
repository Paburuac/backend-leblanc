package com.cafeleblanc.backend.service;

import com.cafeleblanc.backend.model.Ingrediente;
import com.cafeleblanc.backend.repository.IngredienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IngredienteService {

    private final IngredienteRepository ingredienteRepository;

    public List<Ingrediente> listar() {
        return ingredienteRepository.findAll();
    }

    @SuppressWarnings("null") // ← elimina el warning de null-safety
    public Ingrediente actualizarStock(Long id, Integer nuevoStock) {
        Ingrediente ing = ingredienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingrediente no encontrado"));
        ing.setStock(nuevoStock);
        return ingredienteRepository.save(ing);
    }

    @SuppressWarnings("null") // ← elimina el warning de null-safety
    public Ingrediente ordenarMas(Long id, Integer cantidad) {
        Ingrediente ing = ingredienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingrediente no encontrado"));
        ing.setStock(ing.getStock() + cantidad);
        return ingredienteRepository.save(ing);
    }
}
