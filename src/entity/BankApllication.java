package entity;

public class BankApllication {

		    public static void main(String[] args) {

		        AccountRepository accountRepository = new AccountRepositoryImpl();

		        AccountService accountService =
		                new AccountService(accountRepository);

		        AuthenticationService authenticationService =
		                new AuthenticationService(accountRepository);

		        Menu menu = new Menu(accountService, authenticationService);
		        menu.start();
		    }
		
	

}
