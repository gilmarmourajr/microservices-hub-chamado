package br.com.fiap.ms.equipe_resgate.service;

import br.com.fiap.ms.equipe_resgate.dto.EquipeResgateRequestDTO;
import br.com.fiap.ms.equipe_resgate.dto.EquipeResgateResponseDTO;
import br.com.fiap.ms.equipe_resgate.entities.EquipeResgate;
import br.com.fiap.ms.equipe_resgate.entities.Status;
import br.com.fiap.ms.equipe_resgate.exceptions.DatabaseException;
import br.com.fiap.ms.equipe_resgate.exceptions.ResourceNotFoundException;
import br.com.fiap.ms.equipe_resgate.repositories.EquipeResgateRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EquipeResgateService {

    @Autowired
    private EquipeResgateRepository equipeResgateRepository;

    @Transactional(readOnly = true)
    public List<EquipeResgateResponseDTO> findAllEquipes(){
        return equipeResgateRepository.findAll().stream().map(EquipeResgateResponseDTO::new).toList();
    }

    @Transactional(readOnly = true)
    public EquipeResgateResponseDTO findEquipeById(Long id){
        EquipeResgate equipeResgate = equipeResgateRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado. ID: " + id));

        return new EquipeResgateResponseDTO(equipeResgate);
    }

    @Transactional
    public EquipeResgateResponseDTO saveEquipeResgate(EquipeResgateRequestDTO inputDTO){
        EquipeResgate equipeResgate = new EquipeResgate();
        copyDtoToEquipeResgate(inputDTO,equipeResgate);
        equipeResgate = equipeResgateRepository.save(equipeResgate);
        return new EquipeResgateResponseDTO(equipeResgate);
    }

    private void copyDtoToEquipeResgate(EquipeResgateRequestDTO inputDTO, EquipeResgate equipeResgate) {
        equipeResgate.setNomeEquipe(inputDTO.getNomeEquipe());
        equipeResgate.setStatus(Status.DISPONIVEL);
        equipeResgate.setQuantidadeIntegrantes(inputDTO.getQuantidadeIntegrantes());
    }

    @Transactional
    public EquipeResgateResponseDTO updateEquipeResgate(Long id, EquipeResgateRequestDTO inputDTO){

        try{
            EquipeResgate equipeResgate = equipeResgateRepository.getReferenceById(id);
            copyDtoToEquipeResgate(inputDTO,equipeResgate);
            equipeResgate = equipeResgateRepository.save(equipeResgate);
            return new EquipeResgateResponseDTO(equipeResgate);
        } catch (EntityNotFoundException ex){
            throw new ResourceNotFoundException("Recurso não encontrado. ID:" + id);
        }
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void deleteEquipeResgateById(Long id){
        if(!equipeResgateRepository.existsById(id)){
            throw new ResourceNotFoundException("Recurso não encontrado. ID:" + id);
        }
        try {
            equipeResgateRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException("Não foi possível excluir a equipe. " + "Existem chamados associados a ela");
        }
    }

    @Transactional
    public EquipeResgateResponseDTO iniciarAtendimento(Long id){
        EquipeResgate equipeResgate = equipeResgateRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado. ID: " + id));

        if(equipeResgate.getStatus() != Status.DISPONIVEL){
            throw new DatabaseException("Equipe não está disponível para iniciar atendimento.");
        }

        equipeResgate.setStatus(Status.EM_ATENDIMENTO);
        equipeResgateRepository.save(equipeResgate);
        return new EquipeResgateResponseDTO(equipeResgate);
    }

    @Transactional
    public EquipeResgateResponseDTO fecharAtendimento(Long id){
        EquipeResgate equipeResgate = equipeResgateRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado. ID: " + id));

        if(equipeResgate.getStatus() != Status.EM_ATENDIMENTO){
            throw new DatabaseException("Equipe não está em atendimento para ser encerrado.");
        }

        equipeResgate.setStatus(Status.DISPONIVEL);
        equipeResgateRepository.save(equipeResgate);
        return new EquipeResgateResponseDTO(equipeResgate);
    }
}
