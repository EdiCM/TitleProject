package com.aluracursos.screenmatch.model;

public class Title {

        private String Name;
        private int Date;
        private int durationInMinutes;
        private boolean includedInPackage;
        private double evaluationSum;
        private int totalOfEvaluations;



        public void setName(String Name) {
            this.Name = Name;
        }

        public void setDate(int Date) {
            this.Date = Date;
        }

        public void setDurationInMinutes(int durationInMinutes) {
            this.durationInMinutes = durationInMinutes;
        }

        public void setIncludedInPackage(boolean includedInPackage) {
            this.includedInPackage = includedInPackage;
        }


        public String getName() {
            return Name;
        }

         public int getTotalOfEvaluations(){
            return totalOfEvaluations;
        }

        public int getDurationInMinutes(){
            return durationInMinutes;
        }



        public void showTechnicalData() {
            System.out.println("My movie is " + Name);
            System.out.println("It was on screens in " +  Date);
            System.out.println("The duration in minutes is " +  getDurationInMinutes());
            System.out.println("Included in package: "  + includedInPackage);
        }

        public void evaluateMovies(double score){
            evaluationSum += score;
            totalOfEvaluations++;
        }

        public double calculateMedian(){
            return evaluationSum /  totalOfEvaluations;
        }

}
