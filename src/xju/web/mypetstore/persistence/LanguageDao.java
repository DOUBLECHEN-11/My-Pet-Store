package xju.web.mypetstore.persistence;

import xju.web.mypetstore.domain.Language;

import java.util.List;

public interface LanguageDao {
    List<Language> getLanguageList();

}
