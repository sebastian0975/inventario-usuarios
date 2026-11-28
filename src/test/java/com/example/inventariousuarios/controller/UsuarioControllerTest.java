package com.example.inventariousuarios.controller;

import com.example.inventariousuarios.model.Usuario;
import com.example.inventariousuarios.repository.UsuarioRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UsuarioControllerTest {

    private UsuarioRepository repositorio;
    private UsuarioController controlador;

    @BeforeEach
    void preparar() {
        repositorio = mock(UsuarioRepository.class);
        controlador = new UsuarioController(repositorio);
    }

    @Test
    void probarObtenerUsuarios() {
        controlador.obtenerUsuarios();

        verify(repositorio).findAll();
    }

    @Test
    void probarCrearUsuario() {
        Usuario usuario = new Usuario();
        usuario.setNombre("Sebastian");
        usuario.setCorreo("sebastian@gmail.com");
        usuario.setRol("ADMIN");
        usuario.setTelefono("12345678");

        when(repositorio.save(usuario)).thenReturn(usuario);

        Usuario resultado = controlador.crearUsuario(usuario);

        assertEquals("Sebastian", resultado.getNombre());
        assertEquals("12345678", resultado.getTelefono());
        verify(repositorio).save(usuario);
    }

    @Test
    void probarActualizarUsuario() {
        Usuario existente = new Usuario();
        existente.setNombre("Sebastian");
        existente.setCorreo("sebastian@gmail.com");
        existente.setRol("ADMIN");
        existente.setTelefono("111");

        Usuario nuevo = new Usuario();
        nuevo.setNombre("Sebastian");
        nuevo.setCorreo("nuevo@gmail.com");
        nuevo.setRol("VENDEDOR");
        nuevo.setTelefono("222");

        when(repositorio.findById(1L)).thenReturn(Optional.of(existente));
        when(repositorio.save(existente)).thenReturn(existente);

        Usuario resultado = controlador.actualizarUsuario(1L, nuevo);

        assertEquals("nuevo@gmail.com", resultado.getCorreo());
        assertEquals("VENDEDOR", resultado.getRol());
        assertEquals("222", resultado.getTelefono());

        verify(repositorio).save(existente);
    }

    @Test
    void probarEliminarUsuario() {
        controlador.eliminarUsuario(1L);

        verify(repositorio).deleteById(1L);
    }
}