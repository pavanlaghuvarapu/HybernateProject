package onetoManyusingBank;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Account {
	
	@Id
	private int accountId;
	private String accountName;
	private String acountLoc;
	
	public Account() {
		
	}
	public int getAccountId() {
		return accountId;
	}
	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}
	public String getAccountName() {
		return accountName;
	}
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}
	public String getAcountLoc() {
		return acountLoc;
	}
	public void setAcountLoc(String acountLoc) {
		this.acountLoc = acountLoc;
	}

}
