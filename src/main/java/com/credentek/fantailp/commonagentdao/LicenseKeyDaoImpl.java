package com.credentek.fantailp.commonagentdao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailp.common.Utils;
import com.credentek.fantailp.commonagentcontroller.LicenseKeyController;
import com.credentek.fantailp.entity.Ftp_Agent_Mst;

@Repository
@Transactional
public class LicenseKeyDaoImpl implements LicenseKeyDao{

	protected Logger log = LogManager.getLogger(LicenseKeyDaoImpl.class);
	
	@PersistenceContext
	EntityManager entiryManager;
	
	@Override
	public List<Ftp_Agent_Mst> fetchFtpAgentMst(String machineName) {
		log.info("Inside fetchFtpAgentMst. machineName :-"+machineName);
		
		Session session = null;
		Query query = null;
		
		List<Ftp_Agent_Mst> responseList= new ArrayList<>();
		
		try {
			session = entiryManager.unwrap(Session.class);
			String hql ="FROM Ftp_Agent_Mst WHERE MACHINE_NAME=:machineName";
			query = session.createQuery(hql);
			
			query.setParameter("machineName", machineName);
			
			responseList = query.getResultList();
			
		}catch (Exception e) {
			log.info("Error fetchFtpAgentMst. machineName :-"+machineName ,e);
		}catch (Throwable e) {
			log.info("Error fetchFtpAgentMst. machineName :-"+machineName,e);
		}
		
		return responseList;
	}

	@Override
	public int getKeyUpgrdCount(String encryptionKey) {
		log.info("Inside getKeyUpgrdCount.");		
		Session session = null;
		Query query = null;
		
		List<Object[]> list= new ArrayList<>();
		int count=0;
		try {
			
			session = entiryManager.unwrap(Session.class);
			
			String hql = "SELECT count(*) FROM Ftp_Agent_Mst WHERE ENCRYPTION_KEY=:encryptKey";
			
			query = session.createQuery(hql);
			
			query.setParameter("encryptKey", encryptionKey);
			
			list = query.getResultList();
			
			if(list.size()>0) {
				count = (int) Utils.safeLong(list.get(0));
			}
			
		}catch (Exception e) {
			log.info("Error getKeyUpgrdCount.",e);
		}catch (Throwable e) {
			log.info("Error getKeyUpgrdCount.",e);
		}
		
		return count;
	}

	@Override
	public String upgrdAgentKey(String encryptionKey, String machineName) {
		log.info("Inside fetchFtpAgentMst. machineName :-"+machineName);	
		Session session = null;
		Query query = null;
		String response="";
		try {
			session = entiryManager.unwrap(Session.class);
			String hql ="UPDATE Ftp_Agent_Mst SET ENCRYPTION_KEY=:encryptKey , ACTIVATION_CODE=:activationCode , LAST_KEY_RENEW_DATE=:lastKeyRenewDate"
					+ " WHERE MACHINE_NAME=:machineName";
			query = session.createQuery(hql);
			
			query.setParameter("machineName", machineName);
			query.setParameter("encryptKey", encryptionKey);
			query.setParameter("activationCode", "");
			query.setParameter("lastKeyRenewDate", new Date());
			
			query.executeUpdate();
			response="SUCCESS";
			
		}catch (Exception e) {
			log.info("Error fetchFtpAgentMst. machineName :-"+machineName ,e);
			response="ERROR";
		}catch (Throwable e) {
			log.info("Error fetchFtpAgentMst. machineName :-"+machineName,e);
			response="ERROR";
		}
		
		return response;
	}

	@Override
	public String updateAgentKey(String agentKey, Date l_newDate, String machineName) {
		log.info("Inside updateAgentKey. machineName :-"+machineName);	
		Session session = null;
		Query query = null;
		String response="";
		try {
			session = entiryManager.unwrap(Session.class);
			String hql ="UPDATE Ftp_Agent_Mst SET ENCRYPTION_KEY=:encryptKey , KEY_EXPIRY_DATE=:keyExpDate , LAST_KEY_RENEW_DATE=:lastKeyRenewDate"
					+ " WHERE MACHINE_NAME=:machineName";
			query = session.createQuery(hql);
			
			query.setParameter("machineName", machineName);
			query.setParameter("encryptKey", agentKey);
			query.setParameter("keyExpDate", l_newDate);
			query.setParameter("lastKeyRenewDate", new Date());
			
			query.executeUpdate();
			response="SUCCESS";
			
		}catch (Exception e) {
			log.info("Error updateAgentKey. machineName :-"+machineName ,e);
			response="ERROR";
		}catch (Throwable e) {
			log.info("Error updateAgentKey. machineName :-"+machineName,e);
			response="ERROR";
		}
		
		return response;
	}

}