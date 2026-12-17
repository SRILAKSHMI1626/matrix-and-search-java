package com.Matrix;

public class ReverseMatrix {

	public static void main(String[] args) {
		int[][] arr= {
				{6,7,4},
				{3,2,1},
				{8,5,6}
				
		};
		System.out.println("original reversematrix");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		for(int i=0;i<arr.length;i++) {
			int start=0;
			int end =arr[i].length-1;
			while(start<end) {
				int temp=arr[i][start];
				arr[i][start]=arr[i][end];
				arr[i][end]=temp;
				start++;
				end--;
			}
		}
		System.out.println("after reversematrix");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		
	}

}
