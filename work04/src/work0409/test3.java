package work0409;

import java.util.Scanner;

public class test3 {

	public static void main(String[] args) {
		
		int row = 2, column = 3;
		
		int[][] firstMatrix = { {2,3,4}, {3,2,1} } ;
		int[][] secondMatrix = { {1,2,3}, {-4,-2,1} } ;
		
		int[][] sum = new int[row][column];
		for (int i =0; i< row; i++) {
			for(int j =0; j< column; j++) {
				sum[i][j] = firstMatrix[i][j] + secondMatrix[i][j];
				}
			}
		System.out.println("두 행렬의 합: ");
		for (int i = 0; i< row; i++) {
			for(int j=0; i < column; j++) {
				System.out.println(sum[i][j] + " ");
			}
			System.out.println("");
		}
	}
}
