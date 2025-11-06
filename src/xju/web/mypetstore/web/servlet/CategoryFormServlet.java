package xju.web.mypetstore.web.servlet;

import xju.web.mypetstore.domain.Account;
import xju.web.mypetstore.domain.Category;
import xju.web.mypetstore.domain.Product;
import xju.web.mypetstore.service.CatalogService;
import xju.web.mypetstore.service.LogService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class CategoryFormServlet extends HttpServlet {

    private CatalogService catalogService;
    private static final String CATEGORY_FORM = "/WEB-INF/jsp/catalog/category.jsp";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
          String categoryId = req.getParameter("categoryId");
          catalogService = new CatalogService();
          Category category = catalogService.getCategory(categoryId);
          List<Product> productList=catalogService.getProductListByCategory(categoryId);
//          req.setAttribute("category", category);
//          req.setAttribute("productList", productList);
          HttpSession session = req.getSession();
          session.setAttribute("category", category);
          session.setAttribute("productList", productList);

        Account loginAccount = (Account) session.getAttribute("loginAccount");
        if (loginAccount != null) {
            String username = loginAccount.getUsername();
            String strBackUrl = "http://" + req.getServerName() + ":" + req.getServerPort()
                    + req.getContextPath() + req.getServletPath() + "?" + (req.getQueryString());
            LogService logService = new LogService();
            String logInfo = logService.logInfo(new Object[]{" "}) + strBackUrl + "查看了 Category ID:"+categoryId+"的商品";
            logService.insertLogInfo(username, logInfo);
        }
          req.getRequestDispatcher(CATEGORY_FORM).forward(req, resp);
    }
}
