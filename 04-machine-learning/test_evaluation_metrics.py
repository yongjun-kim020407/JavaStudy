import unittest

from evaluation_metrics import classification_report, confusion_matrix


class ClassificationMetricsTest(unittest.TestCase):
    def test_confusion_matrix_uses_true_rows_and_predicted_columns(self):
        labels, matrix = confusion_matrix([0, 0, 1], [0, 1, 1])
        self.assertEqual(labels, [0, 1])
        self.assertEqual(matrix, [[1, 1], [0, 1]])

    def test_accuracy_and_macro_f1(self):
        report = classification_report([0, 0, 1, 1], [0, 1, 1, 1])
        self.assertAlmostEqual(report["accuracy"], 0.75)
        self.assertAlmostEqual(report["per_class"][0]["precision"], 1.0)
        self.assertAlmostEqual(report["per_class"][0]["recall"], 0.5)
        self.assertAlmostEqual(report["macro_f1"], (2 / 3 + 0.8) / 2)

    def test_zero_division_returns_zero(self):
        report = classification_report([0, 1], [0, 0])
        self.assertEqual(report["per_class"][1]["precision"], 0.0)
        self.assertEqual(report["per_class"][1]["recall"], 0.0)
        self.assertAlmostEqual(report["macro_f1"], 1 / 3)

    def test_invalid_inputs(self):
        with self.assertRaises(ValueError):
            confusion_matrix([0], [])
        with self.assertRaises(ValueError):
            confusion_matrix([], [])


if __name__ == "__main__":
    unittest.main()
