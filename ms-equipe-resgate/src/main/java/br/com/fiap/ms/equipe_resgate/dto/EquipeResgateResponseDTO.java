package br.com.fiap.ms.equipe_resgate.dto;

import br.com.fiap.ms.equipe_resgate.entities.EquipeResgate;
import br.com.fiap.ms.equipe_resgate.entities.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class EquipeResgateResponseDTO {
    private Long id;

    @NotBlank(message = "O campo nome da equipe é obrigatório")
    @Size(min = 3, max = 50, message = "O nome da equipe deve ter entre 3 e 50 caracteres")
    private String nomeEquipe;

    @NotNull(message = "O campo quantidade de integrantes é obrigatório")
    @Positive(message = "A quantidade de integrantes deve ser um valor positivo")
    private Integer quantidadeIntegrantes;

    private Status status;

    public EquipeResgateResponseDTO(EquipeResgate equipeResgate) {
        id = equipeResgate.getId();
        nomeEquipe = equipeResgate.getNomeEquipe();
        quantidadeIntegrantes = equipeResgate.getQuantidadeIntegrantes();
        status = equipeResgate.getStatus();
    }

}
