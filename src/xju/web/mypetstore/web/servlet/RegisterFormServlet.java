package xju.web.mypetstore.web.servlet;

import xju.web.mypetstore.domain.Account;
import xju.web.mypetstore.domain.Category;
import xju.web.mypetstore.domain.Language;
import xju.web.mypetstore.persistence.AccountDao;
import xju.web.mypetstore.persistence.CategoryDao;
import xju.web.mypetstore.persistence.Impl.AccountDaoImpl;
import xju.web.mypetstore.persistence.Impl.CategoryDaoImpl;
import xju.web.mypetstore.persistence.Impl.LanguageDaoImpl;
import xju.web.mypetstore.persistence.LanguageDao;
import xju.web.mypetstore.service.AccountService;
import xju.web.mypetstore.service.LogService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class RegisterFormServlet extends HttpServlet {
    private static final String SIGN_ON_FORM = "/WEB-INF/jsp/account/signOn.jsp";
    private static final String REGISTER_FORM = "/WEB-INF/jsp/account/register.jsp";


    Boolean isSame = false;
    private String code;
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
        session.setAttribute("registerCode",code);
        CategoryDao categoryDao = new CategoryDaoImpl();
        List<Category> categories = categoryDao.getCategoryList();
        session.setAttribute("categories", categories); // 将类别列表存储在会话范围内
        LanguageDao languageDao = new LanguageDaoImpl();
        List<Language> languages = languageDao.getLanguageList();
        session.setAttribute("languages", languages);
        req.getRequestDispatcher(REGISTER_FORM).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            HttpSession session = req.getSession();
            String userid = req.getParameter("username");
            String password = req.getParameter("password");
            String repeatedPassword = req.getParameter("repeatedPassword");
            String registerRightCode = req.getParameter("registerRightCode");
            String registerCode = (String) session.getAttribute("registerCode");


            // 验证验证码
            if (Objects.equals(registerRightCode, registerCode)) {
                isSame = true;
            }else{
                req.setAttribute("msg", "验证码错误");
                req.getRequestDispatcher(REGISTER_FORM).forward(req, resp);
                return;
            }

            // 验证用户名
            AccountService accountService = new AccountService();


            if (accountService.is_repeat(userid)) {
                req.setAttribute("msg", "用户名已存在");
                req.getRequestDispatcher(REGISTER_FORM).forward(req, resp);
                return;
            }


            // 验证重复密码
            if (!Objects.equals(password, repeatedPassword)) {
                req.setAttribute("msg", "两次输入的密码不一致");
                req.getRequestDispatcher(REGISTER_FORM).forward(req, resp);
                return;
            }


            if (isSame) {
                String firstName = req.getParameter("account.firstName");
                String lastName = req.getParameter("account.lastName");
                String email = req.getParameter("account.email");
                String phone = req.getParameter("account.phone");
                String address1 = req.getParameter("account.address1");
                String address2 = req.getParameter("account.address2");
                String city = req.getParameter("account.city");
                String state = req.getParameter("account.state");
                String zip = req.getParameter("account.zip");
                String country = req.getParameter("account.country");
                String languagePreference = req.getParameter("account.languagePreference");
                String favouriteCategoryId = req.getParameter("account.favouriteCategoryId");
                boolean listOption = Objects.equals(req.getParameter("account.listOption"), "1");
                boolean bannerOption = Objects.equals(req.getParameter("account.bannerOption"), "1");
                Account account = new Account();
                account.init(userid, userid, password, email, firstName, lastName, "OK", address1, address2, city, state, zip, country, phone, favouriteCategoryId, languagePreference, listOption, bannerOption);
                AccountDao accountDao = new AccountDaoImpl();

                accountDao.insertAccount(account);
                accountDao.insertProfile(account);
                accountDao.insertSignon(account);


                String strBackUrl = "http://" + req.getServerName() + ":" + req.getServerPort() + req.getContextPath() + req.getServletPath() + "?" + (req.getQueryString());
                LogService logService = new LogService();
                String logInfo = logService.logInfo(new Object[]{" "}) + strBackUrl + "注册成功";
                logService.insertLogInfo(userid, logInfo);

                req.setAttribute("registerMsg", "注册成功！");
                req.getRequestDispatcher(SIGN_ON_FORM).forward(req, resp);
            } else {
                req.setAttribute("msg", "验证码错误");
                req.getRequestDispatcher(REGISTER_FORM).forward(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
