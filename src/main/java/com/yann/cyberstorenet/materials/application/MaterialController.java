package com.yann.cyberstorenet.materials.application;

import com.yann.cyberstorenet.materials.domain.service.MaterialService;
import com.yann.cyberstorenet.materials.domain.service.dto.MaterialRequestDTO;
import com.yann.cyberstorenet.materials.domain.service.dto.MaterialResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materials")
public class MaterialController {
    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @PostMapping
    public ResponseEntity<String> addMaterial(@RequestBody MaterialRequestDTO dto) {
        return new ResponseEntity<>(materialService.addNewMaterial(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<MaterialResponseDTO>> displayAllMaterials() {
        return new ResponseEntity<>(materialService.displayListOfAvailableMaterials(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MaterialResponseDTO> displayMaterialById(@PathVariable String id) {
        return new ResponseEntity<>(materialService.displayMaterial(id), HttpStatus.OK);
    }
}
