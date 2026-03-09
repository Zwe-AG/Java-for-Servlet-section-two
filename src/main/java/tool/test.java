package tool;

import java.util.Scanner;


public class test {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int line = sc.nextInt();
        // System.out.println(line);
        String S = sc.next();
        int score = 0;
        for (int i = 0 ;i<line;i++) {
            if (S.charAt(i) == 'o'){
            	score += 10 ;
            } 
        }
        
        System.out.println(score);
        sc.close();
    }
}