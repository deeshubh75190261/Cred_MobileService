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

import com.credentek.fantailp.entity.Ftp_Cust_Service_Request;

@Repository
public class RequestDaoImpl implements RequestDao {

	protected Logger log = LogManager.getLogger(RequestDaoImpl.class);

	@PersistenceContext
	private EntityManager entityManager;

	@Override
	@Transactional
	public List<Object[]> fetchPendingSRList(String userId) {
		log.info("Inside RequestDaoImpl's fetchPendingSRList: UserID=" + userId);
		Session session = null;
		Query query = null;
		List<Object[]> pendingSRList = new ArrayList<Object[]>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT SERVICE_REQUEST_ID, SERVICE_REQUEST_TITLE, SERVICE_REQUEST_DESCRIPTION, MACHINE_NAME, USER_ID, REQUEST_DATE, SERVICE_REQUEST_STATUS,CLOSING_DATE,ASSIGNEE,REMARK FROM Ftp_Cust_Service_Request where USER_ID =:user_id AND SERVICE_REQUEST_STATUS <>'C' ORDER BY SERVICE_REQUEST_ID DESC";
			query = session.createQuery(hql);
			query.setParameter("user_id", userId);
			pendingSRList = query.getResultList();
		} catch (Exception ex) {
			log.info("Inside RequestDaoImpl's fetchPendingSRList: Error : " + ex.getMessage());
		}
		return pendingSRList;
	}

	@Override
	@Transactional
	public Integer saveFtpCustServiceRequestDtls(String agentName, String userId, String title, String description) {
		log.info("Inside RequestDaoImpl's saveFtpCustServiceRequestDtls: AgentName = " + agentName + ", UserID="
				+ userId + ", Title=" + title + ", Description=" + description);
		Session session = null;
		Ftp_Cust_Service_Request obj = new Ftp_Cust_Service_Request();
		Date l_reqdate = new Date();
		String l_srStatus = "I";
		String l_bankId = "1";
		Integer requestId = 0;
		try {
			session = entityManager.unwrap(Session.class);
			obj.setBANK_ID(l_bankId);
			obj.setMACHINE_NAME(agentName);
			obj.setREQUEST_DATE(l_reqdate);
			obj.setSERVICE_REQUEST_DESCRIPTION(description);
			obj.setSERVICE_REQUEST_STATUS(l_srStatus);
			obj.setSERVICE_REQUEST_TITLE(title);
			obj.setUSER_ID(userId);
			obj.setCLOSE_DATE(null);
			obj.setASSIGNEE(null);
			obj.setREMARK(null);
			session.save(obj);
			requestId = obj.getSERVICE_REQUEST_ID();
		} catch (Exception ex) {
			log.info("Inside RequestDaoImpl's saveFtpCustServiceRequestDtls: Error : " + ex.getMessage());
		}
		return requestId;
	}

}
