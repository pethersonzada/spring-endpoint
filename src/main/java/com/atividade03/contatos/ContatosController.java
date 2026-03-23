package com.atividade03.contatos;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class ContatosController {

    @GetMapping
    public String metodoGet() {
        return "O método Get está funcionando";
    }

    @PostMapping
    public String metodoPost() {
        return "O método Post está funcionando";
    }

    @PutMapping
    public String metodoPut() {
        return "O método Put está funcionando";
    }

    @DeleteMapping
    public String metodoDelete() {
        return "O método Delete está funcionando";
    }
}
