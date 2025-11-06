package xju.web.mypetstore.persistence;

import xju.web.mypetstore.domain.Cart;
import xju.web.mypetstore.domain.Order;
import xju.web.mypetstore.domain.CartItem;

import java.util.List;

public interface OrderDao {
    void insertOrder(String username,int quantity, CartItem cart);
    List<Order> getOrdersByUsername(String name);
}
