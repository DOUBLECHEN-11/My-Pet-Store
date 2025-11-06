package xju.web.mypetstore.persistence.Impl;

import xju.web.mypetstore.domain.Account;
import xju.web.mypetstore.domain.Cart;
import xju.web.mypetstore.domain.CartItem;
import xju.web.mypetstore.domain.Product;
import xju.web.mypetstore.persistence.DBUtil;
import xju.web.mypetstore.persistence.OrderDao;
import xju.web.mypetstore.persistence.ProductDao;
import xju.web.mypetstore.domain.Order;



import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class OrderDaoImpl implements OrderDao {

    private static final String INSERT_ORDER =  "INSERT INTO shoppingcart (username,itemid,quantity,listprice,totalcost,time) " +
            "VALUES (?,?,?,?,?,?)";

    private static final String SELECT_ORDER_BY_USERNAME = "SELECT * FROM shoppingcart WHERE username = ?";

    @Override
    public void insertOrder(String username,int quantity, CartItem cartItem) {
        BigDecimal totalPrice = cartItem.getItem().getListPrice().multiply(BigDecimal.valueOf(quantity));
            try{
                // 获取当前时间（2025-11-04 14:35:40）
                LocalDateTime localDateTime = LocalDateTime.now(); // 获取当前时间（2025-11-04 14:35:40）
                java.sql.Timestamp sqlTimestamp = java.sql.Timestamp.valueOf(localDateTime); // 转换为带时分秒的类型
                Connection connection = DBUtil.getConnection();
                String lowerCase = INSERT_ORDER.toLowerCase();
                PreparedStatement preparedStatement = connection.prepareStatement(lowerCase);
                preparedStatement.setString(1,username);
                preparedStatement.setString(2,cartItem.getItem().getItemId());
                preparedStatement.setInt(3,quantity);
                preparedStatement.setBigDecimal(4,cartItem.getItem().getListPrice());
                preparedStatement.setBigDecimal(5,totalPrice);
                preparedStatement.setTimestamp(6,sqlTimestamp);
                int rows = preparedStatement.executeUpdate(); // 先执行
                if (rows > 0) {
                    System.out.println("订单项插入成功");
                }
                DBUtil.closePreparedStatement(preparedStatement);
                DBUtil.closeConnection(connection);
            }catch (Exception e){
                e.printStackTrace();
            }
        }

    @Override
    public List getOrdersByUsername(String username) {
        List<Order> orders = new ArrayList();
        int id =0;
        try {
            Connection connection = DBUtil.getConnection();
            String lowerCase = SELECT_ORDER_BY_USERNAME.toLowerCase();
            PreparedStatement preparedStatement = connection.prepareStatement(lowerCase);
            preparedStatement.setString(1, username);
            ResultSet resultSet = preparedStatement.executeQuery();

            while(resultSet.next()) {
                id++;
                Order order = new Order();
                order.setOrderId(id);
                order.setUsername(username);
                order.setItemid(resultSet.getString("itemid"));
                order.setQuantity(resultSet.getString("quantity"));
                order.setListprice(resultSet.getBigDecimal("listprice"));
                order.setTotalcost(resultSet.getBigDecimal("totalcost"));
                order.setTime(resultSet.getDate("time"));
                orders.add(order);
            }

            DBUtil.closeResultSet(resultSet);
            DBUtil.closePreparedStatement(preparedStatement);
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }


}
