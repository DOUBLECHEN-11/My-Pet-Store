package xju.web.mypetstore.service;

import xju.web.mypetstore.domain.Log;
import xju.web.mypetstore.persistence.Impl.LogDaoImpl;
import xju.web.mypetstore.persistence.LogDao;

public class LogService {
    Log log = new Log();
    private LogDao logDao = new LogDaoImpl();



    public String logInfo(Object... s) {
        Log var10000 = this.log;
        return Log.logInfomation(s);
    }

    public void insertLogInfo(String username, String logInfo) {
        this.logDao.insertLog(username, logInfo);
    }
}
