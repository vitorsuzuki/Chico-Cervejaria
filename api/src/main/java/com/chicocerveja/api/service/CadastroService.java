package com.chicocerveja.api.service;

import com.chicocerveja.api.domain.cadastro.Cadastro;
import com.chicocerveja.api.domain.cadastro.CadastroDTO;
import com.chicocerveja.api.domain.cadastro.LoginDTO;
import com.chicocerveja.api.repositories.CadastroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class CadastroService {

    private final CadastroRepository cadastroRepository;
    private final PasswordEncoder passwordEncoder;

    public CadastroService(CadastroRepository cadastroRepository,  PasswordEncoder passwordEncoder) {
        this.cadastroRepository = cadastroRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Cadastro salvarCadastro(CadastroDTO cadastroDTO) {
        Cadastro cadastro = new Cadastro();

        cadastro.setNome(cadastroDTO.nome());
        cadastro.setEmail(cadastroDTO.email());
        cadastro.setSenha(passwordEncoder.encode(cadastroDTO.senha()));

        return cadastroRepository.save(cadastro);
    }

    public List<Cadastro> listarCadastro() {return cadastroRepository.findAll();}

    public Cadastro buscarCadastroPorId(UUID id) {
        return cadastroRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Cadastro não encontrado"));
    }

    public Cadastro atualizarCadastro(CadastroDTO cadastroDTO, UUID id) {
        Cadastro cadastroAtualizado = cadastroRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Cadastro não encontrado"));

        cadastroAtualizado.setNome(cadastroDTO.nome());
        cadastroAtualizado.setEmail(cadastroDTO.email());
        cadastroAtualizado.setSenha(passwordEncoder.encode(cadastroDTO.senha()));

        return cadastroRepository.save(cadastroAtualizado);
    }

    public void deletarCadastro(UUID id) {
        Cadastro cadastro = buscarCadastroPorId(id);
        cadastroRepository.delete(cadastro);
    }

    public Cadastro realizarLogin(LoginDTO loginDTO) {
        Cadastro cadastro = cadastroRepository.findByEmail(loginDTO.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "E-mail ou senha inválidos."));

        // COMPARA A SENHA EM TEXTO PURO COM O HASH BCrypt
        if (!passwordEncoder.matches(loginDTO.senha(), cadastro.getSenha())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "E-mail ou senha inválidos.");
        }

        return cadastro;
    }

}
