package com.credentek.fantailp.common;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.Socket;
import java.net.SocketException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SocketClient {
	private String m_IpAdress;
	private int m_port;
	Socket m_sock;// = new Socket("localhost", 6789);
	Status status;
	Crypt m_ptrCrypt = new Crypt();
	private String m_secretKey;
	// GlobalDataArea m_gd = GlobalDataArea.getInstance();
	BufferedReader inFromUser;
	private int m_threadID = 0;

	final static Logger log = LogManager.getLogger("SocketClient");

	private int m_timeOut = 3; // Added by Ashutosh on 12-Aug-21. As discussed with Pravin Sir,to handle
								// parameterized timeout in socket.
	// final static Logger log = LogManager.getLogger("SocketClient");

	public SocketClient() {
		super();
	}

	public SocketClient(String p_IPadd, int p_prt, int m_ID, int p_timeOut) {
		m_IpAdress = p_IPadd; // we will get from xml file
		m_port = p_prt; // we will get from xml file
		m_threadID = m_ID;
		m_ptrCrypt.Init(m_threadID, "AES", "");
		m_timeOut = p_timeOut;
	}

	public void closeSocket() {
		try {
			if (m_sock != null && m_sock.isClosed() == false) {
				m_sock.close();
				m_sock = null;
			}

			if (inFromUser != null) {
				inFromUser.close();
			}
		} catch (IOException e) {
			log.error("TID[" + m_threadID + "]:", e);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]:", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable:: ", e);
		}
	}

	public int createSocket() {
		try {
			if (m_sock != null && m_sock.isClosed() == false) {
				m_sock.close();
				m_sock = null;
			}

			m_sock = new Socket(m_IpAdress, m_port);
		} catch (ConnectException e1) {
			log.error("TID[" + m_threadID + "]:", e1);
			return Constants.AGENT_DOWN;
		} catch (NoRouteToHostException e1) {
			log.error("TID[" + m_threadID + "]:", e1);
			return Constants.MACHINE_DOWN;
		} catch (IOException e) {
			log.error("TID[" + m_threadID + "]:", e);
			return Constants.SOCKET_FAIL;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]:", e);
			return Constants.SOCKET_FAIL;
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable:: ", e);
			return Constants.SOCKET_FAIL;
		}
		return Constants.SOCKET_OK;
	}

	public int getSocketConnection(char p_encFlag, String encKey) {
		try {
			String m_msg = "";
			try {

				m_msg = String.format("TID[%d]: Going to conn %s,%d,%d", m_threadID, m_IpAdress, m_port,
						m_sock.getLocalPort());
				log.info(m_msg);
				// log.info("Going to connect "+ m_sock.getInetAddress());
				inFromUser = new BufferedReader(new InputStreamReader(m_sock.getInputStream()));
			} catch (IOException e) {
				log.error("TID[" + m_threadID + "] : ", e);
				return Constants.SOCKET_FAIL;
			} catch (Exception e) {
				log.error("TID[" + m_threadID + "] : Error in getSocketConnection", e);
				return Constants.SOCKET_FAIL;
			} catch (Throwable e) {
				log.error("TID[" + m_threadID + "]: Throwable:: ", e);
				return Constants.SOCKET_FAIL;
			}

			int l_len = Constants.MAX_RECV_DATA_LEN;
			char l_encFlag = 'N';
			String l_secretKeyEncrypted = null;

			String l_publicKey = "<PUBKEY>" + encKey; // m_gd.m_encrptKey;

			if (p_encFlag == 'Y') {

				int l_totalByteSend = (int) sendSocketCommand(l_publicKey);
				if (l_totalByteSend < 0) {
					m_msg = String.format("TID[%d] : Invalid Byte Send %s", m_threadID, l_totalByteSend);
					log.info(m_msg);
					// log.error("Invalid Byte Send "+l_totalByteSend);
					return Constants.SOCKET_FAIL;
				}
				l_secretKeyEncrypted = getSocketCommand(l_secretKeyEncrypted, l_len, l_encFlag);
				if (l_secretKeyEncrypted.equals("ERROR")) {
					return Constants.SOCKET_FAIL;
				}
				int l_totalByteRecv = l_secretKeyEncrypted.length();
				if (l_totalByteRecv < 0) {

					m_msg = String.format("TID[%d] : Invalid Byte Rec %s", m_threadID, l_totalByteSend);
					log.info(m_msg);
					// log.error("Invalid Byte Recieved "+l_totalByteSend);
					return Constants.SOCKET_FAIL;
				}
				// Pravin moved PrivateKey creation code from here to AgentMain

				try {

					// l_rsaPrivateKey = getPrivateKeyFromPem(temp);
					m_secretKey = m_ptrCrypt.DecryptDataUsingPrivateKey(l_secretKeyEncrypted, l_totalByteRecv,
							m_secretKey, m_ptrCrypt.getPrivateKey()); // m_gd.m_privateKey);

				} catch (Exception ex) {
					log.error("TID[" + m_threadID + "]", ex);
					return Constants.SOCKET_FAIL;
				}

				int l_totalByteDecryptLen = m_secretKey.length();
				if (l_totalByteDecryptLen < 0) {
					m_msg = String.format("TID[%d] : Error while Decrypt in socket connection ", m_threadID);
					log.error(m_msg);

					// delete m_ptrCrypt;
					// m_ptrCrypt = NULL;
					sendSocketCommand("NACK ");
					return Constants.SOCKET_FAIL;
				}
				// 5.Send ACK from server
				l_totalByteSend = (int) sendSocketCommand("ACK ");

				if (l_totalByteSend < 0) {
					m_msg = String.format("TID[%d] : Unable to send byte on socket %d", m_threadID, l_totalByteSend);
					log.error(m_msg);
					return Constants.SOCKET_FAIL;
				} else {
					return Constants.SOCKET_OK;
				}
			} else {
				return Constants.SOCKET_OK;

			}
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]:", e);
			return Constants.SOCKET_FAIL;
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable:: ", e);
			return Constants.SOCKET_FAIL;
		}
	}

	public long sendSocketCommand(String send_data, char p_channelEncryptFlg) // for ascii
	{
		String l_dataLenBuf = null;
		String l_encSendData = null;
		long l_dataLen = 0;

		try {

			if (p_channelEncryptFlg == 'Y') {
				l_encSendData = m_ptrCrypt.EncryptString(send_data, send_data.length(), l_encSendData, l_dataLen,
						m_secretKey);

				// Changed by Pravin - 13-Mar-2017
				l_dataLen = l_encSendData.length();
				l_dataLenBuf = String.format("%08d|", l_dataLen);
				sendSocketDataByString(l_dataLenBuf, l_dataLenBuf.length());
				sendSocketDataByString(l_encSendData, l_dataLen);
			} else {
				l_dataLen = send_data.length();
				l_dataLenBuf = String.format("%08d|", l_dataLen);
				sendSocketDataByString(l_dataLenBuf, l_dataLenBuf.length());
				sendSocketDataByString(send_data, l_dataLen);
			}
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]:", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable:: ", e);
		}

		return send_data.length();

	}

	public String getSocketCommand(String p_recvData, int len, char p_channelEncryptFlg) {
		String l_recvEncData = null;
		String l_commandLenBuf = null;
		long l_commandLen = 9;
		long l_dataLen = 0;
		long l_bytesRecd = 0;
		long l_totalBytesRecd = 0;
		long l_outStrLen = 0;

		String l_recvDecData = null;
		String l_encPtr = null;
		try {
			l_recvDecData = p_recvData;

			l_encPtr = l_recvEncData;

			l_commandLenBuf = getSocketDataByString(l_commandLenBuf, l_commandLen);
			l_bytesRecd = l_commandLenBuf.length();
			// If any 3rd party wants to connect to agent, then close connection because it
			// will not send foll format "xxxxx|" length and "|" and return
			if (l_commandLenBuf.equals("<SOCKET TIMEOUT>")) {
				log.error("TID[" + m_threadID + "] Socket TimeOut");
				return "ERROR";
			}

			/*
			 * if(l_bytesRecd <= 0) { log.error("Invalid bytes Received: "+l_bytesRecd);
			 * return " "; }
			 */

			if (l_commandLenBuf != null && l_commandLenBuf.length() <= 8) {
				log.error("TID[" + m_threadID + "] WRONG COMMAND - " + l_bytesRecd);
				return "";
			}

			if (l_commandLenBuf.charAt(8) != '|') {
				String m_msg = String.format("TID[%d] :Invalid Data from socket  %s", m_threadID, l_commandLenBuf);
				log.info(m_msg);
				return "ERROR";
			}

			l_dataLen = Long.parseLong(l_commandLenBuf.substring(0, 8));
			l_encPtr = "";
			String l_recvData = ""; // ADDED BY PRAVIN ON 30-JUL-2015
			while (l_totalBytesRecd < l_dataLen) {
				l_recvData = getSocketDataByString(l_encPtr, l_dataLen - l_totalBytesRecd);

				if (l_recvData.equals("<SOCKET TIMEOUT>")) // CONDITION ADDED BY PRAVIN ON 30-JUL-2015 TO CHECK TIMEOUT
															// ERROR in GETSOCKETDATABYSTRING
				{
					log.error("TID[" + m_threadID + "]" + "Socket Timeout");
					return "ERROR";
				}

				l_encPtr += l_recvData;
				l_bytesRecd = l_encPtr.length();
				if (l_bytesRecd < 0) {
					String m_msg = String.format("TID[%d] : Byte Recieved %s", m_threadID, l_bytesRecd);
					log.info(m_msg);

					log.error("TID[" + m_threadID + "]" + "Socket Timeout");

					return "ERROR";
				}

				l_totalBytesRecd += l_bytesRecd;
			}

			l_recvEncData = l_encPtr;
			l_outStrLen = l_totalBytesRecd;
			if (p_channelEncryptFlg == 'Y') {
				l_recvDecData = m_ptrCrypt.DecryptString(l_recvEncData, l_totalBytesRecd, l_recvDecData, l_outStrLen,
						m_secretKey);
			} else if (p_channelEncryptFlg == 'A') {
				if (l_recvEncData.contains("PASV") == true) {
					// m_gd.m_channelEncryptFlg = 'N';
					// l_recvDecData = String.format("%s", l_recvEncData);
					l_recvDecData = l_recvEncData;
				} else {
					// m_gd.m_channelEncryptFlg = 'Y';
					l_recvDecData = m_ptrCrypt.DecryptString(l_recvEncData, l_totalBytesRecd, l_recvDecData,
							l_outStrLen, m_secretKey);
				}
			} else {
				l_recvDecData = l_recvEncData;
			}

		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]:", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable:: ", e);
		}
		return l_recvDecData;
	}

	public String getSocketDataByString(String p_recvData, long len) {
		long dataLen = 0;
		long totalBytesRead = 0;
		int bytesRead = 0;
		char[] recvData = new char[50000 + 1];
		recvData[0] = '\0';
		String messageFromServer = "";
		dataLen = len;
		int remBytes = 0;
		try {
			m_sock.setSoTimeout(m_timeOut * Constants.SOCK_TIMEOUT); // Pravin changed from 2* to 3*
		} catch (SocketException e1) {
			log.error("TID[" + m_threadID + "]", e1);
		}

		try {

			while (totalBytesRead < dataLen) {
				recvData[0] = '\0';
				bytesRead = 0;
				remBytes = (int) (dataLen - totalBytesRead);
				try {
					if ((remBytes) > 50000)// Condition to read greater than 50000byte data By Vagesh Sir on Dated
											// 4Jan2013 to read last byte in agentlogview from socket
					{

						bytesRead = inFromUser.read(recvData, 0, 50000);
					} else {
						bytesRead = inFromUser.read(recvData, 0, remBytes);// Condition to read less than 50000byte data
																			// By Vagesh Sir on Dated 4Jan2013 to read
																			// last byte in agentlogview from socket
						// bytesRead=inFromUser.read(recvData);
					}
				} catch (IOException e) {
					log.error("TID[" + m_threadID + "]", e);
					messageFromServer = "<SOCKET TIMEOUT>";
					break;
				}
				if (bytesRead == -1) {
					String m_msg = String.format(
							"TID[%d] : Byte Read:%d while reading data from IP:%s and Port:%d. Total Required data to read is:%d and actual read data is:%d",
							m_threadID, bytesRead, m_IpAdress, m_port, len, totalBytesRead);
					log.info(m_msg);
					// Temporary code added by ashutosh to debug the issue as logs are getting full
//					log.info("TID["+m_threadID+"] : Going to sleep for next 30 minutes");
//					Thread.sleep(30*60*1000);
					// End of Temporary Code
					messageFromServer = "<SOCKET TIMEOUT>";
					break;
				} else if (bytesRead > 0) {
					recvData[bytesRead] = '\0';
					totalBytesRead += bytesRead;
					String a = String.valueOf(recvData, 0, bytesRead);
					messageFromServer += a;
				}
			}

		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]:", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable:: ", e);
		}

		return messageFromServer;
	}

	public long sendSocketDataByString(String send_data, long len) // for Binary
	{
		try {
			OutputStream socketOutput = m_sock.getOutputStream();
			socketOutput.write(send_data.getBytes("ISO-8859-1"));
			socketOutput.flush();
		} catch (IOException e) {
			log.error("TID[" + m_threadID + "]", e);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]:", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable:: ", e);
		}
		return send_data.length();
	}

	public long sendSocketCommand(String send_data) // for ascii
	{
		try {
			String l_dataLenBuf = String.format("%08d|", send_data.length());
			sendSocketDataByString(l_dataLenBuf, l_dataLenBuf.length());
			sendSocketDataByString(send_data, send_data.length());
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]:", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable:: ", e);
		}
		return send_data.length();
	}
}
