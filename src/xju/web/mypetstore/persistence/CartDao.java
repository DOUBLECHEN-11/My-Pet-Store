package xju.web.mypetstore.persistence;

import xju.web.mypetstore.domain.Account;
import xju.web.mypetstore.domain.CartItem;

import java.util.List;

public interface CartDao {
    void getCart(Account loginAccount, List<CartItem> itemList);

    int deleteAll(Account loginAccount);


    void insertCart(List<CartItem> itemList, Account loginAccount);

    public void updateCart(Account loginAccount,CartItem cartItem);
}
