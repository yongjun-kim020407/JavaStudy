import unittest
from stratified_split import stratified_train_test_split


class StratifiedSplitTests(unittest.TestCase):
    def setUp(self):
        self.samples = list(range(20))
        self.labels = ["majority"] * 15 + ["minority"] * 5

    def test_preserves_each_class_in_both_splits(self):
        _, _, train_y, test_y = stratified_train_test_split(
            self.samples, self.labels, test_size=0.2
        )
        self.assertEqual(train_y.count("majority"), 12)
        self.assertEqual(test_y.count("majority"), 3)
        self.assertEqual(train_y.count("minority"), 4)
        self.assertEqual(test_y.count("minority"), 1)

    def test_reproducible_for_same_seed(self):
        first = stratified_train_test_split(self.samples, self.labels, seed=7)
        second = stratified_train_test_split(self.samples, self.labels, seed=7)
        self.assertEqual(first, second)

    def test_partitions_all_samples_without_overlap(self):
        train_x, test_x, _, _ = stratified_train_test_split(self.samples, self.labels)
        self.assertEqual(sorted(train_x + test_x), self.samples)
        self.assertTrue(set(train_x).isdisjoint(test_x))

    def test_rejects_mismatched_lengths(self):
        with self.assertRaises(ValueError):
            stratified_train_test_split([1, 2], ["a"])

    def test_rejects_singleton_class(self):
        with self.assertRaises(ValueError):
            stratified_train_test_split([1, 2, 3], ["a", "a", "b"])

    def test_rejects_invalid_test_size(self):
        with self.assertRaises(ValueError):
            stratified_train_test_split(self.samples, self.labels, test_size=1.0)


if __name__ == "__main__":
    unittest.main()
