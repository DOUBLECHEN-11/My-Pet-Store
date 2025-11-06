package xju.web.mypetstore.service;

import xju.web.mypetstore.domain.Account;
import xju.web.mypetstore.persistence.AccountDao;
import xju.web.mypetstore.persistence.Impl.AccountDaoImpl;

public class AccountService {

    private AccountDao accountDAO = new AccountDaoImpl();
    private AccountDao accountDao;
    public AccountService() {
        this.accountDao = new AccountDaoImpl();
    }
    public Account getAccount(String username, String password) {
        Account account = new Account();
        account.setUsername(username);
        account.setPassword(password);
        return accountDao.getAccountByUsernameAndPassword(account);
    }
    public boolean is_repeat(String username) {
        return this.accountDAO.is_repeat(username);
    }
}
