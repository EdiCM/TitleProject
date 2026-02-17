package com.aluracursos.screenmatch.calcs;
import com.aluracursos.screenmatch.model.Title;

public class timeCalculator {
    private int totalTime;

    public void includes(Title title){
        totalTime += title.getDurationInMinutes();

    }

    public int getTotalTime() {
        return totalTime;
    }
}
