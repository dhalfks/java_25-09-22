package day04;

public class Array03 {

	public static void main(String[] args) {
		// arr배열의 최대값, 최소값, 합계, 평균 출력
		int arr[] = {6,78,58,69,84,100,26,35,69,75,96};
		int max=arr[0];  //96 
		int min=arr[0];
		int sum=0;
		double avg=0;
		
		// length = 11  / index = 0~10 
		for(int i=0; i<arr.length; i++) {
			
			max = Math.max(max, arr[i]);
			min = Math.min(min, arr[i]);
			
//			if(max < arr[i]) {
//				max = arr[i];
//			}
//			if(min > arr[i]) {
//				min = arr[i];
//			}
			sum += arr[i];
		}
		avg = (double)sum / arr.length;
		System.out.println("max:"+max+" / min:"+min);
		System.out.println("sum:"+sum+" / avg:"+avg);
		System.out.printf("avg: %.2f", avg);
		
	}

}
