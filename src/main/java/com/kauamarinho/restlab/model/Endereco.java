package com.kauamarinho.restlab.model;

import com.kauamarinho.restlab.dto.EnderecoDTO;
import jakarta.persistence.Embeddable;

@Embeddable
public class Endereco {

    private String logradouro;
    private String bairro;
    private String cep;
    private String cidade;
    private String uf;
    private String numero;
    private String complemento;

    protected Endereco() {}

    public Endereco(EnderecoDTO dados) {
        this.logradouro = dados.logradouro();
        this.bairro = dados.bairro();
        this.cep = dados.cep();
        this.cidade = dados.cidade();
        this.uf = dados.uf();
        this.numero = dados.numero();
        this.complemento = dados.complemento();
    }

    public String getLogradouro() { return logradouro; }
    public String getBairro() { return bairro; }
    public String getCep() { return cep; }
    public String getCidade() { return cidade; }
    public String getUf() { return uf; }
    public String getNumero() { return numero; }
    public String getComplemento() { return complemento; }
}
