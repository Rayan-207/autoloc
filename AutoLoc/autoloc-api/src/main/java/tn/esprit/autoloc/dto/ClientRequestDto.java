package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientRequestDto {

    @NotBlank (message = "Le nom est obligatoire")
    private String nom;

    @NotBlank (message = "Le prénom est obligatoire")
    private String prenom;

    @Email (message = "L'email est invalide")
    private String email;

    private String telephone;
}
