package com.credentek.fantailp.dao;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailp.common.Utils;
import com.credentek.fantailp.entity.Ftp_Dashboard_Details;
import com.credentek.fantailp.entity.Ftp_Pending_File_Dtl;
import com.credentek.fantailp.entity.Ftp_Service_Request;

@Repository
@Transactional
@SuppressWarnings({ "null", "unchecked" })
public class FileDaoImpl implements FileDao {

	protected Logger log = LogManager.getLogger(FileDaoImpl.class);

	@PersistenceContext
	EntityManager entityManager;

	@Override
	public List getTodayFileCount(String sourceDestinationName, String requestedDate) {
		log.info("Inside getTodayFileCount");
		Session session = null;
		Query query = null;
		List resultLst = null;
		Date l_currDate = new Date();
		Date l_currDate1 = new Date();
		SimpleDateFormat l_outputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try {

			Calendar cal = Calendar.getInstance();
			DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
			String l_currentDate1 = df.format(cal.getTime());
			l_currDate1 = l_outputFormat.parse(l_currentDate1);
			String l_currentdate = df1.format(cal.getTime()) + " 00:00:00";
			l_currDate = l_outputFormat.parse(l_currentdate);

			session = entityManager.unwrap(Session.class);
			String hql = "SELECT COUNT(*) FROM Ftp_Service_Request WHERE SOURCE_MACHINE_NAME=:agentName AND REQUEST_EXECUTION_TIME BETWEEN:requestExecutionDate AND :l_currentDate";
			query = session.createQuery(hql);

			query.setParameter("agentName", sourceDestinationName);
			query.setParameter("requestExecutionDate", l_currDate);
			query.setParameter("l_currentDate", l_currDate1);

			resultLst = query.getResultList();

			log.info("Today File Count :" + resultLst.toString());
		} catch (Exception e) {
			log.info("ERROR: Inside getTodayFileCount", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getTodayFileCount", th);
		}

		return resultLst;
	}

	@Override
	public List getYesterdayFileCount(String sourceDestinationName, String requestedDate) {
		log.info("Inside getYesterdayFileCount");
		Session session = null;
		Query query = null;
		List resultLst = null;
		Date l_yesterday = new Date();
		Date l_yesterday1 = new Date();
		SimpleDateFormat l_outputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try {

			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.DATE, -1);
			DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
			String l_yesterdayDate = df1.format(cal.getTime()) + " 00:00:00";
			l_yesterday = l_outputFormat.parse(l_yesterdayDate);
			String l_yesterdayDate1 = df1.format(cal.getTime()) + " 23:59:59";
			l_yesterday1 = l_outputFormat.parse(l_yesterdayDate1);

			session = entityManager.unwrap(Session.class);
			String hql = "SELECT COUNT(*) FROM Ftp_Service_Request WHERE SOURCE_MACHINE_NAME=:agentName AND REQUEST_EXECUTION_TIME BETWEEN:requestExecutionDate AND :l_currentDate";
			query = session.createQuery(hql);

			query.setParameter("agentName", sourceDestinationName);
			query.setParameter("requestExecutionDate", l_yesterday);
			query.setParameter("l_currentDate", l_yesterday1);

			resultLst = query.getResultList();

			log.info("Yesterday File Count :" + resultLst.toString());
		} catch (Exception e) {
			log.info("ERROR: Inside getYesterdayFileCount", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getYesterdayFileCount", th);
		}

		return resultLst;
	}

	@Override
	public List<Ftp_Service_Request> fetchFtpServiceRequestByDestMachine(String destinationMachine,
			Date l_formatedstartDate, Date l_formatedendDate) {
		log.info("Inside fetchFtpServiceRequestByDestMachine");
		Session session = null;
		Query query = null;
		List<Ftp_Service_Request> serviceReqLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Service_Request WHERE DEST_MACHINE_NAME=:machineName and REQUEST_EXECUTION_TIME BETWEEN:requestExectaionTime AND :endTime";
			query = session.createQuery(hql);

			query.setParameter("machineName", destinationMachine);
			query.setParameter("requestExectaionTime", l_formatedstartDate);
			query.setParameter("endTime", l_formatedendDate);

			serviceReqLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside fetchFtpServiceRequestByDestMachine", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside fetchFtpServiceRequestByDestMachine", th);
		}

		return serviceReqLst;
	}

	@Override
	public List<Ftp_Service_Request> fetchFtpServiceRequest(String sourceMachine, Date startDate, Date endDate) {
		log.info("Inside fetchAgentHeartBeat");
		Session session = null;
		Query query = null;
		List<Ftp_Service_Request> serviceReqLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Service_Request WHERE SOURCE_MACHINE_NAME=:machineName and REQUEST_EXECUTION_TIME BETWEEN:requestExectaionTime AND :endTime";
			query = session.createQuery(hql);

			query.setParameter("machineName", sourceMachine);
			query.setParameter("requestExectaionTime", startDate);
			query.setParameter("endTime", endDate);

			serviceReqLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside fetchAgentHeartBeat", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside fetchAgentHeartBeat", th);
		}

		return serviceReqLst;
	}

	@Override
	public List<Ftp_Service_Request> getFileNameByRequestNo(String requestNo) {
		log.info("Inside getFileNameByRequestNo");
		Session session = null;
		Query query = null;
		List<Ftp_Service_Request> ftpUserMstLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Service_Request WHERE REQUEST_NO=:requestNo";
			query = session.createQuery(hql);
			query.setParameter("requestNo", Utils.safeLong(requestNo));

			ftpUserMstLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getFileNameByRequestNo", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getFileNameByRequestNo", th);
		}

		return ftpUserMstLst;
	}

	@Override
	public List<Ftp_Service_Request> getServiceDetailsByReqNo(String requestNo) {
		log.info("Inside getServiceDetailsByReqNo");
		Session session = null;
		Query query = null;
		List<Ftp_Service_Request> serviceReqLst = new ArrayList<>();
		;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Service_Request WHERE REQUEST_NO=:requestNo";
			query = session.createQuery(hql);

			query.setParameter("requestNo", Utils.safeLong(requestNo));

			serviceReqLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getServiceDetailsByReqNo", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getServiceDetailsByReqNo", th);
		}

		return serviceReqLst;
	}

	@Override
	public List<Map<String, String>> getPendingFileCount(String agentName) {
		log.info("Inside getPendingFileCount " + agentName);
		List<Map<String, String>> responseLst = new ArrayList<>();
		Session session = null;
		Query query = null;
		try {
			session = entityManager.unwrap(Session.class);

			String hql = "SELECT DISTINCT directoryPath FROM Ftp_Pending_File_Dtl WHERE agentName=:agentName AND authStatus='P'"; /**/

			query = session.createQuery(hql);
			query.setParameter("agentName", agentName);

			List<String> distPathList = query.getResultList();

			for (String path : distPathList) {
				String hql1 = "SELECT COUNT(*) FROM Ftp_Pending_File_Dtl WHERE agentName=:agentName AND authStatus='P'"; /**/
				if (path == null || "".equals(path)) {
					hql1 += "AND directoryPath IS NULL";
				} else {
					hql1 += "AND directoryPath=:path";
				}

				query = session.createQuery(hql1);
				query.setParameter("agentName", agentName);

				if (path != null && !"".equals(path)) {
					query.setParameter("path", path);
				}
				List<Long> countLst = query.getResultList();

				Map<String, String> responseMap = new HashMap<>();
				responseMap.put("directoryPath", path);
				responseMap.put("fileCount", Utils.safeString(countLst.get(0)));

				responseLst.add(responseMap);
			}

		} catch (Exception e) {
			log.info("ERROR: Inside getPendingFileCount", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getPendingFileCount", th);
		}

		return responseLst;
	}

/*	@Override
	public List<Ftp_Pending_File_Dtl> fetchFtpPendingFileDtl(String agentName, String dirtPath,Pageable pageable) {
		log.info("Inside fetchFtpPendingFileDtl " + agentName);
		Session session = null;
		Query query = null;
		List<Ftp_Pending_File_Dtl> countLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql1 = "FROM Ftp_Pending_File_Dtl WHERE agentName=:agentName AND authStatus = 'P'"; 

			if (dirtPath == null || "".equals(dirtPath)) {
				hql1 += "AND directoryPath IS NULL";
			} else {
				hql1 += "AND directoryPath=:path";
			}

			query = session.createQuery(hql1);
			query.setParameter("agentName", agentName);

			if (dirtPath != null && !"".equals(dirtPath)) {
				query.setParameter("path", dirtPath);
			}
			countLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getPendingFileCount", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getPendingFileCount", th);
		}
		return countLst;
	}*/

	@Override
	public Page<Ftp_Pending_File_Dtl> fetchFtpPendingFileDtl(String agentName, String dirtPath, Pageable pageable) {
	    log.info("Inside fetchFtpPendingFileDtl " + agentName);
	    try {
	        String hql = "FROM Ftp_Pending_File_Dtl WHERE agentName = :agentName AND authStatus = 'P'";

	        if (dirtPath == null || "".equals(dirtPath)) {
	            hql += " AND directoryPath IS NULL";
	        } else {
	            hql += " AND directoryPath = :path";
	        }

	        Query query = entityManager.createQuery(hql)
	                .setParameter("agentName", agentName);

	        if (dirtPath != null && !"".equals(dirtPath)) {
	            query.setParameter("path", dirtPath);
	        }

	        // Set pagination parameters
	        query.setFirstResult((int) pageable.getOffset());
	        query.setMaxResults(pageable.getPageSize());

	        List<Ftp_Pending_File_Dtl> resultList = query.getResultList();

	        // Count query
	        String countQueryStr = "SELECT COUNT(*) " + hql;
	        Query countQuery = entityManager.createQuery(countQueryStr)
	                .setParameter("agentName", agentName);
	        if (dirtPath != null && !"".equals(dirtPath)) {
	            countQuery.setParameter("path", dirtPath);
	        }
	        Long totalCount = (Long) countQuery.getSingleResult();

	        return new PageImpl<>(resultList, pageable, totalCount);
	    } catch (Exception e) {
	        log.error("Error in fetchFtpPendingFileDtl", e);
	        throw new RuntimeException("Error in fetchFtpPendingFileDtl", e);
	    }
	}
	
	@Override
	public List<Object[]> getErrorDashBoard(int days, String category) {
		log.info("Inside getErrorDashBoard");
		Session session = null;
		Query query = null;
		List<Object[]> lst = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);

			Date today = new Date();
			Calendar cal = Calendar.getInstance();
			Date prevDate = null;
			if (days >= 1) {
			    cal.add(Calendar.DATE, -days);
			    prevDate = cal.getTime();
			} else {
			    cal.add(Calendar.MONTH, -1);
			    prevDate = cal.getTime();
			}

			String hql = "select SUM(totalCount), errorDescription, requestDate from Ftp_Dashboard_Details where requestDate between ?0 AND ?1 and " + 
					 "category=:category and errorDescription IS NOT NULL GROUP BY errorDescription, requestDate ORDER BY requestDate DESC";
			query = session.createQuery(hql);

			query.setParameter(0, prevDate);
			query.setParameter(1, today);
			query.setParameter("category", category);

			lst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getErrorDashBoard", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getErrorDashBoard", th);
		}
		return lst;
	}

	@Override
	public List<Object[]> getDashBoardData(int days, String category) {
		log.info("Inside getDashBoardData");
		Session session = null;
		Query query = null;
		List<Object[]> lst = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			
			Date today = new Date();
			Calendar cal = Calendar.getInstance();
			Date prevDate = null;
			String req = "";

			cal.setTime(today);
			if (days >= 1) {
			    cal.add(Calendar.DATE, -days);
			    prevDate = cal.getTime();
			    req = "D";
			} else {
			    cal.add(Calendar.MONTH, -1);
			    prevDate = cal.getTime();
			    req = "D";
			}
			
			String hql ="select requestDate,totalCount,firstCount,secondCount,requestMonth from Ftp_Dashboard_Details where "
					+ "requestDate  between ?0 AND ?1 and requestMonth=?2 and category=?3 ORDER BY requestDate DESC";
			query = session.createQuery(hql);
			
			query.setParameter(0, prevDate);
			query.setParameter(1, today);
			query.setParameter(2, req);
			query.setParameter(3, category);
			
			lst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getDashBoardData", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getDashBoardData", th);
		}
		return lst;
	}

}
