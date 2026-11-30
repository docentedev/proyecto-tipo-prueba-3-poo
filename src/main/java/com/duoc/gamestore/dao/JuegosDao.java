package com.duoc.gamestore.dao;

import com.duoc.gamestore.model.Juego;

import java.util.List;

public interface JuegosDao {
    List<Juego> obtenerJuegos() throws JuegosDaoException;
    Juego obtenerJuegoPorId(Long id) throws JuegosDaoException;
    void crearJuego(Juego juego) throws JuegosDaoException;
    void actualizarJuego(Long id, Juego juego) throws JuegosDaoException;
    void eliminarJuegoPorId(Long id) throws JuegosDaoException;
}
