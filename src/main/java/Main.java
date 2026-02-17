import com.aluracursos.screenmatch.calcs.timeCalculator;
import com.aluracursos.screenmatch.model.Episode;
import com.aluracursos.screenmatch.model.Movie;
import com.aluracursos.screenmatch.model.Serie;
import com.aluracursos.screenmatch.calcs.filterRecommendation;

public class Main {
    public static void main(String[] args) {
        Movie myMovie = new Movie();
        myMovie.setName("Scream");
        myMovie.setDate(2015);
        myMovie.setDurationInMinutes(195);
        myMovie.setIncludedInPackage(true);

        myMovie.showTechnicalData();

        myMovie.evaluateMovies(5.0);
        myMovie.evaluateMovies(10.0);

        System.out.println("The number of people that evaluated the movie is " + myMovie.getTotalOfEvaluations());
        System.out.println("The median of the scores is " + myMovie.calculateMedian());

        Serie serie = new Serie();
        serie.setName("TWD");
        serie.setDate(2005);
        serie.setSeasons(10);
        serie.setMinutePerEpisode(40);
        serie.setEpisodesPerSeason(12);
        serie.showTechnicalData();

        System.out.println(serie.getDurationInMinutes());


        timeCalculator timeCalculator =  new timeCalculator();
        timeCalculator.includes(myMovie);
        timeCalculator.includes(serie);
        System.out.println(timeCalculator.getTotalTime());


        Movie otherMovie = new Movie();
        otherMovie.setName("Barbie");
        otherMovie.setDate(2021);
        otherMovie.setDurationInMinutes(203);
        otherMovie.setIncludedInPackage(false);

        otherMovie.showTechnicalData();

        timeCalculator.includes(otherMovie);
        System.out.println("Necessary time to see all of the titles: " + timeCalculator.getTotalTime());

        filterRecommendation filter = new filterRecommendation();
        filter.filter(myMovie);

        Episode episode = new Episode();
        episode.setNumber(1);
        episode.setName("Pilot");
        episode.setSerie(serie);
        episode.setTotalOfVisualizations(101);
        filter.filter(episode);
    }
}
