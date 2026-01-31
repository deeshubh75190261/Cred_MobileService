package com.credentek.fantailp;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class FantailAndroidServiceApplication {

	private static final Logger logger = LogManager.getLogger(FantailAndroidServiceApplication.class);
	
	public static void main(String[] args) {
		SpringApplication.run(FantailAndroidServiceApplication.class, args);
		String releaseDate="02-JANUARY-2024";
		String releaseVersion="1.0.0";
		logger.info("*********************************");
		logger.info("Release Date  :: " + releaseDate);
		logger.info("Release Version :: " + releaseVersion);
		logger.info("FANTAIL-P Service Started Successfully");
		logger.info("*********************************");
	}

}
