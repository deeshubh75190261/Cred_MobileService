package com.credentek.fantailp.common;

import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMessage.RecipientType;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;

public class SendDownloadLinkOnEmail 
{
	private static final Logger log = LogManager.getLogger(SendDownloadLinkOnEmail.class);
	
	public static String  sendEmail(  String TO, String FROM ,final String USERNAME,final String PASSWORD , String CC,String SUBJECT,String messageText , JSONObject json) throws JSONException
	{

		String host = json.getString("SMTP_HOST");
		String smtp_auth = json.getString("SMTP_AUTH");
		String tls_enabled = json.getString("SMTP_TLS_ENABLED");
		String smtp_port = json.getString("SMTP_PORT");
		
		Properties props = new Properties();
		props.put("mail.smtp.auth", smtp_auth);
		props.put("mail.smtp.starttls.enable", tls_enabled);
		props.put("mail.smtp.host", host);
		props.put("mail.smtp.port", smtp_port);

		// Get the Session object.
		Session session = Session.getInstance(props,
				new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(USERNAME, PASSWORD);
			}
		});
		try 
		{
			// Create a default MimeMessage object.
			Message message = new MimeMessage(session);

			// Set From: header field of the header.
			message.setFrom(new InternetAddress(FROM));
			//  message.setCC(new InternetAddress(CC));

			// Set To: header field of the header.
			String [] l_toList=null;
			//if (p_toList == null || p_ccList == null)commented as CC email could be null
			if (TO == null)
			{
				log.error("Error : Invalid To/Cc List");
				return "ERROR";
			}

			if(TO!=null && TO.contains(",")) {
				l_toList= TO.split(",");
			}else if(TO!=null && TO.length()>5){
				l_toList= new String[1];
				l_toList[0]= TO;
			}

			if(l_toList!=null) {

				for (int i=0; i<l_toList.length; i++ )
				{
					if( l_toList[i].contains("@") && l_toList[i].contains(".") )
					{
						message.addRecipient(RecipientType.TO, new InternetAddress(l_toList[i].trim()));
					}
				}
			}

			/*
			 * message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(TO));
			 */
			/* message.addRecipient(RecipientType.BCC, new InternetAddress(BCC));*/

			//message.addRecipient(RecipientType.CC, new InternetAddress(CC));

			// Set Subject: header field
			message.setSubject(SUBJECT);

			// Now set the actual message
			//message.setText(messageText);
			
			//added by Ram 17-01-2019
			//for HTML page
			message.setContent(messageText,"text/html");

			// Send message
			Transport.send(message);

			return "success";

		}
		catch (MessagingException e) 
		{
			//throw new RuntimeException(e);
			log.error("Exception: ",e);
			return "error";
		}
		catch (Exception e) 
		{
			//throw new RuntimeException(e);
			log.error("Exception: ",e);
			return "error";
		}
	}

}