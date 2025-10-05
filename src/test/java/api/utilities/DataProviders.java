package api.utilities;

import java.io.IOException;
import java.util.List;

import org.testng.annotations.DataProvider;


public class DataProviders {
	ExcelUtility xl;
	@DataProvider(name = "data")
	public String[][] getAllData() throws IOException {
		String path = System.getProperty("user.dir")+"\\testData\\Userdata.xlsx";
		ExcelUtility xl = new ExcelUtility(path);
		int rowCount = xl.getRowCount("Sheet1");
		int colCount = xl.getCellCount("Sheet1", 1);

		String[][] apidata = new String[rowCount][colCount];

		for (int i = 1; i <= rowCount; i++) {
			for (int j = 0; j < colCount; j++) {
				apidata[i - 1][j] = xl.getCellData("Sheet1", i, j);
			}
		}
		return apidata;

	}

	@DataProvider(name="userId")
	public Object[] getUserName() throws IOException {
		String path=System.getProperty("user.dir")+"//testData//Userdata.xlsx";

		ExcelUtility xl=new ExcelUtility(path);
		
		int rownum=xl.getRowCount("Sheet2");
		Object apiData[]=new Object[rownum];
		for(int i=1;i<=rownum;i++ ) {
			apiData[i-1]=Integer.parseInt(xl.getCellData("Sheet2",i, 0));
		}
		return apiData;
	}
	
	public static void writeUserIdsToExcel(List<Integer> ids) throws IOException {
		ExcelUtility excel = new ExcelUtility(System.getProperty("user.dir")+"\\testData\\Userdata.xlsx");

	    int rowNum = 1; // you can choose row 0 or any row you like
	    int colNum = 0;
	    for (int i = 0; i < ids.size(); i++) {
	        excel.setCellData("Sheet2",rowNum+i,colNum,String.valueOf(ids.get(i))); // write ID in different columns
	        System.out.println("User ID " + ids.get(i) + " written at row " +(rowNum+i)+",column " + colNum);
	    }
	}
}
