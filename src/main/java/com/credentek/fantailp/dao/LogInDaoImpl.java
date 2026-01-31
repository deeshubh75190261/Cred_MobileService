package com.credentek.fantailp.dao;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailp.entity.Ftp_User_Mst;
import com.credentek.fantailp.model.FtpUserMstModel;

@Repository
@Transactional
public class LogInDaoImpl implements LogInDao {

	protected Logger log = LogManager.getLogger(LogInDaoImpl.class);

	@PersistenceContext
	EntityManager entityManager;

	@Override
	public List<Ftp_User_Mst> getUserInfo(String userId) {
		log.info("Inside getUserInfo");
		Session session = null;
		Query query = null;
		List<Ftp_User_Mst> ftpUserMstLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_User_Mst WHERE user_id=:userId";
			query = session.createQuery(hql);

			query.setParameter("userId", userId);

			ftpUserMstLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getUserInfo", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getUserInfo", th);
		}

		return ftpUserMstLst;
	}

	@Override
	@Transactional
	public String validateUserLogged(String userId, String clearLastLogIn) {
		log.info("Inside validateUserLogged");
		Session session = null;
		Query query = null;
		Query query1 = null;
		String result = null;
		long count = 0;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT COUNT(*) FROM Ftp_User_Mst WHERE UPPER(user_id) =:userName AND last_login_date IS NOT NULL AND logOutDate IS NULL";
			query = session.createQuery(hql);

			query.setParameter("userName", userId.toUpperCase());

			count = (long) query.getSingleResult();

			if (count > 0 && "N".equals(clearLastLogIn)) {
				result = "User Already Logged";
			} else {
				String hql1 = "UPDATE Ftp_User_Mst SET logOutDate=:LogOutDate WHERE UPPER(user_id) =:userName";
				query1 = session.createQuery(hql1);

				query1.setParameter("userName", userId.toUpperCase());
				query1.setParameter("LogOutDate", new Date());

				query1.executeUpdate();
			}

		} catch (Exception e) {
			log.info("ERROR: Inside validateUserLogged", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside validateUserLogged", th);
		}

		return result;
	}

	@SuppressWarnings("rawtypes")
	@Override
	@Transactional
	public String appLogout(FtpUserMstModel user) {
		log.info("Inside application logout function");

		Session session = null;
		Query query = null;
		String resultStr = "Unable to logout";
		long count = 0;

		try {
			session = entityManager.unwrap(Session.class);

			query = session
					.createQuery("UPDATE Ftp_User_Mst SET logOutDate=:logOutDate WHERE UPPER(user_id)=:username");

			query.setParameter("logOutDate", new Date());
			query.setParameter("username", user.getUser_id().toUpperCase());

			count = (long) query.executeUpdate();

			if (count != 0) {
				resultStr = "success";
			}

		} catch (Exception e) {
			log.error("Exception -", e);
		}

		log.info("End of application logout function :" + resultStr);

		return resultStr;

	}

	@Override
	public Ftp_User_Mst fetchUserByuserIdAndEmail(String userId, String userEmail) {
		log.info("Inside application fetchUserByuserIdAndEmail function");
		Session session = null;
		Query query = null;
		Ftp_User_Mst exiUser = null;
		try {
			session = entityManager.unwrap(Session.class);
			query = session.createQuery("FROM Ftp_User_Mst WHERE user_id=:USER_ID AND email=:USER_EMAIL");
			query.setParameter("USER_ID", userId);
			query.setParameter("USER_EMAIL", userEmail);

			List<Ftp_User_Mst> userList = query.getResultList();
			if (!userList.isEmpty()) {
				exiUser = userList.get(0);
			}
		} catch (Exception e) {
			log.error("Exception -", e);
		}
		return exiUser;
	}

	@Override
	public void updateUserOTpDtls(Ftp_User_Mst exiUser) {
		log.info("Inside application updateUserOTpDtls function");
		Session session = null;
		Query query = null;
		try {
			session = entityManager.unwrap(Session.class);
			query = session
					.createQuery("UPDATE Ftp_User_Mst SET otp=:OTP, otpExpiration=:OTP_EXP WHERE user_id=:USER_ID");
			query.setParameter("OTP", exiUser.getOtp());
			query.setParameter("OTP_EXP", exiUser.getOtpExpiration());
			query.setParameter("USER_ID", exiUser.getUser_id());
			int count = query.executeUpdate();
			if (count > 0) {
				log.info(count + " Record Updated Successfully.");
			}
		} catch (Exception e) {
			log.error("Exception -", e);
		}

	}

	@Override
	public boolean updateExiUser(String userId, String user_pass) {
		log.info("Inside application updateExiUser function");
		Session session = null;
		Query query = null;
		if (userId != null) {
			try {
				session = entityManager.unwrap(Session.class);
				query = session.createQuery("UPDATE Ftp_User_Mst SET user_pass=:USER_PASS WHERE user_id=:USER_ID");
				query.setParameter("USER_PASS", user_pass);
				query.setParameter("USER_ID", userId);
				int count = query.executeUpdate();
				if (count > 0) {
					log.info(count + " Record Updated Successfully.");
					return true;
				}
			} catch (Exception e) {
				log.error("Exception -", e);
			}
		}
		return false;
	}

}
