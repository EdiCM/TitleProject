package com.aluracursos.screenmatch.calcs;

public class filterRecommendation {

    public void filter( Classification clasiffication){
        if (clasiffication.getClassification() >= 4) {
            System.out.println("Very good evaluation at the moment");
        } else if (clasiffication.getClassification() >= 2) {
            System.out.println("Popular at the moment");
        } else {
            System.out.println("Add it to your list to watch later");
        }
    }
}
