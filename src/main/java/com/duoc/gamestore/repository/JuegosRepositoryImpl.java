package com.duoc.gamestore.repository;

import com.duoc.gamestore.dao.JuegosDao;
import com.duoc.gamestore.dao.JuegosDaoException;
import com.duoc.gamestore.dao.JuegosDaoImpl;
import com.duoc.gamestore.model.Juego;

import java.util.List;

public class JuegosRepositoryImpl implements JuegosRepository {
    JuegosDao dao;

    public JuegosRepositoryImpl() {
        this.dao = new JuegosDaoImpl();
    }

    @Override
    public List<Juego> obtenerJuegos() throws JuegosDaoException {
        return this.dao.obtenerJuegos();
    }

    @Override
    public Juego obtenerJuegoPorId(Long id) throws JuegosDaoException {
        return this.dao.obtenerJuegoPorId(id);
    }

    @Override
    public void crearJuego(Juego juego) throws JuegosDaoException {
        this.dao.crearJuego(juego);
    }

    @Override
    public void actualizarJuego(Long id, Juego juego) throws JuegosDaoException {
        this.dao.actualizarJuego(id, juego);
    }

    @Override
    public void eliminarJuegoPorId(Long id) throws JuegosDaoException {
        this.dao.eliminarJuegoPorId(id);
    }
}
