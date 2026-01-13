package com.mycompany.service;

import com.mycompany.config.Conexao;
import com.mycompany.model.Atendimento;
import com.mycompany.model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicosAtendimento {
    
    public void salvar(Atendimento a) {
        if (a.getId() == null) {
            String sqlMax = "SELECT COALESCE(MAX(numero_senha), 0) FROM moises.atendimentos " +
                            "WHERE data_hora::date = CURRENT_DATE";

            String sqlInsert = "INSERT INTO moises.atendimentos (numero_senha, tipo, status, cliente_id) VALUES (?, ?, ?, ?)";

            try (Connection conn = Conexao.getConexao()) {
                int proximaSenha = 1;
                try (PreparedStatement psMax = conn.prepareStatement(sqlMax);
                     ResultSet rs = psMax.executeQuery()) {
                    if (rs.next()) {
                        proximaSenha = rs.getInt(1) + 1;
                    }
                }

                try (PreparedStatement psInsert = conn.prepareStatement(sqlInsert)) {
                    psInsert.setInt(1, proximaSenha);
                    psInsert.setString(2, a.getTipo());
                    psInsert.setString(3, "AGUARDANDO");
                    psInsert.setLong(4, a.getCliente().getId());
                    psInsert.executeUpdate();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            String sqlUpdate = "UPDATE moises.atendimentos SET status = ? WHERE id = ?";
            try (Connection conn = Conexao.getConexao(); PreparedStatement ps = conn.prepareStatement(sqlUpdate)) {
                ps.setString(1, a.getStatus());
                ps.setLong(2, a.getId());
                ps.executeUpdate();
            } catch (SQLException e) { e.printStackTrace(); }
        }
    }
    
    public void excluir(Long id) {
        String sql = "DELETE FROM moises.atendimentos WHERE id = ?";
        try (Connection conn = Conexao.getConexao(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Atendimento> listarTodos() {
        List<Atendimento> lista = new ArrayList<>();
        String sql = "SELECT a.id, a.numero_senha, a.tipo, a.status, a.data_hora, c.nome, c.telefone, c.email " +
                     "FROM moises.atendimentos a JOIN moises.clientes c ON a.cliente_id = c.id ORDER BY a.id DESC";
        try (Connection conn = Conexao.getConexao(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Atendimento a = new Atendimento();
                a.setId(rs.getLong("id"));
                a.setNumeroSenha(rs.getInt("numero_senha"));
                a.setTipo(rs.getString("tipo"));
                a.setStatus(rs.getString("status"));
                a.setDataHora(rs.getTimestamp("data_hora"));

                Cliente c = new Cliente();
                c.setNome(rs.getString("nome"));
                c.setTelefone(rs.getString("telefone"));
                c.setEmail(rs.getString("email"));
                a.setCliente(c);
                lista.add(a);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }
}