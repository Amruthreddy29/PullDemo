package com.dev.stringreferencedemo;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Welcome to Deloitte 2025 !!!";
		int uc=0;
		int lc=0;
		int digit=0;
		int sc=0;
		int ws=0;
		for(char s:str.toCharArray()) {
			if(Character.isUpperCase(s)) {
				uc++;
				
			}else if(Character.isLowerCase(s)) {
				lc++;
				
			}else if(Character.isDigit(s)) {
				digit++;
				
			}else if(Character.isWhitespace(s)) {
				ws++;
				
			}else {
				sc++;
			}
		}
		System.out.println(uc+" "+lc+" "+digit+" "+);
	}

}
