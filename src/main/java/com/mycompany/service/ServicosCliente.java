package com.mycompany.service;

import com.mycompany.config.Conexao;
import com.mycompany.model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicosCliente {
    
    public void salvar(Cliente c) {
        String sql = (c.getId() == null) 
            ? "INSERT INTO moises.clientes (nome, cpf, telefone, email) VALUES (?, ?, ?, ?)"
            : "UPDATE moises.clientes SET nome=?, cpf=?, telefone=?, email=? WHERE id=?";
        
        try (Connection conn = Conexao.getConexao(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNome());
            ps.setString(2, c.getCpf());
            ps.setString(3, c.getTelefone());
            ps.setString(4, c.getEmail());
            if (c.getId() != null) ps.setLong(5, c.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void excluir(Long id) {
        String sql = "DELETE FROM moises.clientes WHERE id = ?";
        try (Connection conn = Conexao.getConexao(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Cliente> listarTodos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM moises.clientes ORDER BY id DESC";
        try (Connection conn = Conexao.getConexao(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getLong("id"));
                c.setNome(rs.getString("nome"));
                c.setCpf(rs.getString("cpf"));
                c.setTelefone(rs.getString("telefone"));
                c.setEmail(rs.getString("email"));
                lista.add(c);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }
}