

package net.fabricmc.loom.test.util

class CartesianProduct {
	static <T> List<List<T>> addValuesToEach(List<? extends List<? extends T>> input, List<? extends T> values) {
		List<List<T>> result = []

		for (List<? extends T> row in input) {
			for (T value in values) {
				List<T> newRow = new ArrayList<>(row)
				newRow.add(value)
				result.add(newRow)
			}
		}

		return result
	}

	static <T> List<List<T>> addValuesToEach(List<? extends List<? extends T>> input, List<? extends T>... values) {
		List<List<T>> result = input

		for (List<? extends T> valueList in values) {
			result = addValuesToEach(result, valueList)
		}

		return result
	}
}
