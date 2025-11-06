package xju.web.mypetstore.persistence.Impl;

import xju.web.mypetstore.domain.Account;
import xju.web.mypetstore.persistence.AccountDao;
import xju.web.mypetstore.persistence.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDaoImpl implements AccountDao {
    private static final String GET_ACCOUNT_BY_USERNAME = "select * from signon where username = ?";
    private static final String GET_ACCOUNT_BY_USERNAME_AND_PASSWORD = "SELECT " +
            "SIGNON.USERNAME," +
            "ACCOUNT.EMAIL,ACCOUNT.FIRSTNAME,ACCOUNT.LASTNAME,ACCOUNT.STATUS," +
            "ACCOUNT.ADDR1 AS address1,ACCOUNT.ADDR2 AS address2," +
            "ACCOUNT.CITY,ACCOUNT.STATE,ACCOUNT.ZIP,ACCOUNT.COUNTRY,ACCOUNT.PHONE," +
            "PROFILE.LANGPREF AS languagePreference,PROFILE.FAVCATEGORY AS favouriteCategoryId," +
            "PROFILE.MYLISTOPT AS listOption,PROFILE.BANNEROPT AS bannerOption," +
            "BANNERDATA.BANNERNAME " +
            "FROM ACCOUNT, PROFILE, SIGNON, BANNERDATA " +
            "WHERE ACCOUNT.USERID = ? AND SIGNON.PASSWORD = ? " +
            "AND SIGNON.USERNAME = ACCOUNT.USERID " +
            "AND PROFILE.USERID = ACCOUNT.USERID " +
            "AND PROFILE.FAVCATEGORY = BANNERDATA.FAVCATEGORY";

    private static final String INSERT_ACCOUNT =  "INSERT INTO account (userid,email,firstname,lastname,status,addr1,addr2,city,state,zip,country,phone) " +
            "VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
    private static final String INSERT_PROFILE = "INSERT INTO profile (userid,langpref,favcategory,mylistopt,banneropt) " +
            "VALUES (?,?,?,?,?)";
    private static final String INSERT_SIGNON = "INSERT INTO signon (username,password) " +
            "VALUES (?,?)";
    private static final String UPDATE_ACCOUNT = "UPDATE account SET email=?,firstname=?,lastname=?,addr1=?,addr2=?,city=?,state=?,zip=?,country=?,phone=? WHERE userid=?";
    private static final String UPDATE_PROFILE = "UPDATE profile SET langpref=?,favcategory=?,mylistopt=?,banneropt=? WHERE userid=?";
    private static final String UPDATE_SIGNON = "UPDATE signon SET password=? WHERE username=?";


    @Override
    public Account getAccountByUsername(String username) {
        return null;
    }

    @Override
    public Account getAccountByUsernameAndPassword(Account account) {
        Account account1 = null;
        try {
            Connection connection = DBUtil.getConnection();
            String lowerCase = GET_ACCOUNT_BY_USERNAME_AND_PASSWORD.toLowerCase();
            PreparedStatement preparedStatement = connection.prepareStatement(lowerCase);
            preparedStatement.setString(1, account.getUsername());
            preparedStatement.setString(2, account.getPassword());
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()) {
                account1 = this.resultSetToAccount(resultSet);

            }
            DBUtil.closeResultSet(resultSet);
            DBUtil.closeStatement(preparedStatement);
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return account1;
    }
    private Account resultSetToAccount(ResultSet resultSet) throws Exception{
        Account account = new Account();
        account.setUsername(resultSet.getString("username"));
//        account.setPassword(resultSet.getString("password"));
        account.setEmail(resultSet.getString("email"));
        account.setFirstName(resultSet.getString("firstName"));
        account.setLastName(resultSet.getString("lastName"));
        account.setStatus(resultSet.getString("status"));
        account.setAddress1(resultSet.getString("address1"));
        account.setAddress2(resultSet.getString("address2"));
        account.setCity(resultSet.getString("city"));
        account.setState(resultSet.getString("state"));
        account.setZip(resultSet.getString("zip"));
        account.setCountry(resultSet.getString("country"));
        account.setPhone(resultSet.getString("phone"));
        account.setFavouriteCategoryId(resultSet.getString("favouriteCategoryId"));
        account.setLanguagePreference(resultSet.getString("languagePreference"));
        account.setListOption(resultSet.getInt("listOption") == 1);
        account.setBannerOption(resultSet.getInt("bannerOption") == 1);
        account.setBannerName(resultSet.getString("bannerName"));
        return account;
    }


    @Override
    public void insertAccount(Account account) {
        try{
            Connection connection = DBUtil.getConnection();
            String lowerCase2 = INSERT_ACCOUNT.toLowerCase();
            PreparedStatement preparedStatement = connection.prepareStatement(lowerCase2);
            preparedStatement.setString(1,account.getUserid());
            preparedStatement.setString(2,account.getEmail());
            preparedStatement.setString(3,account.getFirstName());
            preparedStatement.setString(4,account.getLastName());
            preparedStatement.setString(5,account.getStatus());
            preparedStatement.setString(6,account.getAddress1());
            preparedStatement.setString(7,account.getAddress2());
            preparedStatement.setString(8,account.getCity());
            preparedStatement.setString(9,account.getState());
            preparedStatement.setString(10,account.getZip());
            preparedStatement.setString(11,account.getCountry());
            preparedStatement.setString(12,account.getPhone());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("account 插入成功");
            }
            DBUtil.closePreparedStatement(preparedStatement);
            DBUtil.closeConnection(connection);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void insertProfile(Account account) {
        try{
            Connection connection = DBUtil.getConnection();
            String lowerCase3 = INSERT_PROFILE.toLowerCase();
            PreparedStatement preparedStatement = connection.prepareStatement(lowerCase3);
            preparedStatement.setString(1,account.getUserid());
            preparedStatement.setString(2,account.getLanguagePreference());
            preparedStatement.setString(3,account.getFavouriteCategoryId());
            preparedStatement.setInt(4,account.isListOption()?1:0);
            preparedStatement.setInt(5,account.isBannerOption()?1:0);
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("profile 插入成功");
            }
            DBUtil.closePreparedStatement(preparedStatement);
            DBUtil.closeConnection(connection);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void insertSignon(Account account) {
        try{
            Connection connection = DBUtil.getConnection();
            String lowerCase4 = INSERT_SIGNON.toLowerCase();
            PreparedStatement preparedStatement = connection.prepareStatement(lowerCase4);
            preparedStatement.setString(1,account.getUsername());
            preparedStatement.setString(2,account.getPassword());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("signon 插入成功");
            }
            DBUtil.closePreparedStatement(preparedStatement);
            DBUtil.closeConnection(connection);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void updateAccount(Account account) {
        try{
            Connection connection = DBUtil.getConnection();
            String lowerCase5 = UPDATE_ACCOUNT.toLowerCase();
            PreparedStatement preparedStatement = connection.prepareStatement(lowerCase5);

            preparedStatement.setString(1,account.getEmail());
            preparedStatement.setString(2,account.getFirstName());
            preparedStatement.setString(3,account.getLastName());
            preparedStatement.setString(4,account.getAddress1());
            preparedStatement.setString(5,account.getAddress2());
            preparedStatement.setString(6,account.getCity());
            preparedStatement.setString(7,account.getState());
            preparedStatement.setString(8,account.getZip());
            preparedStatement.setString(9,account.getCountry());
            preparedStatement.setString(10,account.getPhone());
            preparedStatement.setString(11,account.getUserid());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("account 更新成功");
            }
            DBUtil.closePreparedStatement(preparedStatement);
            DBUtil.closeConnection(connection);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void updateProfile(Account account) {
        try{
            Connection connection = DBUtil.getConnection();
            String lowerCase6 = UPDATE_PROFILE.toLowerCase();
            PreparedStatement preparedStatement = connection.prepareStatement(lowerCase6);
            preparedStatement.setString(1,account.getLanguagePreference());
            preparedStatement.setString(2,account.getFavouriteCategoryId());
            preparedStatement.setInt(3,account.isListOption()?1:0);
            preparedStatement.setInt(4,account.isBannerOption()?1:0);
            preparedStatement.setString(5,account.getUserid());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("profile 更新成功");
            }
            DBUtil.closePreparedStatement(preparedStatement);
            DBUtil.closeConnection(connection);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void updateSignon(Account account) {
        try{
            Connection connection = DBUtil.getConnection();
            String lowerCase7 = UPDATE_SIGNON.toLowerCase();
            PreparedStatement preparedStatement = connection.prepareStatement(lowerCase7);
            preparedStatement.setString(1,account.getPassword());
            preparedStatement.setString(2,account.getUsername());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("signon 更新成功");
            }
            DBUtil.closePreparedStatement(preparedStatement);
            DBUtil.closeConnection(connection);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

        @Override
        public boolean is_repeat(String username) {
            boolean is_repeat = false;
            try {
                String lowerCase8 = GET_ACCOUNT_BY_USERNAME.toLowerCase();
                Connection connection = DBUtil.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(lowerCase8);
                preparedStatement.setString(1, username);
                ResultSet resultSet = preparedStatement.executeQuery();
                if(resultSet.next()) {
                    is_repeat = true;
                }
                DBUtil.closeResultSet(resultSet);
                DBUtil.closeStatement(preparedStatement);
                DBUtil.closeConnection(connection);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return is_repeat;
        }
//    public static void main(String[] args) {
//
//        AccountDao accountDao = new AccountDaoImpl();
//        Account account = new Account();
//        account.setUsername("j2ee");
//        account.setPassword("j2ee");
//
//        Account result = accountDao.getAccountByUsernameAndPassword(account);
//        System.out.println("success");
//
//    }
}
