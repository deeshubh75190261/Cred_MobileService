package com.credentek.fantailp.commonagentservice;
import java.util.Map;

import com.credentek.fantailp.model.CommonRequestModel;

public interface FileUploadService {

	public Map<String,Object> fileUploadAPI(CommonRequestModel commonRequestModel);
}
