package com.mycompany.config;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class Conexao {

    public static Connection getConexao() {
        try {
            InitialContext ctx = new InitialContext();
            DataSource ds = (DataSource) ctx.lookup("java:comp/env/jdbc/aulaDB");
            return ds.getConnection();
        } catch (NamingException | SQLException e) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, "Erro no Pool de Conexões", e);
            return null;
        }
    }
}

/*

CREATE TABLE moises.clientes (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20),
    email VARCHAR(150),
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE moises.atendimentos (
    id SERIAL PRIMARY KEY,
    numero_senha INT NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    status VARCHAR(30) NOT NULL,
    data_hora TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    cliente_id INT NOT NULL,

    CONSTRAINT fk_cliente
        FOREIGN KEY (cliente_id)
        REFERENCES moises.clientes(id)
        ON DELETE CASCADE
);

CREATE INDEX idx_atendimentos_status
ON moises.atendimentos(status);

CREATE INDEX idx_atendimentos_data
ON moises.atendimentos(data_hora);

INSERT INTO moises.clientes (nome, cpf, telefone, email)
VALUES ('João da Silva', '123.456.789-00', '11999999999', 'joao@email.com');

INSERT INTO moises.atendimentos (numero_senha, tipo, status, cliente_id)
VALUES (1, 'NORMAL', 'AGUARDANDO', 1);

*/