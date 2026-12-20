package µÚ¾ÅÕÂ;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Account {
	private long id;
	private double amount;
	private String date;
	public Account() {
		this.id = 0;
		this.amount = 0;
		this.date = "";
	}
	public long getId() {
		return id;
	}
	
	public Account(long id, double amount, String date) {
		this.id = id;
		this.amount = amount;
		this.date = date;
	}
	public void setId(long id) {
		this.id = id;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public Account read() {
		Account account = new Account() ;
		try {
			DataInputStream dis = new DataInputStream(new FileInputStream("account.txt"));
			account.setId(dis.readLong());
			account.setDate(dis.readUTF());
			account.setAmount(dis.readDouble());
			dis.close();
		}catch (Exception e) {
			e.printStackTrace();
			}
		return account;
		}
		public void write() {
			try {
				DataOutputStream dos = new DataOutputStream(new FileOutputStream("account.txt"));
				dos.writeLong(this.id);
				dos.writeUTF(this.date);
				dos.writeDouble(this.amount);
				dos.close();
			}catch (Exception e) {
				e.printStackTrace();
			}
		}
		public static Account[] readAccount() {
			Account[] accounts = new Account[10];
			try {
				DataInputStream dis = new DataInputStream(new FileInputStream("account.txt"));
				for (int i = 0; i<accounts.length; i++) {
					accounts[i] = new Account();
					accounts[i].setId(dis.readLong());
					accounts[i].setDate(dis.readUTF());
					accounts[i].setAmount(dis.readDouble());
				}
				dis.close();
			}
			catch (Exception e) {
				e.printStackTrace();
			}
			return accounts;
		}
		public static boolean writeAccount(Account[] accounts) {
			boolean flag = true;
			try {
				DataOutputStream dos = new DataOutputStream(new FileOutputStream("account.txt"));
				for (int i=0;i<accounts.length;i++) {
					dos.writeLong(accounts[i].getId());
					dos.writeUTF(accounts[i].getDate());
					dos.writeDouble(accounts[i].getAmount());
				}
				dos.close();
			}catch (Exception e) {
				flag =false;
			}
			return flag;
		}
		
		public static void main (String[] args) {
			Account[] accounts = new Account[10];
			for (int i = 0; i< accounts.length;i++) {
				accounts[i] = new Account(i,i*1000,"2026-05-31");
			}
			writeAccount(accounts);
			accounts = readAccount();
			for (int i = 0;i < accounts.length; i++) {
				System.out.println(accounts[i].getId()+" "
						+ accounts[i].getDate() +" "
						+ accounts[i].getAmount());
			}
		}
}



















