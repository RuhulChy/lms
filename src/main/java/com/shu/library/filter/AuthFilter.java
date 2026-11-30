package com.shu.library.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter("/*")
public class AuthFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;
		
		String path = req.getServletPath();

		if (path.equals("/login") || path.equals("/logout")
		        || path.startsWith("/css/")
		        || path.startsWith("/js/")
		        || path.startsWith("/images/")) {

		    chain.doFilter(req, resp);
		    return;
		}


		if (req.getServletPath().equals("/login") || req.getServletPath().equals("/logout")) {

			chain.doFilter(req, resp);
			return;
		}

		HttpSession session = req.getSession(false);
		boolean isLoggedIn = session != null && session.getAttribute("user") != null;

		if (isLoggedIn) {
			chain.doFilter(req, resp);
			return;
		}

		resp.sendRedirect(req.getContextPath() + "/login");

	}
}
