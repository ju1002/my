package com.mg.java.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import magazine.model.service.ManagerService;
import magazine.model.vo.Manager;

@WebServlet("/login")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public LoginController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		/*해야할일 
		 * 1. get/post방식인지 정함
		 * 2. 요청 시 전달값이 있나 확인하고 값을 뽑는다.
		 * 3. 요청처리 해주는 서비스로 넘어감
		 * 4. 응답화면ㅇ르 지정해줌
		 */
		//post로 할꺼임 인코딩 해야함
		request.setCharacterEncoding("UTF-8");
		String managerId=request.getParameter("managerId"); //client가 아이디를 전달함  그걸 계속 사용하기 위해 변수에 담아놓음
		String managerPwd=request.getParameter("managerPwd"); // client가 비번을 전달함 그걸 계속 사용하기 위해 변수에 담아 놓음
		
		//System.out.println(managerId);
		//System.out.println(managerPwd);
		Manager manager= new Manager();
		manager.setManagerId(managerId);
		manager.setManagerPwd(managerPwd); //여기까지 2번 한거
		System.out.println(manager);
		Manager loginManager=new ManagerService().login(manager);
		System.out.println(loginManager);
		//System.out.println(loginManager);
		if(loginManager!=null) {
			HttpSession session = request.getSession();
			
			session.setAttribute("managerInfo", loginManager);
			
			request.getRequestDispatcher("/index.jsp").forward(request,response);
		}
		
	}
	
	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
