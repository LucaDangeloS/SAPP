package es.storeapp.web.interceptors;

import es.storeapp.business.entities.User;
import es.storeapp.business.services.UserService;
import es.storeapp.common.Constants;
import es.storeapp.web.cookies.UserInfo;
import java.beans.XMLDecoder;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Base64;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

public class AutoLoginInterceptor implements HandlerInterceptor {

    private final UserService userService;

    public AutoLoginInterceptor(UserService userService) {
        this.userService = userService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        HttpSession session = request.getSession(true);
        if (session.getAttribute(Constants.USER_SESSION) != null || request.getCookies() == null) {
            return true;
        }
        for (Cookie c : request.getCookies()) {
            if (Constants.PERSISTENT_USER_COOKIE.equals(c.getName())) {
                String cookieValue = c.getValue();
                if (cookieValue == null) {
                    continue;
                }
                Base64.Decoder decoder = Base64.getDecoder();
                JAXBContext jaxbContext = JAXBContext.newInstance(UserInfo.class);
                Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
                UserInfo userInfo = null;
                try (InputStream inputStream = new ByteArrayInputStream(decoder.decode(cookieValue))) {
                    userInfo = (UserInfo) jaxbUnmarshaller.unmarshal(inputStream);
                } catch (IllegalArgumentException e) {
                    continue;
                }
                User user = userService.findByEmail(userInfo.getEmail());
                if (user != null && user.getPassword().equals(userInfo.getPassword())) {
                    session.setAttribute(Constants.USER_SESSION, user);
                }
            }
        }
        return true;
    }
}
