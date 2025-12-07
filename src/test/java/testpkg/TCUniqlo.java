package testpkg;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import basepkg.BCUniqlo;
import pagepkg.PCUniqlo;
//import utilities.KPExcelUtils;
import utilities.UtilUniqlo;

public class TCUniqlo extends BCUniqlo{
	@Test
	public void testing() throws Exception{
		PCUniqlo ob=new PCUniqlo(driver);
		ob.cookiesClose();
		ob.logoVerification();
		String actTitle=ob.titleVerification();
		test.log(Status.PASS, "Title Verified Successfully");
		test.log(Status.INFO, "Actual Title: "+actTitle);
		ob.profileClick();
		ob.okButton();
		
		String xl="C:\\Users\\SHIBIN\\OneDrive\\Documents\\Book1.xlsx";
		String sheet="sheet1";
		int rowCount=UtilUniqlo.getRowCount(xl, sheet);
		for(int i=1;i<=rowCount;i++) {
			String eMail=UtilUniqlo.getCellValue(xl, sheet, i, 0);
			System.out.println("Username: "+eMail);
			String passWord=UtilUniqlo.getCellValue(xl, sheet, i, 1);
			System.out.println("Password : "+passWord);
			
			ob.setValues(eMail, passWord);
			ob.logIn();
		}
		test.log(Status.PASS, "Logged in Successfully");
			ob.homeButton();
			ob.searchButton();
			ob.searchBox("T Shirts");
			ob.scrollDown();
			ob.FirstProd();
			ob.scrollDown1();
			ob.addToCart();
			test.log(Status.PASS, "Product added to cart");
			ob.cartpopclose();
			ob.back();
			ob.SortBy();
			ob.scrollDown();
			ob.newArrivalProduct();
			ob.scrollDown1();
			ob.addToCart();
			ob.cartpopclose();
			ob.cartClick();
			ob.scrollDown();
			ob.screenShot();
			test.log(Status.PASS, "Screenshot captured successfully");
		
	}


}
