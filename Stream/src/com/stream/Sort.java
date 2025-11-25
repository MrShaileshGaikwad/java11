package com.stream;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Sort {
public static void main(String[] args) {
	List<Integer>list= Arrays.asList(1,3,4,5,2,3,7,8,95,7,6);
	List<Integer>sorted=list.stream().distinct().sorted(Comparator.reverseOrder()).toList();//[95, 8, 7, 6, 5, 4, 3, 2, 1]
	//List<Integer>sorted=list.stream().distinct().sorted().collect(Collectors.toList());//[1, 2, 3, 4, 5, 6, 7, 8, 95]
	System.out.println(sorted);
	
	
	List<String> names= Arrays.asList("shailesh","ganmesh","ramesh","ram","sham");
	List<String>length=names.stream().distinct().sorted(Comparator.comparing(String::length)).toList();
	System.err.println(length);//[ram, sham, ramesh, ganmesh, shailesh]
	
	String longString = names.stream()
	        .max((s1, s2) -> s1.length() - s2.length())
	        .orElse(null);
System.err.println(longString);//shailesh
	
	int max=list.stream().max(Comparator.naturalOrder()).orElse(0);
	System.err.println(max);//95
	
	
	List<String> nameList = Arrays.asList("Banana", "Apple", "Cat", "Andrew");

	long count = nameList.stream()
	        .filter(s -> s.startsWith("A"))
	        .count();

	System.out.println(count); // 2
	LocalTime t= LocalTime.now();
	LocalDate d = LocalDate.now();
	LocalDate birth = LocalDate.of(1995,11, 17);
	Period p = Period.between(birth, d);
System.err.println(p +" p "+ " birth >>"+ birth + ">>d>> " + d +">>>"+ t);
}
}
