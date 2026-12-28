package com.mapit.sup.util;

import jakarta.servlet.http.HttpServletRequest;

import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.constants.Constants;


public class LoggedInUserDetailsUtill {
    public static ProfileBean getLoggedInUserSession(HttpServletRequest request) {
        ProfileBean profileBean = (ProfileBean) request.getSession().getAttribute(Constants.LOGGED_IN_USER_DETAILS);
        return profileBean;
    }

    public static void setLoggedInUserSession(HttpServletRequest request, ProfileBean profileBean) {
        request.getSession().setAttribute(Constants.LOGGED_IN_USER_DETAILS, profileBean);
    }

    public static void removeLoggedInUserSession(HttpServletRequest request) {
        request.getSession().removeAttribute(Constants.LOGGED_IN_USER_DETAILS);
    }

}
