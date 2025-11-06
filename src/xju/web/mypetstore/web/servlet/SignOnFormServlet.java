package xju.web.mypetstore.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Random;

public class SignOnFormServlet extends HttpServlet {

    private String code="";

    private static final String SIGN_ON_FORM = "/WEB-INF/jsp/account/signOn.jsp";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.code="";
        Random r = new Random();
        for(int i = 1;i<=4;i++){
            int type = r.nextInt(3);
            switch(type){
                case 0:
                    code+=(char)('a'+r.nextInt(26));
                    break;
                case 1:
                    code+=(char)('A'+r.nextInt(26));
                    break;
                case 2:
                    code+=r.nextInt(10);
                    break;
            }

        }
        HttpSession session = req.getSession();
        session.setAttribute("code",code);
        req.getRequestDispatcher(SIGN_ON_FORM).forward(req, resp);
    }
}
