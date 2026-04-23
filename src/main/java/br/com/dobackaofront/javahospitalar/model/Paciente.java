package br.com.dobackaofront.javahospitalar.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;

public class Paciente implements Serializable {

    private Integer idpaciente;
    private String nome;
    private String cpf;
    private ArrayList<Telefone> telefones;
    private Endereco endereco;
    private ArrayList<Atendimento> atendimentos;

    public Endereco getEndereco() {
        return endereco;
    }


    public Paciente() {
        this.idpaciente = 0;
        this.nome = nome;
        this.cpf = cpf;
        this.telefones = new ArrayList<>();
        this.endereco = new Endereco();
        this.atendimentos = new ArrayList<>();
    }

    public Paciente(String nome, String cpf) {
        this.idpaciente = 0;
        this.nome = nome;
        this.cpf = cpf;
        this.telefones = new ArrayList<>();
        this.endereco = new Endereco();
        this.atendimentos = new ArrayList<>();
    }

    public Paciente(String nome, String cpf, String rua, String bairro, int numero, ArrayList<Telefone> telefones) {
        this.idpaciente = 0;
        this.nome = nome;
        this.cpf = cpf;
        this.telefones = telefones;
        this.endereco = new Endereco(rua, bairro, numero);
        this.atendimentos = new ArrayList<>();
    }

    public long getIdpaciente() {
        return idpaciente;
    }

    public void setIdpaciente(Integer idpaciente) {
        this.idpaciente = idpaciente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public ArrayList<Telefone> getTelefones() {
        return telefones;
    }

    public void setTelefones(ArrayList<Telefone> telefones) {
        this.telefones = telefones;
    }


    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public ArrayList<Atendimento> getAtendimentos() {
        return atendimentos;
    }

    public void setAtendimentos(ArrayList<Atendimento> atendimentos) {
        this.atendimentos = atendimentos;
    }
    public void adicionarTelefone(String telefone) {
        Telefone tel = new Telefone(telefones);
        telefones.add(tel);
    }
    public void adicionarEndereco(String rua, String bairro, int numero){
        this.endereco = new Endereco(rua, bairro, numero);
    }

    public void adicionarAtendimento(int idmedico, int idpaciente, String data ){
        Atendimento atendimento = new Atendimento(idmedico,idpaciente,data);
        atendimentos.add(atendimento);
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "id=" + idpaciente +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", telefones=" + telefones +
                ", endereco=" + endereco +
                ", atendimentos=" + atendimentos +
                '}';

    }
}
