package javaswift;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class lists {

	public static List<Integer> mergeSortedLists(List<Integer> list1, List<Integer> list2) {
		List<Integer> result = new ArrayList<>();
		int i = 0, j = 0;

		while (i < list1.size() && j < list2.size()) {
			if (list1.get(i) <= list2.get(j)) {
				result.add(list1.get(i));
				i++;
			} else {
				result.add(list2.get(j));
				j++;
			}
		}

		while (i < list1.size()) {
			result.add(list1.get(i));
			i++;
		}

		while (j < list2.size()) {
			result.add(list2.get(j));
			j++;
		}

		return result;
	}

	public static void main(String[] args) {
		List<Integer> list1 = Arrays.asList(1, 2, 4);
		List<Integer> list2 = Arrays.asList(1, 3, 4);

		List<Integer> merged = mergeSortedLists(list1, list2);
		System.out.println(merged);
	}
}