package magazine.model.dao;

import org.apache.ibatis.session.SqlSession;

import magazine.model.vo.Manager;

public class ManagerDao {
	public Manager login(SqlSession sqlSession, Manager manager) {
		
		return sqlSession.selectOne("magazineMapper.login",manager);
	}

}
