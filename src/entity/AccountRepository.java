package entity;

public interface AccountRepository {
	void save(BankAccount account);
    BankAccount findByAccountNumber(long accountNumber);
}

