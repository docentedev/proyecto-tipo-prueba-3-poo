package com.duoc.gamestore.dao;

import com.duoc.gamestore.database.ConexionDB;
import com.duoc.gamestore.model.Juego;
import com.duoc.gamestore.model.JuegoPlay5;
import com.duoc.gamestore.model.JuegoSwitch2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JuegosDaoImpl implements JuegosDao {

    private static final String LISTAR = "SELECT "
            + "id, titulo, nota, fisicoSinFisico, esGameCard, plataforma "
            + "FROM juegos";

    private static final String CREAR = "INSERT INTO juegos " +
            "(titulo, nota, fisicoSinFisico, esGameCard, plataforma) " +
            "VALUES (?, ?, ?, ?, ?)";

    private static final String ACTUALIZAR = "UPDATE juegos SET " +
            "titulo = ?, nota = ?, fisicoSinFisico = ?, esGameCard = ?, plataforma = ? " +
            "WHERE id = ?";

    private static final String ELIMINAR = "DELETE FROM juegos WHERE id = ?";

    private static final String BUSCAR_POR_ID = "SELECT "
            + "id, titulo, nota, fisicoSinFisico, esGameCard, plataforma "
            + "FROM juegos WHERE id = ?";

    @Override
    public List<Juego> obtenerJuegos() throws JuegosDaoException {
        List<Juego> listadoDeJuegos = new ArrayList<>();
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(LISTAR);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String plataformaJuego = rs.getString("plataforma");
                long id = rs.getLong("id");
                String titulo= rs.getString("titulo");
                double nota = rs.getDouble("nota");
                boolean fisicoSinFisico = rs.getBoolean("fisicoSinFisico");
                boolean esGameCard = rs.getBoolean("esGameCard");

                if (plataformaJuego.equals("play5")) {
                    JuegoPlay5 j = new JuegoPlay5(id, titulo, nota, fisicoSinFisico);
                    listadoDeJuegos.add(j);
                } else if (plataformaJuego.equals("switch2")) {
                    JuegoSwitch2 j = new JuegoSwitch2(id, titulo, nota, esGameCard);
                    listadoDeJuegos.add(j);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
            throw new JuegosDaoException("Error SQL:" + ex.getMessage());
        }
        return listadoDeJuegos;
    }

    @Override
    public Juego obtenerJuegoPorId(Long id) throws JuegosDaoException {
        Juego j = null;
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(BUSCAR_POR_ID);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String plataformaJuego = rs.getString("plataforma");
                long idJuego = rs.getLong("id");
                String titulo= rs.getString("titulo");
                double nota = rs.getDouble("nota");
                boolean fisicoSinFisico = rs.getBoolean("fisicoSinFisico");
                boolean esGameCard = rs.getBoolean("esGameCard");

                if (plataformaJuego.equals("play5")) {
                    j = new JuegoPlay5(idJuego, titulo, nota, fisicoSinFisico);
                } else if (plataformaJuego.equals("switch2")) {
                    j = new JuegoSwitch2(idJuego, titulo, nota, esGameCard);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
        }
        return j;
    }

    @Override
    public void crearJuego(Juego juego) throws JuegosDaoException {
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(CREAR);
            if (juego instanceof JuegoPlay5) {
                JuegoPlay5 j = (JuegoPlay5) juego;
                ps.setString(1, j.getTitulo());
                ps.setDouble(2, j.getNota());
                ps.setBoolean(3, j.isFisicoSinFisico());
                ps.setBoolean(4, false);
                ps.setString(5, "play5");
                ps.executeUpdate();

            } else if (juego instanceof JuegoSwitch2) {
                JuegoSwitch2 j = (JuegoSwitch2) juego;
                ps.setString(1, j.getTitulo());
                ps.setDouble(2, j.getNota());
                ps.setBoolean(3, false);
                ps.setBoolean(4, j.isEsGameCard());
                ps.setString(5, "switch2");
                ps.executeUpdate();
            }

        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
            throw new JuegosDaoException("Error SQL:" + ex.getMessage());
        }
    }

    @Override
    public void actualizarJuego(Long id, Juego juego) throws JuegosDaoException {
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(ACTUALIZAR);
            if (juego instanceof JuegoPlay5) {
                JuegoPlay5 j = (JuegoPlay5) juego;
                ps.setString(1, j.getTitulo());
                ps.setDouble(2, j.getNota());
                ps.setBoolean(3, j.isFisicoSinFisico());
                ps.setBoolean(4, false);
                ps.setString(5, "play5");
                ps.setLong(6, id);
                ps.executeUpdate();

            } else if (juego instanceof JuegoSwitch2) {
                JuegoSwitch2 j = (JuegoSwitch2) juego;
                ps.setString(1, j.getTitulo());
                ps.setDouble(2, j.getNota());
                ps.setBoolean(3, false);
                ps.setBoolean(4, j.isEsGameCard());
                ps.setString(5, "switch2");

                ps.setLong(6, id);
                ps.executeUpdate();
            }

        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
            throw new JuegosDaoException("Error SQL:" + ex.getMessage());
        }
    }

    @Override
    public void eliminarJuegoPorId(Long id) throws JuegosDaoException {
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(ELIMINAR);

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
            throw new JuegosDaoException("Error SQL:" + ex.getMessage());
        }
    }

    /* Solo para test */
    public static void main(String[] args) {
        JuegosDao dao = new JuegosDaoImpl();
        // JuegoSwitch2 n = new JuegoSwitch2(0, "Mario 64 Remake", 8.8, true);
        // JuegoPlay5 n = new JuegoPlay5(0, "Mario 64 Remake", 8.8, true);
        // dao.crearJuego(n);

        //dao.eliminarJuegoPorId(3L);
        List<Juego> listado = dao.obtenerJuegos();

        for (Juego j: listado) {
            System.out.println(j.toString());
        }

        /*System.out.println("-------");
        Juego j1 = dao.obtenerJuegoPorId(3L);
        System.out.println(j1);*/
    }
}
