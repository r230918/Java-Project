import java.util.List;

public interface Forecaster {
    double forecast(List<Integer> salesHistory, int nextPeriod)
            throws InsufficientDataException;
}
