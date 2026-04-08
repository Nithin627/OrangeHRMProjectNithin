package com.orangehrm.utilities;

import org.apache.logging.log4j.*;

public class LoggerManager {

	public static Logger getLogger(Class<?> clazz) {

		return LogManager.getLogger();

	}

}
