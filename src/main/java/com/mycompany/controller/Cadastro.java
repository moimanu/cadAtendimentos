package com.mycompany.controller;

import com.mycompany.model.Atendimento;
import com.mycompany.model.Cliente;
import com.mycompany.service.ServicosAtendimento;
import com.mycompany.service.ServicosCliente;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class Cadastro implements Serializable {
    private Cliente cliente = new Cliente();
    private Atendimento atendimento = new Atendimento();
    
    private final ServicosCliente servCliente = new ServicosCliente();
    private final ServicosAtendimento servAtend = new ServicosAtendimento();

    private List<Cliente> listaClientes;
    private List<Atendimento> listaAtendimentos;
    
    private boolean modalAberto = false;

public void salvarCliente() {
    FacesContext context = FacesContext.getCurrentInstance();

    if (isDuplicado("cpf", cliente.getCpf(), "Este CPF já pertence a outro cliente.") ||
        isDuplicado("email", cliente.getEmail(), "Este E-mail já está cadastrado.")) {
        return;
    }

    try {
        servCliente.salvar(cliente);
        
        context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Dados salvos com sucesso!", null));
        
        limparEstado();
    } catch (Exception e) {
        context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro crítico ao salvar.", null));
    }
}

private boolean isDuplicado(String campo, String valor, String mensagemErro) {
    if (valor == null || valor.isEmpty()) return false;

    boolean existe = getListaClientes().stream().anyMatch(c -> {
        boolean valorIgual = (campo.equals("cpf")) 
            ? valor.equals(c.getCpf()) 
            : valor.equalsIgnoreCase(c.getEmail());

        boolean isMesmoCliente = (cliente.getId() != null && cliente.getId().equals(c.getId()));

        return valorIgual && !isMesmoCliente;
    });

    if (existe) {
        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro: " + mensagemErro, null));
    }
    return existe;
}

private void limparEstado() {
    novoCliente();
    this.modalAberto = false;
    this.listaClientes = null; 
}

public void editarCliente(Cliente selecionado) {
    this.cliente = new Cliente();
    this.cliente.setId(selecionado.getId());
    this.cliente.setNome(selecionado.getNome());
    this.cliente.setCpf(selecionado.getCpf());
    this.cliente.setTelefone(selecionado.getTelefone());
    this.cliente.setEmail(selecionado.getEmail());
    
    this.modalAberto = true;
}
    
    public void fecharModal() {
        this.modalAberto = false;
        this.cliente = new Cliente();
    }

    public void excluirCliente(Long id) {
        servCliente.excluir(id);
        listaClientes = null;
        listaAtendimentos = null;
    }

    public void novoCliente() {
        this.cliente = new Cliente();
    }
    
    public void gerarSenha() {
        servAtend.salvar(atendimento);
        atendimento = new Atendimento();
        listaAtendimentos = null;
    }
    
    public void mudarStatus(Atendimento a, String novoStatus) {
        a.setStatus(novoStatus);
        servAtend.salvar(a);
        listaAtendimentos = null;
    }
    
    public void excluirAtendimento(Long id) {
        servAtend.excluir(id);
        listaAtendimentos = null;
    }

    public List<Cliente> getListaClientes() {
        if (listaClientes == null) {
            listaClientes = servCliente.listarTodos();
        }
        return listaClientes;
    }

    public List<Atendimento> getListaAtendimentos() {
        if (listaAtendimentos == null) {
            listaAtendimentos = servAtend.listarTodos();
        }
        return listaAtendimentos;
    }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Atendimento getAtendimento() { return atendimento; }
    public void setAtendimento(Atendimento atendimento) { this.atendimento = atendimento; }
    public boolean isModalAberto() { return modalAberto; }
    public void setModalAberto(boolean modalAberto) { this.modalAberto = modalAberto; }
}