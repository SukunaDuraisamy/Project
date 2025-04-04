package Parameter;

import org.testng.annotations.Test;

public class newTest1 {

@Test(groups = {"F1","F2"})
public void Test1()
{
	System.out.println("Include F1 and F2");
}

@Test(groups = {"F1"})
public void Test2()
{
	System.out.println("Include F1");
}

@Test(groups = {"F2"})
public void Test3()
{
	System.out.println("Include F2");
}

@Test(groups = {"F1"})
public void Test4()
{
	System.out.println("Include F1");
}
}
