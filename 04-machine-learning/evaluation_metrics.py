"""Dependency-free classification metrics for integer class labels.

The confusion matrix uses rows for true labels and columns for predictions.
Labels are sorted so matrix positions are deterministic.
"""
from __future__ import annotations

from typing import Sequence


def confusion_matrix(y_true: Sequence[int], y_pred: Sequence[int]) -> tuple[list[int], list[list[int]]]:
    if len(y_true) != len(y_pred):
        raise ValueError("y_true and y_pred must have the same length")
    if not y_true:
        raise ValueError("at least one sample is required")

    labels = sorted(set(y_true) | set(y_pred))
    index = {label: i for i, label in enumerate(labels)}
    matrix = [[0 for _ in labels] for _ in labels]
    for actual, predicted in zip(y_true, y_pred):
        matrix[index[actual]][index[predicted]] += 1
    return labels, matrix


def classification_report(y_true: Sequence[int], y_pred: Sequence[int]) -> dict:
    labels, matrix = confusion_matrix(y_true, y_pred)
    total = len(y_true)
    correct = sum(matrix[i][i] for i in range(len(labels)))
    per_class = {}
    f1_values = []

    for i, label in enumerate(labels):
        tp = matrix[i][i]
        fp = sum(matrix[row][i] for row in range(len(labels))) - tp
        fn = sum(matrix[i]) - tp
        precision = tp / (tp + fp) if tp + fp else 0.0
        recall = tp / (tp + fn) if tp + fn else 0.0
        f1 = 2 * precision * recall / (precision + recall) if precision + recall else 0.0
        per_class[label] = {"precision": precision, "recall": recall, "f1": f1, "support": sum(matrix[i])}
        f1_values.append(f1)

    return {
        "labels": labels,
        "confusion_matrix": matrix,
        "accuracy": correct / total,
        "macro_f1": sum(f1_values) / len(f1_values),
        "per_class": per_class,
    }


if __name__ == "__main__":
    actual = [0, 0, 1, 1, 2, 2]
    predicted = [0, 1, 1, 1, 0, 2]
    report = classification_report(actual, predicted)
    print("labels:", report["labels"])
    print("confusion matrix (rows=true, columns=predicted):")
    for row in report["confusion_matrix"]:
        print(row)
    print(f"accuracy: {report['accuracy']:.3f}")
    print(f"macro-F1: {report['macro_f1']:.3f}")
