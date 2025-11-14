package Demo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DemoLog {
	static final Logger logger = LogManager.getLogger(DemoLog.class.getName());
		public static void sample(int i)
		{
		if (i == 1)
			logger.info("Started Test");
		else if (i == 2) 
			logger.info("Open Browser Test Passed");
		else if(i == 3) 
			logger.info("Opening Application Test Passed");
		else if(i == 4)
			logger.info("Finding Course Test Passed");
		else if(i == 5)
			logger.info("Error Capturing Test Passed");
		else if(i == 6)
			logger.info("Stopped Test");
		else if(i == 7)
			logger.error("Exception or Error");
	}
}
