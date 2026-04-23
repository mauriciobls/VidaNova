package br.com.dobackaofront.javahospitalar.model;

import java.io.Serializable;
import java.util.ArrayList;

public class Medico implements Serializable {
    private Integer idmedico;
    private String nome;
    private String crm;
    private ArrayList<Atendimento> atendimentos;

    public Medico(Integer idmedico, String nome, String crm) {
        this.idmedico = idmedico;
        this.nome = nome;
        this.crm = crm;
        this.atendimentos = new ArrayList<>();
    }
    public Medico(){
        this.idmedico = 0;
        this.nome = "";
        this.crm = "";
    }

    public Integer getIdmedico() {
        return idmedico;
    }

    public void setIdmedico(Integer idmedico) {
        this.idmedico = idmedico;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public ArrayList<Atendimento> getAtendimentos() {
        return atendimentos;
    }

    public void setAtendimentos(ArrayList<Atendimento> atendimentos) {
        this.atendimentos = atendimentos;
    }
    public void adicionarAtendimento(int idmedico, int idpaciente, String data ){
        Atendimento atendimento = new Atendimento(idmedico,idpaciente,data);
        atendimentos.add(atendimento);
    }

    @Override
    public String toString() {
        return "Medico{" +
                "idmedico=" + idmedico +
                ", nome='" + nome + '\'' +
                ", crm='" + crm + '\'' +
                '}';
    }
}
