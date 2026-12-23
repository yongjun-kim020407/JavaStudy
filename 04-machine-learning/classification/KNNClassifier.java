
import java.util.*;

public class KNNClassifier {

    static class DataPoint {
        double x;
        double y;
        String label;

        DataPoint(double x, double y, String label) {
            this.x = x;
            this.y = y;
            this.label = label;
        }
    }

    // Calculate Euclidean distance
    static double distance(DataPoint a, DataPoint b) {
        double dx = a.x - b.x;
        double dy = a.y - b.y;

        return Math.sqrt(dx * dx + dy * dy);
    }

    // Predict the class using K nearest neighbors
    static String predict(
            List<DataPoint> trainingData,
            DataPoint target,
            int k) {

        List<DataPoint> sorted = new ArrayList<>(trainingData);

        sorted.sort(
            Comparator.comparingDouble(
                point -> distance(point, target)
            )
        );

        Map<String, Integer> votes = new HashMap<>();

        for (int i = 0; i < k; i++) {
            String label = sorted.get(i).label;
            votes.put(label, votes.getOrDefault(label, 0) + 1);
        }

        return votes.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow()
                .getKey();
    }

    public static void main(String[] args) {

        List<DataPoint> trainingData = new ArrayList<>();

        trainingData.add(new DataPoint(1, 2, "A"));
        trainingData.add(new DataPoint(2, 3, "A"));
        trainingData.add(new DataPoint(3, 3, "A"));

        trainingData.add(new DataPoint(7, 8, "B"));
        trainingData.add(new DataPoint(8, 8, "B"));
        trainingData.add(new DataPoint(8, 9, "B"));

        DataPoint target = new DataPoint(2, 4, "?");

        int k = 3;

        String result = predict(trainingData, target, k);

        System.out.println("Target: (" +
                target.x + ", " + target.y + ")");

        System.out.println("Predicted class: " + result);
    }
}
