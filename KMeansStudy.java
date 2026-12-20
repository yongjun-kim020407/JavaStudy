
import java.util.*;

public class KMeansStudy {

    static class Point {
        double x;
        double y;

        Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {

        // 학습 데이터
        Point[] data = {
            new Point(1, 2),
            new Point(2, 1),
            new Point(2, 3),
            new Point(8, 8),
            new Point(9, 8),
            new Point(8, 9)
        };

        // 군집 중심 초기화
        Point[] centers = {
            new Point(1, 2),
            new Point(8, 8)
        };

        int k = 2;
        int[] labels = new int[data.length];

        // 반복 학습
        for (int iteration = 0; iteration < 10; iteration++) {

            // 각 데이터를 가까운 중심에 배정
            for (int i = 0; i < data.length; i++) {

                double minDistance = Double.MAX_VALUE;

                for (int j = 0; j < k; j++) {

                    double dx = data[i].x - centers[j].x;
                    double dy = data[i].y - centers[j].y;

                    double distance = dx * dx + dy * dy;

                    if (distance < minDistance) {
                        minDistance = distance;
                        labels[i] = j;
                    }
                }
            }

            // 군집별 좌표 합계
            double[] sumX = new double[k];
            double[] sumY = new double[k];
            int[] count = new int[k];

            for (int i = 0; i < data.length; i++) {

                int cluster = labels[i];

                sumX[cluster] += data[i].x;
                sumY[cluster] += data[i].y;
                count[cluster]++;
            }

            // 군집 중심 업데이트
            for (int j = 0; j < k; j++) {

                if (count[j] > 0) {
                    centers[j].x = sumX[j] / count[j];
                    centers[j].y = sumY[j] / count[j];
                }
            }
        }

        // 결과 출력
        System.out.println("=== K-Means 군집화 결과 ===");

        for (int i = 0; i < data.length; i++) {
            System.out.printf(
                "(%.1f, %.1f) -> Cluster %d%n",
                data[i].x,
                data[i].y,
                labels[i] + 1
            );
        }

        System.out.println("\n군집 중심:");

        for (int i = 0; i < k; i++) {
            System.out.printf(
                "Cluster %d: (%.2f, %.2f)%n",
                i + 1,
                centers[i].x,
                centers[i].y
            );
        }
    }
}
