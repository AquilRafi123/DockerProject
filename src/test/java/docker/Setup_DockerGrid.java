package docker;

import java.io.IOException;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Setup_DockerGrid {
	
//	@Test(priority=1) 
	@BeforeTest
	void startDockerGrid() throws IOException, InterruptedException{
		Runtime.getRuntime().exec("cmd /c start start_dockergrid.bat");
		Thread.sleep(15000);
	};

//	@Test(priority=2)
	@AfterTest
	void stopDockerGrid() throws IOException, InterruptedException {
		Runtime.getRuntime().exec("cmd /c start stop_dockergrid.bat");
		Thread.sleep(15000);
		
		Runtime.getRuntime().exec("taskkill /f /im cmd.exe"); // closes all command prompt
//		using the following instead of above to avoid that build failure  after test execution even Pavan sir was facing this issue 
//		 Runtime.getRuntime().exec("cmd /c docker-compose down");
//		 System.out.println("🛑 Docker Grid stopped successfully!");
	}
	
}
