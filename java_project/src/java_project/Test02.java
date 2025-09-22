package java_project;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Test02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		int num = -1;
			try {
				while(num != 0) {
					System.out.println("숫자입력 (0 종료)>");
					num = scan.nextInt();
					System.out.println("당신이 입력한 숫자는 > "+ num);
					if(num == 0) {
						break;
					}
				}
			} catch (InputMismatchException e) {
				// TODO: handle exception
				System.out.println("숫자만 입력해주세요.");
				//e.printStackTrace();
			}
			
		
		System.out.println("종료");
		scan.close();

	}

}
