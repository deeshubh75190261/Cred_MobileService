package com.credentek.fantailp.commonagentservice;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.commonagentdao.RequestDao;
import com.credentek.fantailp.model.CommonRequestModel;

@Service
public class RequestServiceImpl implements RequestService {

	protected Logger log = LogManager.getLogger(RequestServiceImpl.class);

	@Autowired
	private RequestDao requestDao;

	@Override
	public String getPendingSRList(CommonRequestModel commonRequestModel) throws JSONException {
		log.info("Inside RequestServiceImpl's getPendingSRList: ");
		JSONArray l_dataArray = new JSONArray();
		if (commonRequestModel != null) {
			String userId = commonRequestModel.getUserId();
			if (userId != null) {
				List<Object[]> fetchPendingSRList = requestDao.fetchPendingSRList(userId);
				if (fetchPendingSRList.size() > 0) {

					for (Object[] srDtls : fetchPendingSRList) {
						JSONObject reqData = new JSONObject();
						SimpleDateFormat formatter = new SimpleDateFormat("dd MMM, yyyy HH:mm:ss");
						if (srDtls[0] == null || srDtls[0] == "") {
							reqData.put("requestId", "--");
						} else {
							reqData.put("requestId", srDtls[0]);
						}

						if (srDtls[1] == null || srDtls[1] == "") {
							reqData.put("requestTitle", "--");
						} else {
							reqData.put("requestTitle", srDtls[1]);
						}

						if (srDtls[2] == null || srDtls[2] == "") {
							reqData.put("requestDesc", "--");
						} else {
							reqData.put("requestDesc", srDtls[2]);
						}

						if (srDtls[3] == null || srDtls[3] == "") {
							reqData.put("agentName", "--");
						} else {
							reqData.put("agentName", srDtls[3]);
						}

						if (srDtls[4] == null || srDtls[4] == "") {
							reqData.put("userId", "--");
						} else {
							reqData.put("userId", srDtls[4]);
						}

						if (srDtls[5] == null || srDtls[5] == "") {
							reqData.put("requestDate", "--");
						} else {
							Timestamp l_reqDate = (Timestamp) srDtls[5];
							Date l_requestDate = new Date(l_reqDate.getTime());
							reqData.put("requestDate", formatter.format(l_requestDate));
						}

						if (srDtls[6] == null || srDtls[6] == "") {
							reqData.put("requestStatus", "--");
						} else {
							reqData.put("requestStatus", srDtls[6]);
						}

						if (srDtls[7] == null || srDtls[7] == "") {
							reqData.put("closeDate", "--");
						} else {
							Timestamp l_reqDate = (Timestamp) srDtls[7];
							Date l_requestDate = new Date(l_reqDate.getTime());
							reqData.put("closeDate", formatter.format(l_requestDate));
						}

						if (srDtls[8] == null || srDtls[8] == "") {
							reqData.put("assignee", "--");
						} else {
							reqData.put("assignee", srDtls[8]);
						}

						if (srDtls[9] == null || srDtls[9] == "") {
							reqData.put("remark", "--");
						} else {
							reqData.put("remark", srDtls[9]);
						}

						l_dataArray.put(reqData);
					}

				}
			}
		}
		return l_dataArray.toString();
	}

	@Override
	public Integer saveFtpCustServiceRequest(CommonRequestModel commonRequestModel) {
		Integer serviceRequestID = 0;
		if (commonRequestModel != null) {
			String agentName = commonRequestModel.getAgentName();
			String userId = commonRequestModel.getUserId();
			String title = commonRequestModel.getTitle();
			String description = commonRequestModel.getDescription();
			serviceRequestID = requestDao.saveFtpCustServiceRequestDtls(agentName, userId, title, description);
		}
		return serviceRequestID;
	}

}
