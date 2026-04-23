package br.com.dobackaofront.javahospitalar.model;

import java.util.ArrayList;

public class Telefone {
    private Integer idtelefone;
    private String numero;

    public Telefone(ArrayList<Telefone> telefones) {
    }

    public Integer getIdtelefone() {
        return idtelefone;
    }

    public void setIdtelefone(Integer idtelefone) {
        this.idtelefone = idtelefone;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }


    @Override
    public String toString() {
        return "Telefone{" +
                "idtelefone=" + idtelefone +
                ", numero='" + numero + '\'' +
                '}';
    }
}
