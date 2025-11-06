package xju.web.mypetstore.web.servlet;

import xju.web.mypetstore.domain.Account;
import xju.web.mypetstore.domain.Cart;
import xju.web.mypetstore.domain.CartItem;
import xju.web.mypetstore.domain.Product;
import xju.web.mypetstore.persistence.*;
import xju.web.mypetstore.persistence.Impl.AccountDaoImpl;
import xju.web.mypetstore.persistence.Impl.CartDaoImpl;
import xju.web.mypetstore.persistence.Impl.OrderDaoImpl;
import xju.web.mypetstore.persistence.Impl.ProductDaoImpl;
import xju.web.mypetstore.service.LogService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Iterator;
import java.util.List;

public class SubmitOrderServlet extends HttpServlet {

    private static final String MAIN_FORM = "/WEB-INF/jsp/catalog/main.jsp";
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        //这个是说明需要通过post访问mainForm
//        resp.sendRedirect("mainForm");
//    }


//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        HttpSession session = req.getSession();
//
//        Account loginAccount = (Account) session.getAttribute("loginAccount");
//        String username = loginAccount.getUsername();
//        Cart cart = (Cart) session.getAttribute("cart");
//        OrderDao orderDao = new OrderDaoImpl();
//        Iterator<CartItem> cartItems = cart.getAllCartItems();
//        while (cartItems.hasNext()) {
//            CartItem cartItem = (CartItem) cartItems.next();
//            String itemId = cartItem.getItem().getItemId();
//            String quantityStr = req.getParameter(itemId);
//                int quantity = Integer.parseInt(quantityStr);
//                orderDao.insertOrder(username, quantity, cartItem);
//        }
//        req.getRequestDispatcher(MAIN_FORM).forward(req, resp);
//    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();

        Account loginAccount = (Account) session.getAttribute("loginAccount");
        String username = loginAccount.getUsername();
        Cart cart = (Cart) session.getAttribute("cart");
        OrderDao orderDao = new OrderDaoImpl();
        Iterator<CartItem> cartItems = cart.getAllCartItems();

        while (cartItems.hasNext()) {
            CartItem cartItem = (CartItem) cartItems.next();
            String itemId = cartItem.getItem().getItemId();
            int quantity = cartItem.getQuantity();
            orderDao.insertOrder(username, quantity, cartItem);
        }
        CartDao cartDao = new CartDaoImpl();
        cartDao.deleteAll(loginAccount);


        if (loginAccount != null) {
            String strBackUrl = "http://" + req.getServerName() + ":" + req.getServerPort()
                    + req.getContextPath() + req.getServletPath() + "?" + (req.getQueryString());
            LogService logService = new LogService();
            String logInfo = logService.logInfo(new Object[]{" "}) + strBackUrl + "提交了订单";
            logService.insertLogInfo(username, logInfo);
        }
        req.getRequestDispatcher(MAIN_FORM).forward(req, resp);
    }
}