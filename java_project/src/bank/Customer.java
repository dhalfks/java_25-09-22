package bank;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Customer {
	private String bankName; //은행명 
	private String name; //예금주
    private String accountNumber; //계좌번호
    private int balance; //잔액
    
    public Customer(String name, String accountNumber, int balance, String bankName) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.bankName = bankName;
        loadFromFile(); // 기존 통장 파일이 있으면 불러오기
    }

    private String getFileName() {
        return name + "_" + bankName + ".txt";
    }

    private void saveTransaction(String action, int amount) {
        try (FileWriter fw = new FileWriter(getFileName(), true);
             PrintWriter pw = new PrintWriter(fw)) {
            pw.println(action + " : " + amount + "원, 현재 잔액 = " + balance + "원");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 파일에서 최종 잔액 불러오기 (마지막 줄 읽기)
    private void loadFromFile() {
        File file = new File(getFileName());
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line, lastLine = null;
            while ((line = br.readLine()) != null) {
                lastLine = line;
            }
            if (lastLine != null && lastLine.contains("현재 잔액")) {
                String[] parts = lastLine.split("현재 잔액 = ");
                balance = Integer.parseInt(parts[1].replace("원", "").trim());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void deposit(int amount) {
        balance += amount;
        System.out.println(amount + "원 입금 완료. 현재 잔액: " + balance + "원");
        saveTransaction("입금", amount);
    }

    public void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(amount + "원 출금 완료. 현재 잔액: " + balance + "원");
            saveTransaction("출금", amount);
        } else {
            System.out.println("잔액 부족! 출금 실패");
        }
    }

    public void transfer(Customer to, int amount) {
        if (balance >= amount) {
            balance -= amount;
            to.balance += amount;
            System.out.println(to.name + "님께 " + amount + "원 송금 완료. 현재 잔액: " + balance + "원");
            saveTransaction("송금 → " + to.name, amount);
            to.saveTransaction("송금 ← " + name, amount);
        } else {
            System.out.println("잔액 부족! 송금 실패");
        }
    }

    public void showAccountInfo() {
        System.out.println("계좌번호: " + accountNumber + ", 이름: " + name + ", 은행: " + bankName + ", 잔액: " + balance + "원");
        System.out.println("거래내역 (최근):");
        try (BufferedReader br = new BufferedReader(new FileReader(getFileName()))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(" - " + line);
            }
        } catch (IOException e) {
            System.out.println("거래내역이 없습니다.");
        }
    }

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	@Override
	public String toString() {
		return "[bankName=" + bankName + ", name=" + name + ", accountNumber=" + accountNumber + ", balance="
				+ balance + "]";
	}
    
    
}
