package br.com.fiap.ms.equipe_resgate.controller;

import br.com.fiap.ms.equipe_resgate.dto.EquipeResgateRequestDTO;
import br.com.fiap.ms.equipe_resgate.dto.EquipeResgateResponseDTO;
import br.com.fiap.ms.equipe_resgate.service.EquipeResgateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/equipes")

public class EquipeResgateController {

    @Autowired
    private EquipeResgateService equipeResgateService;

//    @Profile("teste")
//    @GetMapping("/--demo/500")
//    public String force500(){
//        throw new RuntimeException("Erro 500 forçado para demonstraçã");
//    }

    @GetMapping
    public ResponseEntity<List<EquipeResgateResponseDTO>> getAllEquipeResgates(){
        List<EquipeResgateResponseDTO> list = equipeResgateService.findAllEquipes();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipeResgateResponseDTO> getEquipeResgateById(@PathVariable Long id){
        EquipeResgateResponseDTO equipeResgateResponseDTO = equipeResgateService.findEquipeById(id);

        return ResponseEntity.ok(equipeResgateResponseDTO);
    }

    @PostMapping
    public ResponseEntity<EquipeResgateResponseDTO> createEquipeResgate(@RequestBody @Valid EquipeResgateRequestDTO inputDTO){
        EquipeResgateResponseDTO equipeResgateResponseDTO = equipeResgateService.saveEquipeResgate(inputDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("{/id}")
                .buildAndExpand(equipeResgateResponseDTO.getId())
                .toUri();

        return ResponseEntity.created(uri).body(equipeResgateResponseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipeResgateResponseDTO> updateEquipeResgate(@PathVariable Long id, @RequestBody @Valid EquipeResgateRequestDTO inputDTO){
        EquipeResgateResponseDTO equipeResgateResponseDTO = equipeResgateService.updateEquipeResgate(id, inputDTO);

        return ResponseEntity.ok(equipeResgateResponseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEquipeResgate(@PathVariable long id){
        equipeResgateService.deleteEquipeResgateById(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/atender")
    public ResponseEntity<EquipeResgateResponseDTO> atenderEquipeResgate(@PathVariable Long id){
        EquipeResgateResponseDTO equipeResgateResponseDTO = equipeResgateService.iniciarAtendimento(id);

        return ResponseEntity.ok(equipeResgateResponseDTO);
    }

    @PutMapping("/{id}/fechar")
    public ResponseEntity<EquipeResgateResponseDTO> fecharEquipeResgate(@PathVariable Long id){
        EquipeResgateResponseDTO equipeResgateResponseDTO = equipeResgateService.fecharAtendimento(id);

        return ResponseEntity.ok(equipeResgateResponseDTO);
    }
}
