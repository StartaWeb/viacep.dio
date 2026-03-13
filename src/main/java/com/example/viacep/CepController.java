package com.example.viacep;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class CepController {
    @GetMapping("/cep/{cep}")
    public com.example.viacep.Endereco buscarCep(@PathVariable String cep) {
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject("https://viacep.com.br/ws/" + cep + "/json/", com.example.viacep.Endereco.class);
    }
}