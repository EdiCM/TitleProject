package com.aluracursos.screenmatch.model;

import com.aluracursos.screenmatch.calcs.Classification;

public class Episode implements Classification {

    private int number;
    private String name;
    private Serie serie;
    private int totalOfVisualizations;

    public Serie getSerie() {
        return serie;
    }

    public void setSerie(Serie serie) {
        this.serie = serie;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public int getClassification() {
        if(totalOfVisualizations  > 100) {
            return 4;
        }else{
            return 2;
        }
    }

    public int getTotalOfVisualizations() {
        return totalOfVisualizations;
    }

    public void setTotalOfVisualizations(int totalOfVisualizations) {
        this.totalOfVisualizations = totalOfVisualizations;
    }
}
