package software.ulpgc.kata4.application;

import software.ulpgc.kata4.architecture.model.Movie;

public interface MovieParser {
    Movie from(String str);
}
