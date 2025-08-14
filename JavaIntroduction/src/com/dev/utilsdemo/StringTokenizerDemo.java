package com.dev.utilsdemo;

import java.util.StringTokenizer;

public class StringTokenizerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Welcome to deloitte !!!";
		StringTokenizer tokens=new StringTokenizer(str);
		while (tokens.hasMoreTokens()) {
		    String s = tokens.nextToken();
		    System.out.println(s);
		}

	}

}
