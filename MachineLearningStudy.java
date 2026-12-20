
import java.util.*;

public class MachineLearningStudy {

    public static void main(String[] args) {

        // 학습 데이터: 공부 시간과 시험 점수
        double[] hours = {1, 2, 3, 4, 5};
        double[] scores = {50, 60, 70, 80, 90};

        // 평균 계산
        double avgX = Arrays.stream(hours).average().orElse(0);
        double avgY = Arrays.stream(scores).average().orElse(0);

        // 선형 회귀의 기울기 계산
        double numerator = 0;
        double denominator = 0;

        for (int i = 0; i < hours.length; i++) {
            numerator += (hours[i] - avgX) * (scores[i] - avgY);
            denominator += Math.pow(hours[i] - avgX, 2);
        }

        double slope = numerator / denominator;
        double intercept = avgY - slope * avgX;

        // 새로운 데이터 예측
        double newHours = 6;
        double prediction = slope * newHours + intercept;

        System.out.println("=== 머신러닝 선형 회귀 ===");
        System.out.println("기울기: " + slope);
        System.out.println("절편: " + intercept);
        System.out.println("공부 시간: " + newHours + "시간");
        System.out.println("예측 점수: " + prediction + "점");
    }
}
