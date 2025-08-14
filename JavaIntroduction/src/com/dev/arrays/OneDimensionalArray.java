package com.dev.arrays;

public class OneDimensionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[]=new String[4];
		arr[0]="Hi";
		arr[1]="I";
		arr[2]="am";
		arr[3]="amruth";
		System.out.println(arr.length);
		for(String s:arr)
		{
			System.out.print(s+" ");
		}
		int x=10;
		int res=--x+x---x+--x;
		System.out.println(res);
		System.out.println(x);
		int res1=x+++-x++-x--;
		System.out.println(res1);
	}

}
