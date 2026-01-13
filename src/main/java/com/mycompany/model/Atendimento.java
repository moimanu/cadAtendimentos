package com.mycompany.model;

import com.mycompany.model.Cliente;
import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.*;

@Entity
@Table(name = "atendimentos", schema = "moises")
public class Atendimento implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "numero_senha")
    private Integer numeroSenha;
    
    private String tipo;
    private String status;
    
    @Column(name = "data_hora", insertable = false, updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataHora;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getNumeroSenha() { return numeroSenha; }
    public void setNumeroSenha(Integer numeroSenha) { this.numeroSenha = numeroSenha; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Date getDataHora() { return dataHora; }
    public void setDataHora(java.util.Date dataHora) { this.dataHora = dataHora; }
}