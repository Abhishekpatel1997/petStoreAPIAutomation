package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

import api.utilities.*;

public class DataProviders {

	@DataProvider(name="Data")
	public String [][] getAllData() throws IOException
	{
		String path=System.getProperty("user.dir")+"//TestData//User_TestData.xlsx";
		
		ExcelUtilities xlutil=new ExcelUtilities(path);//creating an object for XLUtility
		
		int totalrows=xlutil.getRowCount("Sheet1");	
		int totalcols=xlutil.getCellCount("Sheet1",1);
				
		String apidata[][]=new String[totalrows][totalcols];//created for two dimension array which can store the data user and password
		
		for(int i=1;i<=totalrows;i++)  //1   //read the data from xl storing in two deminsional array
		{		
			for(int j=0;j<totalcols;j++)  //0    i is rows j is col
			{
				apidata[i-1][j]= xlutil.getCellData("Sheet1",i, j);  //1,0
			}
		}
	return apidata;//returning two dimension array
				
	}
	
	@DataProvider(name="UserName")
	public String[] getUserName() throws IOException
	{
		String path=System.getProperty("user.dir")+"//TestData//User_TestData.xlsx";
		
		ExcelUtilities xlutil=new ExcelUtilities(path);//creating an object for XLUtility
		
		int totalrows=xlutil.getRowCount("Sheet1");	
		
				
		String apidata[]=new String[totalrows];//created for two dimension array which can store the data user and password
		
		for(int i=1;i<=totalrows;i++)  //1   //read the data from xl storing in two deminsional array
		{		
			
				apidata[i-1]= xlutil.getCellData("Sheet1",i, 1);  //1,0
			
		}
	return apidata;//returning two dimension array
				
	}
}
