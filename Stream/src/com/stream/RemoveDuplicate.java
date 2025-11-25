package com.stream;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class RemoveDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> remove=Arrays.asList(3,2,6,2,1,5,13,4,2,4,3,5,2,5,3,46,8,9,5,6);
		List<Integer> remove2=Arrays.asList(3,2,6,2,1,5,13,4,2,4,3,5,2,5,3,46,8,9,5,6);
		
		
		HashSet<Integer>seen=new HashSet<>();
		HashSet<Integer>seen2=new HashSet<>();
		
		List<Integer>unique=remove.stream().filter(seen::add).collect(Collectors.toList());
		List<Integer>unique2=remove.stream().filter(i->!seen.add(i)).collect(Collectors.toList());
		
		System.out.print(unique);
		
		System.out.print(unique2);
		
	}//op-> [3, 2, 6, 1, 5, 13, 4, 46, 8, 9] remove duplicate
	//[3, 2, 6, 	2, 1, 5, 13, 4, 2, 4, 3, 5, 2, 5, 3, 46, 8, 9, 5, 6]

}
