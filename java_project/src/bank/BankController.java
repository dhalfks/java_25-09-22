package bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankController {
	
	private List<Bank> bank = new ArrayList<>();
	private Customer myBank;
	
	public void addBank() {
		bank.add(new Bank("우리은행"));
		bank.add(new Bank("신한은행"));
	}
	
	public void addCustomer() {
		bank.get(0).addCustomer(new Customer("홍길동", "1001", 10000, bank.get(0).getBankName()));
		bank.get(0).addCustomer(new Customer("이순신", "1002", 20000, bank.get(0).getBankName()));
		bank.get(0).addCustomer(new Customer("짱구", "1003", 30000, bank.get(0).getBankName()));
		bank.get(1).addCustomer(new Customer("홍길동", "2001", 10000, bank.get(1).getBankName()));
		bank.get(1).addCustomer(new Customer("이순신", "2002", 20000, bank.get(1).getBankName()));
		bank.get(1).addCustomer(new Customer("짱아", "2003", 30000, bank.get(1).getBankName()));
	}
	
	public void myBank(Scanner scan) {
		// 내 계좌설정
		System.out.println("--내 계좌 설정--");
		
		this.myBank = searchBank(scan);
		if(this.myBank == null) {
			throw new RuntimeException();
		}
		myBank.showAccountInfo();			
	
	}
	
	public Customer searchBank(Scanner scan) {
		System.out.println("은행 >");
		System.out.println("1.우리은행\n2.신한은행");
		String num = scan.next();
		if(Integer.parseInt(num) >2) {
			System.out.println("은행선택 오류!!");
			return null;
		}
		String bank = num.equals("1") ? "우리은행" : "신한은행";
		
		System.out.print("계좌번호 입력 > ");
        String account = scan.next();
		Customer customer = null;
        for(Bank b : this.bank) {
        	if(b.getBankName().equals(bank)) {
        		customer = b.findCustomer(account);
        		if (customer == null) {
        			System.out.println("해당 계좌가 존재하지 않습니다.");
        			break;
        		}
        	}
        }
        return customer;
	}
	
	public void deposit(Scanner scan) {
		// 입금메뉴
       
		System.out.print("입금 금액: ");
        int depositAmount = scan.nextInt();
        myBank.deposit(depositAmount);		
	}

	public void withdraw(Scanner scan) {
		// 출금메뉴
       
		System.out.print("출금 금액: ");
        int withdrawAmount = scan.nextInt();
        myBank.withdraw(withdrawAmount);
	}

	public void transfer(Scanner scan) {
		// 송금메뉴
		System.out.println("송금할 은행/계좌번호 입력 >");
		
		Customer toCustomer = searchBank(scan);
        
        if (toCustomer == null) {
            System.out.println("상대 계좌가 존재하지 않습니다.");
            return;
        }
        System.out.print("송금 금액: ");
        int transferAmount = scan.nextInt();
        myBank.transfer(toCustomer, transferAmount);
	}

	public void accountPrint() {
		// 내 계좌 확인
		myBank.showAccountInfo();
		
	}
	

}
