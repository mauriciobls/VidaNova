package br.com.dobackaofront.javahospitalar.model;

import jakarta.persistence.*;


public class Atendimento {
    private Integer idatendimento;
    private Integer medico_id;
    private Integer paciente_id;
    private String data;


    public Atendimento() {
        this.idatendimento = 0;
        this.medico_id = 0;
        this.paciente_id = 0;
        this.data = "";
    }
    public Atendimento(Integer medico_id, Integer paciente_id, String data) {
        this.idatendimento = 0;
        this.medico_id = 0;
        this.paciente_id = 0;
        this.data = "";
    }



    public void setIdatendimento(Integer idatendimento) {
        this.idatendimento = idatendimento;
    }

    public Integer getMedico_id() {
        return medico_id;
    }

    public void setMedico_id(Integer medico_id) {
        this.medico_id = medico_id;
    }

    public Integer getPaciente_id() {
        return paciente_id;
    }

    public void setPaciente_id(Integer paciente_id) {
        this.paciente_id = paciente_id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "RepoAtendimento{" +
                "idatendimento=" + idatendimento +
                ", medico_id=" + medico_id +
                ", paciente_id=" + paciente_id +
                ", data='" + data + '\'' +
                '}';
    }
}
