package java_project;

import java.util.Scanner;

public class Dice {

	public static void main(String[] args) {
		// 주사위 던지기 게임
		
		Scanner scan = new Scanner(System.in);

		int sum = 0; // 거리 누적 값 (주사위 누적)
		int count = 0; // 주사위 던진 횟수 (이동횟수)
		int last = 30; // 최종 목표 이동 수
		
		String[] board = new String[30];
		String p1 = "[", p2 = "]";
		String p = "🧡";
		for (int i = 0; i < board.length; i++) {
			board[i] = p1.concat(String.valueOf(i + 1)).concat(p2);
		}
		int c=0;
//		for (String b : board) {
//			c++;
//			System.out.print(b+" ");
//			if(c == 5) {
//				System.out.println();
//				c=0;
//			}
//		}
		for (String b : board) {
			System.out.print(b);
		}
		
		
		System.out.println();
		
		System.out.println("게임시작~!! 주사위를 던져주세요.(enter)");
		while (sum < last) {

			scan.nextLine(); // enter를 이용하여 주사위를 던질 수 있게 해줌
			int random = (int) (Math.random() * 6) + 1;
			System.out.println("주사위 : " + random);
			// 발생거리 합산
			sum += random;
			count++;
			
			for(int i=0; i<board.length; i++) {
				board[i] = p1.concat(String.valueOf(i + 1)).concat(p2);
			}
			
			if(sum >=last) {
				board[board.length-1] = p1.concat(p).concat(p2);
			}else {
				board[sum-1] = p1.concat(p).concat(p2);				
			}
			
			for (String b : board) {
				System.out.print(b);
			}
			
//			for (String b : board) {
//				c++;
//				System.out.print(b+" ");
//				if(c == 5) {
//					System.out.println();
//					c=0;
//				}
//			}
			
			//System.out.println(random + "칸 전진 => " + (last - sum) + "칸 남았습니다.");
		}
		System.out.println();
		System.out.println("도착~!!, 총이동횟수:" + count);

		scan.close();

	}

}
