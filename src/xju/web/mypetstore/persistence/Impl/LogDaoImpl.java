package xju.web.mypetstore.persistence.Impl;

import xju.web.mypetstore.persistence.DBUtil;
import xju.web.mypetstore.persistence.LogDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;

public class LogDaoImpl implements LogDao {
    private static final String INSERT = "insert into log ( time ,username, content) values(?,?,?)";

    @Override
    public void insertLog(String username, String Login) {

            try {
                // 获取当前时间（2025-11-04 14:35:40）
                LocalDateTime localDateTime = LocalDateTime.now(); // 获取当前时间（2025-11-04 14:35:40）
                java.sql.Timestamp sqlTimestamp = java.sql.Timestamp.valueOf(localDateTime); // 转换为带时分秒的类型
                Connection connection = DBUtil.getConnection();
                String lowerCase = INSERT.toLowerCase();
                PreparedStatement preparedStatement = connection.prepareStatement(lowerCase);
                preparedStatement.setTimestamp(1,sqlTimestamp);
                preparedStatement.setString(2, username);
                preparedStatement.setString(3, Login);
                preparedStatement.executeUpdate();
                DBUtil.closePreparedStatement(preparedStatement);
                DBUtil.closeConnection(connection);
            } catch (Exception var5) {
                var5.printStackTrace();
            }

        }


    }
