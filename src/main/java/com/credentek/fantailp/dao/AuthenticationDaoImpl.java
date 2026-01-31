package com.credentek.fantailp.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailp.entity.Com_User_Role_Mst;
import com.credentek.fantailp.entity.Ftp_User_Mst;

@Repository
public class AuthenticationDaoImpl {

	protected Logger log = LogManager.getLogger(AuthenticationDaoImpl.class);

	@PersistenceContext
	private EntityManager entityManager;

	private static Session session;

	@Transactional
	public List<Ftp_User_Mst> getUserByUserName(String userName) {
		log.info("Inside AuthenticationDaoImpl's getUserByUserName: UserName=" + userName);
		Query query = null;
		List<Ftp_User_Mst> ftpUserMstList = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_User_Mst WHERE user_name =:user_name";
			query = session.createQuery(hql);

			query.setParameter("user_name", userName);

			ftpUserMstList = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside AuthenticationDaoImpl's getUserByUserName", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside AuthenticationDaoImpl's getUserByUserName", th);
		}
		return ftpUserMstList;
	}

	@Transactional
	public String getUserRoleDescription(String roleId) {
		log.info("Inside AuthenticationDaoImpl's getUserRoleDescription: RoleID=" + roleId);
		Query query = null;
		List<Com_User_Role_Mst> roleDescriptionList = new ArrayList<>();
		String userRoleDescription = "";
		try {
			query = session.createQuery("FROM Com_User_Role_Mst WHERE roleID =:ROLE_ID");
			if (roleId.equals(null)) {
				roleId = "0";
			}
			int userRoleID = Integer.parseInt(roleId);
			query.setParameter("ROLE_ID", userRoleID);
			roleDescriptionList = query.getResultList();

			for (Com_User_Role_Mst userRole : roleDescriptionList) {
				userRoleDescription = userRole.getRoleDescription();
			}
		} catch (Exception ex) {
			log.info("ERROR: AuthenticationDaoImpl's getUserRoleDescription: ", ex);
		}
		return userRoleDescription;
	}
}
