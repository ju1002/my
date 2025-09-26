package magazine.model.service;

import org.apache.ibatis.session.SqlSession;

import com.mg.java.common.Template;

import magazine.model.dao.ManagerDao;
import magazine.model.vo.Manager;

public class ManagerService {
	ManagerDao md = new ManagerDao();
	public Manager login(Manager manager) {
		
		SqlSession sqlSession = Template.getSqlSession();
		
		Manager loginManager = md.login(sqlSession,manager);
		
		sqlSession.close();
		
		return loginManager;
	}

}
