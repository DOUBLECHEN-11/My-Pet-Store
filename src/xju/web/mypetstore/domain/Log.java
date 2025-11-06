package xju.web.mypetstore.domain;

import java.util.Date;

public class Log {
    private static StringBuilder stringbuilder = new StringBuilder();
    private static String marsk = " [ERROR] ";

    public Log() {
    }

    public static synchronized String log(Object... s) {
        stringbuilder.delete(0, stringbuilder.length());
        stringbuilder.append(marsk);
        stringbuilder.append("  ");
        Object[] var1 = s;
        int var2 = s.length;

        for (int var3 = 0; var3 < var2; ++var3) {
            Object str = var1[var3];
            stringbuilder.append(str);
            stringbuilder.append(" ");
        }
        return stringbuilder.toString();

    }

    public static String logInfomation(Object... s) {
        marsk = " ";
        return log(s);
    }
}