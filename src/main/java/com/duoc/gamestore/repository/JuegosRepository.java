package com.duoc.gamestore.repository;

import com.duoc.gamestore.dao.JuegosDaoException;
import com.duoc.gamestore.model.Juego;

import java.util.List;

public interface JuegosRepository {
    List<Juego> obtenerJuegos() throws JuegosDaoException;
    Juego obtenerJuegoPorId(Long id) throws JuegosDaoException;
    void crearJuego(Juego juego) throws JuegosDaoException;
    void actualizarJuego(Long id, Juego juego) throws JuegosDaoException;
    void eliminarJuegoPorId(Long id) throws JuegosDaoException;
}
