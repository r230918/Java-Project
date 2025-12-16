import java.util.List;

public class LinearTrendForecaster implements Forecaster {

    @Override
    public double forecast(List<Integer> sales, int nextPeriod)
            throws InsufficientDataException {

        if (sales.size() < 2) {
            throw new InsufficientDataException("Need at least 2 months of data.");
        }

        int n = sales.size();
        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0;

        for (int i = 0; i < n; i++) {
            int month = i + 1;
            int sale = sales.get(i);

            sumX += month;
            sumY += sale;
            sumXY += month * sale;
            sumX2 += month * month;
        }

        double slope = (n * sumXY - sumX * sumY)
                      / (n * sumX2 - sumX * sumX);

        double intercept = (sumY - slope * sumX) / n;

        return intercept + slope * nextPeriod;
    }
}

