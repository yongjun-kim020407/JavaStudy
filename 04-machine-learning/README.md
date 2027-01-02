# 04. Machine Learning

머신러닝의 핵심 개념을 직접 구현하고 실험 결과를 기록합니다.

## 학습 범위
- 지도 학습과 비지도 학습
- K-최근접 이웃(KNN)
- K-Means 군집화
- 선형·로지스틱 회귀
- 의사결정나무와 앙상블
- 데이터 전처리와 특성 스케일링
- 모델 평가와 과적합

## 실험 기록 기준
- 데이터 출처와 특성 설명
- 전처리 및 학습·검증 데이터 분리 방법
- 모델과 하이퍼파라미터
- 평가 지표와 결과
- 한계 및 개선 방향

기존 KNN, K-Means 등 학습 코드는 이 영역의 기준에 맞춰 정리합니다.


## Classification evaluation metrics (from scratch)

`evaluation_metrics.py` implements a small, dependency-free evaluation module for integer class labels.

- **Confusion matrix:** rows represent actual labels; columns represent predicted labels.
- **Accuracy:** total correct predictions divided by the number of samples.
- **Precision / recall / F1:** calculated per class using one-vs-rest counts.
- **Macro-F1:** unweighted mean of per-class F1, making each class contribute equally.
- A zero denominator produces `0.0`; mismatched or empty inputs raise `ValueError`.

Run the example and tests with Python 3.10+:

```bash
python evaluation_metrics.py
python -m unittest -v test_evaluation_metrics.py
```

The tests cover matrix orientation, accuracy, macro-F1, zero-division behavior, and invalid inputs. This is an educational implementation; compare its output with a trusted library such as scikit-learn when validating a production experiment.


## Stratified train/test split

`stratified_split.py` provides a deterministic, dependency-free split for classification datasets. Unlike a plain random split, it allocates test examples within each class so minority classes remain represented in both training and test data.

- Samples and labels stay aligned; the function returns `X_train, X_test, y_train, y_test`.
- `test_size` must be strictly between 0 and 1; `seed` makes the split reproducible.
- Every class needs at least two samples. A class with one sample raises `ValueError` because it cannot appear in both partitions.
- Per-class test counts are rounded and clamped to at least one and at most class-size minus one. For very small classes this means the exact requested ratio may not be achievable.

Run with Python 3.10+:

```bash
python stratified_split.py
python -m unittest -v test_stratified_split.py
```

This is an educational helper, not a replacement for a thoroughly validated production data-splitting library. Keep all preprocessing and model fitting inside the training partition to avoid data leakage.
