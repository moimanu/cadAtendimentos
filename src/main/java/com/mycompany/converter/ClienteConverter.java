package com.mycompany.converter;

import com.mycompany.controller.Cadastro;
import com.mycompany.model.Cliente;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;

@FacesConverter(value = "entityConverter", managed = true)
public class ClienteConverter implements Converter<Cliente> {

    @Inject
    private Cadastro cadastroBean;

    @Override
    public Cliente getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) return null;
        
        try {
            Long id = Long.valueOf(value);
            return cadastroBean.getListaClientes().stream()
                    .filter(c -> c.getId().equals(id))
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Cliente value) {
        if (value == null || value.getId() == null) return "";
        return value.getId().toString();
    }
}