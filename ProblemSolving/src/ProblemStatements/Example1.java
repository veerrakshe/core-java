package ProblemStatements;

import java.util.ArrayList;
import java.util.List;

public class Example1 {
	public void totalCount() {
		List<String> str = new ArrayList<String>();
		str.add("A");
		str.add("B");
		str.add("C");
		System.out.println("-->" + str.size());
	}

	public void empty() {
		List<String> str = new ArrayList<String>();
		str.add("A");
		str.add("B");
		str.add("C");
		System.out.println("-->" + str.isEmpty());
	}

	public void find() {
		List<String> str = new ArrayList<String>();
		str.add("A");
		str.add("B");
		str.add("C");
		System.out.println("-->" + str.contains("A"));
	}

	public void findIndex() {
		List<String> str = new ArrayList<String>();
		str.add("A");
		str.add("B");
		str.add("C");
		System.out.println("-->" + str.indexOf("B"));
	}

	public void transformArrayList() {
		List<String> str = new ArrayList<String>();
		str.add("1");
		str.add("10");
		str.add("11");
		System.out.println("-->" + str.toArray());
	}

	public static void main(String[] args) {
		System.out.println("---01. Total Count Of elements stored---");
		Example1 ex = new Example1();
		ex.totalCount();
		System.out.println("---02. Check if elements are empty or not");
		ex.empty();
		System.out.println("---03. Whether a specific element exist or not");
		ex.find();
		System.out.println("---04. Get index of specific element---");
		ex.findIndex();
		ex.transformArrayList();
	}
}
