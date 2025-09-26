package com.huang;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Scanner;

public class component01 {
	int a,b,c;
	public component01(int a, int b, int c) {
		this.a = a;
		this.b = b;
		this.c = c;
		
	}
	static Integer add(Integer a, Integer b) {
		return a + b;
	}
	
	public static void main(String[] args) throws FileNotFoundException {
		String a = "aaa";
		Scanner sc = new Scanner(System.in);
		LinkedList<component01> list = new LinkedList<component01>();
		ArrayList arrayList = new ArrayList();
		arrayList.stream().sorted();
		arrayList.add(component01.add(1,2));
		arrayList.forEach(System.out::println);
		
		InputStream ips = new FileInputStream("./1.txt");
		InputStream bis = new BufferedInputStream(ips,1024*1024);
		
		
	}
}
