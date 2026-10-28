package com.chicocerveja.api.controller;

import com.chicocerveja.api.domain.cadastro.Cadastro;
import com.chicocerveja.api.domain.cadastro.CadastroDTO;
import com.chicocerveja.api.domain.cadastro.LoginDTO;
import com.chicocerveja.api.service.CadastroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cadastro")
public class CadastroController {

    @Autowired
    private CadastroService cadastroService;

    @PostMapping
    public ResponseEntity<Cadastro> salvarCadastro(@RequestBody CadastroDTO cadastroDTO) {
        Cadastro cadastro = this.cadastroService.salvarCadastro(cadastroDTO);
        return ResponseEntity.ok(cadastro);
    }

    @PostMapping("/login")
    public ResponseEntity<Cadastro> realizarLogin(@RequestBody @Valid LoginDTO loginDTO) {
        Cadastro cadastro = this.cadastroService.realizarLogin(loginDTO);
        return ResponseEntity.ok(cadastro);
    }

    @GetMapping
    public ResponseEntity<List<Cadastro>> listarCadastro() {
        List<Cadastro> cadastro = this.cadastroService.listarCadastro();
        return ResponseEntity.ok(cadastro);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cadastro> buscarCadastroPorId(@PathVariable UUID id) {
        Cadastro cadastro = this.cadastroService.buscarCadastroPorId(id);
        return ResponseEntity.ok(cadastro);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cadastro> atualizarCadastro(@PathVariable UUID id, @RequestBody CadastroDTO cadastroDTO) {
        Cadastro cadastroAtualizado = cadastroService.atualizarCadastro(cadastroDTO, id);
        return ResponseEntity.accepted().body(cadastroAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCadastro(@PathVariable UUID id) {
        cadastroService.deletarCadastro(id);
        return ResponseEntity.noContent().build();
    }
}
