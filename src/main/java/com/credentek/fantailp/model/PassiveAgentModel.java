package com.credentek.fantailp.model;

public class PassiveAgentModel {

	private String machineName;
	private String cpuCount;
	private String memorySize;
	private String freeDiskSpace;
	private String agentVersion;
	private String agentBinPath;
	private String agentJavaPath;
	private String agentJavaVersion;
	private String encryptKeyLength;
	private String encryptKeyProvider;
	private String encryptKeyFlag;
	private String encryptType;
	private String versionDate;
	private String instructionId;
	private String fqdnName;
	private String mgConsoleVersion;
	private boolean nxtMGVersionAvailable;
	private String nxtMGVersion;

	public String getMachineName() {
		return machineName;
	}

	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}

	public String getCpuCount() {
		return cpuCount;
	}

	public void setCpuCount(String cpuCount) {
		this.cpuCount = cpuCount;
	}

	public String getMemorySize() {
		return memorySize;
	}

	public void setMemorySize(String memorySize) {
		this.memorySize = memorySize;
	}

	public String getFreeDiskSpace() {
		return freeDiskSpace;
	}

	public void setFreeDiskSpace(String freeDiskSpace) {
		this.freeDiskSpace = freeDiskSpace;
	}

	public String getAgentVersion() {
		return agentVersion;
	}

	public void setAgentVersion(String agentVersion) {
		this.agentVersion = agentVersion;
	}

	public String getAgentBinPath() {
		return agentBinPath;
	}

	public void setAgentBinPath(String agentBinPath) {
		this.agentBinPath = agentBinPath;
	}

	public String getAgentJavaPath() {
		return agentJavaPath;
	}

	public void setAgentJavaPath(String agentJavaPath) {
		this.agentJavaPath = agentJavaPath;
	}

	public String getAgentJavaVersion() {
		return agentJavaVersion;
	}

	public void setAgentJavaVersion(String agentJavaVersion) {
		this.agentJavaVersion = agentJavaVersion;
	}

	public String getEncryptKeyLength() {
		return encryptKeyLength;
	}

	public void setEncryptKeyLength(String encryptKeyLength) {
		this.encryptKeyLength = encryptKeyLength;
	}

	public String getEncryptKeyProvider() {
		return encryptKeyProvider;
	}

	public void setEncryptKeyProvider(String encryptKeyProvider) {
		this.encryptKeyProvider = encryptKeyProvider;
	}

	public String getEncryptKeyFlag() {
		return encryptKeyFlag;
	}

	public void setEncryptKeyFlag(String encryptKeyFlag) {
		this.encryptKeyFlag = encryptKeyFlag;
	}

	public String getEncryptType() {
		return encryptType;
	}

	public void setEncryptType(String encryptType) {
		this.encryptType = encryptType;
	}

	public String getVersionDate() {
		return versionDate;
	}

	public void setVersionDate(String versionDate) {
		this.versionDate = versionDate;
	}

	public String getInstructionId() {
		return instructionId;
	}

	public void setInstructionId(String instructionId) {
		this.instructionId = instructionId;
	}

	public String getFqdnName() {
		return fqdnName;
	}

	public void setFqdnName(String fqdnName) {
		this.fqdnName = fqdnName;
	}

	@Override
	public String toString() {
		return "PassiveAgentModel [machineName=" + machineName + ", cpuCount=" + cpuCount + ", memorySize=" + memorySize
				+ ", freeDiskSpace=" + freeDiskSpace + ", agentVersion=" + agentVersion + ", agentBinPath="
				+ agentBinPath + ", agentJavaPath=" + agentJavaPath + ", agentJavaVersion=" + agentJavaVersion
				+ ", encryptKeyLength=" + encryptKeyLength + ", encryptKeyProvider=" + encryptKeyProvider
				+ ", encryptKeyFlag=" + encryptKeyFlag + ", encryptType=" + encryptType + ", versionDate=" + versionDate
				+ ", instructionId=" + instructionId + ", fqdnName=" + fqdnName + "]";
	}

	public String getMgConsoleVersion() {
		return mgConsoleVersion;
	}

	public void setMgConsoleVersion(String mgConsoleVersion) {
		this.mgConsoleVersion = mgConsoleVersion;
	}

	public boolean isNxtMGVersionAvailable() {
		return nxtMGVersionAvailable;
	}

	public void setNxtMGVersionAvailable(boolean nxtMGVersionAvailable) {
		this.nxtMGVersionAvailable = nxtMGVersionAvailable;
	}

	public String getNxtMGVersion() {
		return nxtMGVersion;
	}

	public void setNxtMGVersion(String nxtMGVersion) {
		this.nxtMGVersion = nxtMGVersion;
	}

}