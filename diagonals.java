package com.Matrix;

public class diagonals {

	public static void main(String[] args) {
		int[][] arr= {
				{6,7,4},
				{3,2,1},
				{8,5,6}
		};
		System.out.println("Primary Diagonal");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i][i]);
			
		}
		System.out.println("Secondary Diagonal");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i][arr.length-1-i]);
		}

	}

}
