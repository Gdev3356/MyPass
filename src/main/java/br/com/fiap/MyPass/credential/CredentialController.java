package br.com.fiap.MyPass.credential;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/credentials")
public class CredentialController {

    private final CredentialRepository credentialRepository;

    public CredentialController(CredentialRepository credentialRepository) {
        this.credentialRepository = credentialRepository;
    }

    @GetMapping
    public List<Credential> getAllCredentials() {
        return credentialRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Credential createCredential(@RequestBody Credential credential) {
        return credentialRepository.save(credential);
    }
}