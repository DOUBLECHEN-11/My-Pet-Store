package xju.web.mypetstore.web.servlet;

import xju.web.mypetstore.domain.Account;
import xju.web.mypetstore.domain.Cart;
import xju.web.mypetstore.domain.Product;
import xju.web.mypetstore.persistence.CartDao;
import xju.web.mypetstore.persistence.Impl.CartDaoImpl;
import xju.web.mypetstore.service.AccountService;
import xju.web.mypetstore.service.CatalogService;
import xju.web.mypetstore.service.LogService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class SignOnServlet extends HttpServlet {

    private static final String SIGN_ON_FORM = "/WEB-INF/jsp/account/signOn.jsp";

    private String username;
    private String password;
    private String loginMsg;
    private String code;
    private String rightCode;


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
                HttpSession session = req.getSession();
                this.rightCode=session.getAttribute("code").toString();
                this.code=req.getParameter("loginCode");
                this.username=req.getParameter("username");
                this.password=req.getParameter("password");

            //校验输入准确性
        if(!validate()){

            req.setAttribute("loginMsg",this.loginMsg);
            req.getRequestDispatcher(SIGN_ON_FORM).forward(req, resp);
        }else{
            if(!this.rightCode.equalsIgnoreCase(this.code)){
                this.loginMsg="验证码错误";
                req.setAttribute("loginMsg",this.loginMsg);
                req.getRequestDispatcher(SIGN_ON_FORM).forward(req, resp);
            }
            AccountService accountService=new AccountService();
            Account loginAccount = accountService.getAccount(this.username,this.password);
            if(loginAccount==null){
                this.loginMsg="用户名与密码不匹配!";
                req.setAttribute("loginMsg",this.loginMsg);
                req.getRequestDispatcher(SIGN_ON_FORM).forward(req, resp);
            }else{
                session.setAttribute("loginAccount",loginAccount);
                if (loginAccount != null) {
                    String username = loginAccount.getUsername();
                    String strBackUrl = "http://" + req.getServerName() + ":" + req.getServerPort()
                            + req.getContextPath() + req.getServletPath() + "?" + (req.getQueryString());
                    LogService logService = new LogService();
                    String logInfo = logService.logInfo(new Object[]{" "}) + strBackUrl + "登陆了";
                    logService.insertLogInfo(username, logInfo);
                }
                    Cart cart = new Cart();
                    CartDao cartDao = new CartDaoImpl();
                    cartDao.getCart(loginAccount,cart.getCartItemList());//实时查看数据
                    session.setAttribute("cart",cart);
                    if(loginAccount.isListOption()){
                        CatalogService catalogService=new CatalogService();
                        List<Product> mylist = catalogService.getProductListByCategory(loginAccount.getFavouriteCategoryId());
                        session.setAttribute("myList",mylist);
                    }

                    resp.sendRedirect("mainForm");
            }
        }
}

    private boolean validate(){
        if(this.username==null || this.username.isEmpty()){
            this.loginMsg="用户名不能为空";
            return false;
        }
        if(this.password==null || this.password.isEmpty()){
            this.loginMsg="密码不能为空";
            return false;
        }
        if(this.code==null || this.code.isEmpty()){
            this.loginMsg="验证码不能为空";
            return false;
        }

        return true;
    }
}
