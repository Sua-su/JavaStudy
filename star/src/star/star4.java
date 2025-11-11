package star;

import java.util.Scanner;
public class star4 {

	public static void main(String[] args) {
		
        Scanner a = new Scanner(System.in);
        System.out.print("2의 거듭제곱 입력 :  ");
        int n = a.nextInt();

        char[][] t = new char[n][2 * n - 1]; 
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2 * n - 1; j++) {
                t[i][j] = ' '; 
            }
        }

        t2(t, n, 0, n - 1); 

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2 * n - 1; j++) {
                System.out.print(t[i][j]);
            	}
            System.out.println();
      }
					}

   public static void t2(char[][] q, int s, int r, int c) {
        if (s == 1) { 
            q[r][c] = '*';
            return;
        }

        int half = s / 2;

        t2(q, half, r, c);

        t2(q, half, r + half, c - half);

        t2(q, half, r + half, c + half);
        
    		}

	}
