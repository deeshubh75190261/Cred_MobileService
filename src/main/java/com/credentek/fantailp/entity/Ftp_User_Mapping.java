package com.credentek.fantailp.entity;

import javax.persistence.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name="FTP_USER_MAPPING")
public class Ftp_User_Mapping {

	@Id
	@Column(name = "ID")
	@GeneratedValue(generator="generator")
	@GenericGenerator(name = "generator", strategy="increment")
	private Long mapId;
	
	@Column(name = "USER_ID", length = 20)
	private String userId;
	
	@Column(name = "SUBSCRIPTION_TOPIC")
	private String subscriptionTopic;
	
	@Column(name = "SUBSCRIPTION_FLAG")
	private String subscriptionFlag;

	public Long getMapId() {
		return mapId;
	}

	public void setMapId(Long mapId) {
		this.mapId = mapId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getSubscriptionTopic() {
		return subscriptionTopic;
	}

	public void setSubscriptionTopic(String subscriptionTopic) {
		this.subscriptionTopic = subscriptionTopic;
	}

	public String getSubscriptionFlag() {
		return subscriptionFlag;
	}

	public void setSubscriptionFlag(String subscriptionFlag) {
		this.subscriptionFlag = subscriptionFlag;
	}	
	
}
