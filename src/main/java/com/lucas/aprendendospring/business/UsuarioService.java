package com.lucas.aprendendospring.business;

import com.lucas.aprendendospring.infrastructure.entity.Usuario;
import com.lucas.aprendendospring.infrastructure.exceptions.ConflictException;
import com.lucas.aprendendospring.infrastructure.exceptions.ResourceNotFoundException;
import com.lucas.aprendendospring.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;

@org.springframework.stereotype.Service
@RequiredArgsConstructor // --> cria um construtor que utiliza somente atributos com "final"
public class UsuarioService {




    //está sendo iniciado pelo RequiredArgsConstructor
    private final UsuarioRepository usuarioRespository;
    private final PasswordEncoder passwordEncoder;

    public Usuario salvaUsuario(Usuario usuario) {
        try {
            emailExiste(usuario.getEmail());
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            return usuarioRespository.save(usuario);


        } catch (ConflictException e) {
            throw new ConflictException("E-mail já cadastrado", e.getCause());
        }
    }

    public void emailExiste(String email) {
        try{
            boolean existe = verficaEmailExistente(email);
            if(existe){
                throw new ConflictException("E-mail já cadastrado " + email);
            }
        }catch(ConflictException e){
           throw new ConflictException("E-mail já cadastrado", e.getCause());
        }
    }

public boolean verficaEmailExistente(String email) {
    return usuarioRespository.existsByEmail(email);
}

public Usuario buscarUsuarioPorEmail(String email){
        return usuarioRespository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFoundException("email não encontrado" + email));
}

public void deletaUsuarioPorEmail(String email){
        usuarioRespository.deleteByEmail(email);
}

}
