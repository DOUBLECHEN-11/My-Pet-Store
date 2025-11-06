package xju.web.mypetstore.persistence.Impl;

import xju.web.mypetstore.domain.Account;
import xju.web.mypetstore.domain.CartItem;
import xju.web.mypetstore.domain.Item;
import xju.web.mypetstore.persistence.CartDao;
import xju.web.mypetstore.persistence.DBUtil;
import xju.web.mypetstore.service.CatalogService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.List;

public class CartDaoImpl implements CartDao {
    private static String DELETE_ALL = "DELETE FROM cart WHERE USERNAME = ?";
    private static final String INSERT_CART = "INSERT INTO cart (itemid,username,quantity,time) " +
                    "VALUES (?,?,?,?)";
    private static final String UPDATE_CART = "DELETE FROM cart WHERE USERNAME = ? AND ITEMID = ?";
    private static final String GET_CART = "SELECT * FROM cart WHERE USERNAME = ?";

    @Override
    public void getCart(Account loginAccount, List<CartItem> itemList) {
        try {
            Connection connection = DBUtil.getConnection();
            String lowerCase = GET_CART.toLowerCase();
            PreparedStatement preparedStatement = connection.prepareStatement(lowerCase);
            preparedStatement.setString(1, loginAccount.getUsername());
            ResultSet resultSet = preparedStatement.executeQuery();
            itemList.clear();
            CatalogService catalogService=new CatalogService();
            while (resultSet.next()) {
                Item item=new Item();
                CartItem cartItem = new CartItem();
                item = catalogService.getItem(resultSet.getString("itemid"));
                cartItem.setInStock(true);
                cartItem.setItem(item);
                cartItem.setQuantity(resultSet.getInt("quantity"));
                itemList.add(cartItem);
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int deleteAll(Account loginAccount) {
        int row = 0;
        try {

            Connection connection = DBUtil.getConnection();
            String lowerCase1 = DELETE_ALL.toLowerCase();
            PreparedStatement preparedStatement = connection.prepareStatement(lowerCase1);
            preparedStatement.setString(1, loginAccount.getUsername());
            row = preparedStatement.executeUpdate();
            if(row > 0) {
                System.out.println("删除成功");
            }
            DBUtil.closeConnection(connection);
            DBUtil.closePreparedStatement(preparedStatement);
        }catch (Exception e) {
            e.printStackTrace();
        }
        return row;
    }

    @Override
    public void insertCart(List<CartItem> itemList, Account loginAccount) {
        try {
            Connection connection = DBUtil.getConnection();
            for(int i = 0;i<itemList.size();i++) {
                // 获取当前时间（2025-11-04 14:35:40）
                LocalDateTime localDateTime = LocalDateTime.now(); // 获取当前时间（2025-11-04 14:35:40）
                java.sql.Timestamp sqlTimestamp = java.sql.Timestamp.valueOf(localDateTime); // 转换为带时分秒的类型
                String lowerCase2 = INSERT_CART.toLowerCase();
                PreparedStatement preparedStatement = connection.prepareStatement(lowerCase2);
                preparedStatement.setString(1, itemList.get(i).getItem().getItemId());
                preparedStatement.setString(2, loginAccount.getUsername());
                preparedStatement.setInt(3, itemList.get(i).getQuantity());
                preparedStatement.setTimestamp(4,sqlTimestamp);
                preparedStatement.executeUpdate();
                DBUtil.closePreparedStatement(preparedStatement);
            }
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
           e.printStackTrace();
        }
    }
//先删然后再全部插上
    @Override
    public void updateCart(Account loginAccount, CartItem cartItem) {
        try {
            Connection connection = DBUtil.getConnection();
            String lowerCase3 = UPDATE_CART.toLowerCase();
            PreparedStatement preparedStatement = connection.prepareStatement(lowerCase3);
            preparedStatement.setString(1, loginAccount.getUsername());
            preparedStatement.setString(2, cartItem.getItem().getItemId());
            int row = preparedStatement.executeUpdate();
            if(row > 0) {
                System.out.println("删除成功");
            }
            if(cartItem.getQuantity()!=0){
                String lowerCase4 = INSERT_CART.toLowerCase();
                preparedStatement = connection.prepareStatement(lowerCase4);
                preparedStatement.setString(1,cartItem.getItem().getItemId());
                preparedStatement.setString(2,loginAccount.getUsername());
                preparedStatement.setInt(3,cartItem.getQuantity());
                int rowsAffected = preparedStatement.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("cart 插入成功");
                }
            }

        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}
