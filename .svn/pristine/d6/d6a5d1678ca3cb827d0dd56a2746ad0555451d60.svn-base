package com.credentek.fantailp.common;

import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.credentek.fantailp.dao.AgentDao;

@Component
public class SocketConnection {
	
	public long m_threadID;
	protected Status m_status = new Status() ;
	protected String m_msg;
	private String SLASH_CHAR="";
	String m_recvData ="";
	
	private HashMap<String, String>  mp;
	
	@Autowired
	private AgentDao agentDao;
	
	private static final Logger log = LoggerFactory.getLogger(SocketConnection.class);
	
	public String ConnectAgentGeneric(AgentRequest  p_ptrAgentRequestStruct,  String p_recvBuf, long l_recvDataLen, Status p_status)
	{
		log.info("Inside ConnectAgentGeneric.");
		
		int l_retVal = 0;
		String l_recvData ="";
		l_recvDataLen = 0;
		long l_recvBufLen = 0;
		long l_sendBytes = 0;
		String l_ipAddress ;
		String l_channelEncryption = "N";
		long l_portNo = 0;
		String l_requestCmd ;
		
		try {
			p_status.SetStatus(Constants.SUCCESS,"");
			if("Y".equals(p_ptrAgentRequestStruct.m_passThruFlg))
			{
				l_ipAddress=p_ptrAgentRequestStruct.m_passThruIP;
				l_portNo = p_ptrAgentRequestStruct.m_ptruPortNo;
				l_requestCmd = "PTRU "+p_ptrAgentRequestStruct.m_agentIP +"^"+ p_ptrAgentRequestStruct.m_portNo +"^"+ p_ptrAgentRequestStruct.m_requestCmd;
				m_msg=String.format("TID[%d] : cmd=%s for agentIP=%s and port=%d", m_threadID, p_ptrAgentRequestStruct.m_requestCmd, p_ptrAgentRequestStruct.m_passThruIP , p_ptrAgentRequestStruct.m_ptruPortNo);
				log.info(m_msg);
			}
			else
			{
				l_ipAddress=p_ptrAgentRequestStruct.m_agentIP;
				l_portNo = p_ptrAgentRequestStruct.m_portNo;
				l_requestCmd = p_ptrAgentRequestStruct.m_requestCmd;
				m_msg=String.format("TID[%d] : cmd=%s for agentIP=%s and port=%d channel flag = %s", m_threadID , l_requestCmd , p_ptrAgentRequestStruct.m_agentIP ,  p_ptrAgentRequestStruct.m_portNo, p_ptrAgentRequestStruct.m_channelEncryption);
				log.info(m_msg);
			}
			SocketClient sc=new SocketClient(l_ipAddress,(int)l_portNo,(int)m_threadID,p_ptrAgentRequestStruct.m_timeOutValue);
			l_retVal = sc.createSocket();		
			p_ptrAgentRequestStruct.m_connectionStatus = l_retVal;
			try
			{
				if(l_retVal == Constants.SOCKET_OK)
				{
					//if(m_gd.g_debug)
					{
						m_msg = String.format( "TID[%d] : Socket Connection Channel Flag=%s" , m_threadID , p_ptrAgentRequestStruct.m_channelEncryption);
						log.debug(m_msg);
					}
					//mp.get("ENCRYPTION_KEY")
					String encKey=agentDao.loadParamMst("ENCRYPTION_KEY");
					
					log.debug("ENCRYPTION_KEY="+encKey);
					l_retVal = sc.getSocketConnection(p_ptrAgentRequestStruct.m_channelEncryption.charAt(0),encKey);
					if(l_retVal == Constants.SOCKET_OK)
					{
						m_msg = String.format( "TID[%d] send Socket Command=%s", m_threadID , l_requestCmd);
						log.debug(m_msg);
						l_sendBytes = sc.sendSocketCommand(l_requestCmd, p_ptrAgentRequestStruct.m_channelEncryption.charAt(0));
						if(l_sendBytes < 0)
						{
							m_msg = String.format( "TID[%d] : Failure in sending command to ip=%s, port=%d, cmd=%s", m_threadID, l_ipAddress, p_ptrAgentRequestStruct.m_portNo, l_requestCmd);
							log.error(m_msg);
							p_status.SetStatus(Constants.GALLOP_ERROR, "Error in sending command");
							//updateLastFileTrfStatus(p_ptrAgentRequestStruct.m_agentIP, "E");
							sc.closeSocket();
							return "ERROR";
						}
						m_msg = String.format( "TID[%d] : Send command to ipAddr=%s, port=%d", m_threadID, l_ipAddress, p_ptrAgentRequestStruct.m_portNo);
						log.debug(m_msg);
						l_channelEncryption = p_ptrAgentRequestStruct.m_channelEncryption;
						try
						{
							l_recvData =  sc.getSocketCommand(p_recvBuf, (int) l_recvBufLen, l_channelEncryption.charAt(0));
							l_recvDataLen = l_recvData.length();
							p_ptrAgentRequestStruct.m_channelEncryption = l_channelEncryption;
						} catch(Exception e) {
							p_recvBuf = "";
							m_msg = String.format( "TID[%d] : socket connection failed in connectAgentGeneric ipAddr=%s, port=%d",  m_threadID ,  p_ptrAgentRequestStruct.m_agentIP , p_ptrAgentRequestStruct.m_portNo);
							log.error("Exception : ",e);
							p_status.SetStatus(Constants.GALLOP_ERROR, "client socket creation failed");
							//updateLastFileTrfStatus(p_ptrAgentRequestStruct.m_agentIP, "E");
						}
						//Added by Atin on 07Oct2013 as suggested by Vagesh Sir
						if(l_recvDataLen <= 0)
						{
							p_recvBuf = " ";
							m_msg = String.format(  "TID[%d] : sock conn failed in connAgentGen ip=%s, port=%d", m_threadID , p_ptrAgentRequestStruct.m_agentIP , p_ptrAgentRequestStruct.m_portNo);
							log.error(m_msg);
							p_status.SetStatus(Constants.GALLOP_ERROR, "client socket creation failed");
							//updateLastFileTrfStatus(p_ptrAgentRequestStruct.m_agentIP, "E");
						}

						else
						{
							p_recvBuf = "";
						}

						//updateLastFileTrfStatus(p_ptrAgentRequestStruct.m_agentIP, "S");
					}
					else
					{
						p_recvBuf = "";
						m_msg = String.format(   "TID[%d] : sock conn failed in connAgentGen ip=%s, port=%d", m_threadID , p_ptrAgentRequestStruct.m_agentIP , p_ptrAgentRequestStruct.m_portNo);
						log.error(m_msg);
						p_status.SetStatus(Constants.GALLOP_ERROR, "client socket creation failed");
						//updateLastFileTrfStatus(p_ptrAgentRequestStruct.m_agentIP, "E");
					}
				}
				else if(l_retVal ==Constants.AGENT_DOWN )
				{
					m_msg = String.format("TID[%d] : Agent is down on ip=%s, port=%d", m_threadID , p_ptrAgentRequestStruct.m_agentIP , p_ptrAgentRequestStruct.m_portNo);
					log.error(m_msg);
					p_status.SetStatus(Constants.AGENT_DOWN, "client socket creation failed");
					//agentDownDao.addAgentDownEntry(downRequest);
					//updateLastFileTrfStatus(p_ptrAgentRequestStruct.m_agentIP, "A");
				}
				else if(l_retVal ==Constants.MACHINE_DOWN)
				{
					m_msg = String.format("TID[%d] : Machine/Network is down on  ip=%s, port=%d", m_threadID , p_ptrAgentRequestStruct.m_agentIP , p_ptrAgentRequestStruct.m_portNo);
					log.error(m_msg);
					p_status.SetStatus(Constants.MACHINE_DOWN, "client socket creation failed");
					//networkDownDao.addNetworkDownEntry(downRequest);
					//updateLastFileTrfStatus(p_ptrAgentRequestStruct.m_agentIP, "M");
				}
				else if(l_retVal == Constants.AGENT_LICENSE_KEY_EXPIRY)
				{
					m_msg = String.format("TID[%d]: Agent Licence Key Will Expire, ipAddr=%s, port=%d" , m_threadID , p_ptrAgentRequestStruct.m_agentIP , p_ptrAgentRequestStruct.m_portNo);
					log.info(m_msg);
					p_status.SetStatus(Constants.AGENT_LICENSE_KEY_EXPIRY, "Agent License Key Expiry");
				}
				else
				{
					m_msg = String.format("TID[%d] : Sock conn failed in connAgentGen ip=%s, port=%d", m_threadID , p_ptrAgentRequestStruct.m_agentIP , p_ptrAgentRequestStruct.m_portNo);
					log.error(m_msg);
					p_status.SetStatus(Constants.GALLOP_ERROR, "client socket creation failed");
					//updateLastFileTrfStatus(p_ptrAgentRequestStruct.m_agentIP, "E");
				}
			}catch(Exception e)
			{
				m_msg= String.format("TID[%d] client socket creation failed", m_threadID);
				log.error(m_msg);
				p_status.SetStatus(Constants.GALLOP_ERROR, "client socket creation failed");
				log.error("TID["+m_threadID+"]: Exception : ",e);
				//updateLastFileTrfStatus(p_ptrAgentRequestStruct.m_agentIP, "E");

			} catch(Throwable e) {
				log.error("TID["+m_threadID+"]: Throwable: ",e);
				m_msg= String.format("TID[%d] client socket creation failed", m_threadID);
				log.error(m_msg);
				p_status.SetStatus(Constants.GALLOP_ERROR, "client socket creation failed");
				//updateLastFileTrfStatus(p_ptrAgentRequestStruct.m_agentIP, "E");
			}
			sc.closeSocket();
			
		}catch (Exception e) {
			log.info("ERROR : Inside SocketConnection : ",e);
		}catch (Throwable e) {
			log.info("ERROR : Inside SocketConnection : ",e);
		}
		
		
		return l_recvData;
	}

}
