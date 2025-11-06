package xju.web.mypetstore.web.servlet;

import xju.web.mypetstore.domain.Account;
import xju.web.mypetstore.domain.Order;
import xju.web.mypetstore.persistence.Impl.OrderDaoImpl;
import xju.web.mypetstore.persistence.OrderDao;
import xju.web.mypetstore.service.LogService;


import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ViewOrderServlet extends HttpServlet {
    private static final String VIEWORDER = "/WEB-INF/jsp/order/viewOrder.jsp";
    private String username;
    private List<Order> orderList = new ArrayList();



    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Account account = (Account)session.getAttribute("loginAccount");
        this.username = account.getUsername();
        OrderDao orderDao = new OrderDaoImpl();
        this.orderList = orderDao.getOrdersByUsername(this.username);
        session.setAttribute("orderList", this.orderList);
        if (account != null) {
            String username = account.getUsername();
            String strBackUrl = "http://" + req.getServerName() + ":" + req.getServerPort()
                    + req.getContextPath() + req.getServletPath() + "?" + (req.getQueryString());
            LogService logService = new LogService();
            String logInfo = logService.logInfo(new Object[]{" "}) + strBackUrl + "查看了订单";
            logService.insertLogInfo(username, logInfo);
        }
        req.getRequestDispatcher(VIEWORDER).forward(req, resp);
    }
}