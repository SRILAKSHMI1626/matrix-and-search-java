package com.Matrix;

public class TransposeMatrix {

	public static void main(String[] args) {
		int [][]  arr= {
				{4,5,6},
				{7,3,8},
				{9,2,1}
		};
		System.out.println("original matrix:");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.println(arr[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Transpose Matrix:");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.println(arr[j][i]+" ");
			}
			System.out.println();
		}
	}
	

}
