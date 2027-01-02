""""Deterministic stratified train/test splitting without third-party dependencies."""
from __future__ import annotations

import random
from collections import defaultdict
from typing import Sequence, TypeVar

T = TypeVar("T")


def stratified_train_test_split(
    samples: Sequence[T], labels: Sequence[object], *, test_size: float = 0.2, seed: int = 42
) -> tuple[list[T], list[T], list[object], list[object]]:
    """Split aligned samples/labels while preserving each class's proportions.

    Every class must have at least two samples so it can appear in both splits.
    Test allocation is rounded per class and clamped to [1, class_size - 1].
    """
    if len(samples) != len(labels):
        raise ValueError("samples and labels must have the same length")
    if not samples:
        raise ValueError("samples and labels must not be empty")
    if not 0.0 < test_size < 1.0:
        raise ValueError("test_size must be between 0 and 1")

    by_class: dict[object, list[int]] = defaultdict(list)
    for index, label in enumerate(labels):
        by_class[label].append(index)
    for label, indices in by_class.items():
        if len(indices) < 2:
            raise ValueError(f"class {label!r} needs at least two samples")

    rng = random.Random(seed)
    train_indices: list[int] = []
    test_indices: list[int] = []
    for indices in by_class.values():
        shuffled = indices.copy()
        rng.shuffle(shuffled)
        count = min(len(shuffled) - 1, max(1, round(len(shuffled) * test_size)))
        test_indices.extend(shuffled[:count])
        train_indices.extend(shuffled[count:])

    rng.shuffle(train_indices)
    rng.shuffle(test_indices)
    return (
        [samples[i] for i in train_indices],
        [samples[i] for i in test_indices],
        [labels[i] for i in train_indices],
        [labels[i] for i in test_indices],
    )


if __name__ == "__main__":
    X = [[i, i % 3] for i in range(20)]
    y = ["spam" if i < 15 else "ham" for i in range(20)]
    X_train, X_test, y_train, y_test = stratified_train_test_split(X, y, test_size=0.25)
    labels = sorted(set(y))
    print(f"train={len(X_train)}, test={len(X_test)}")
    print(f"train class counts: { {label: y_train.count(label) for label in labels} }")
    print(f"test class counts: { {label: y_test.count(label) for label in labels} }")
