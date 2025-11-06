package xju.web.mypetstore.persistence.Impl;

import xju.web.mypetstore.domain.Language;
import xju.web.mypetstore.persistence.DBUtil;
import xju.web.mypetstore.persistence.LanguageDao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class LanguageDaoImpl implements LanguageDao {
    private static final String GET_LANGUAGE_LIST =
            "SELECT LANGUAGEID AS languageId, LANGUAGES AS languages FROM LANGUAGE";
    @Override
    public List<Language> getLanguageList() {
        List<Language> languageList = new ArrayList<>();
        try {
            Connection connection = DBUtil.getConnection();
            Statement statement = connection.createStatement();
            String lowerCase = GET_LANGUAGE_LIST.toLowerCase();
            ResultSet resultSet = statement.executeQuery(lowerCase);
            while(resultSet.next()){
                Language language = new Language();
                language.setLanguageId(resultSet.getString("languageId"));
                language.setLanguages(resultSet.getString("languages"));
                languageList.add(language);
            }
            DBUtil.closeResultSet(resultSet);
            DBUtil.closeStatement(statement);
            DBUtil.closeConnection(connection);
        }catch (Exception e) {
            e.printStackTrace();
        }
        return languageList;
    }
}
