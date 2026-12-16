package nabdologyAcademy.TestComponents;


/* Do i need to rerun again ? 
 * just to make sure it might be flaky test
 * to make sure if it is a real failure we can try 2 or 3 times
 * 
 * */
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * TestNG retry policy used by selected tests to make one additional attempt
 * after a failure.
 */
public class Retry implements IRetryAnalyzer {

	int count = 0;
	int maxTry = 1;

	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		if(count<maxTry)
		{
			count++;
			return true;
		}
		return false;
	}

}