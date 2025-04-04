package junit;

import org.junit.Test;

public class Timeout {
	@Test(timeout = 2000)
	public void timeout() throws InterruptedException
	{
		Thread.sleep(1500);
	}
}
