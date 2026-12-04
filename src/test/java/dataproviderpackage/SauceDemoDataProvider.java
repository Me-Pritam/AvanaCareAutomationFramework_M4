package dataproviderpackage;

import org.testng.annotations.DataProvider;
import utilitypackage.ExcelUtils;

public class SauceDemoDataProvider
{
    ExcelUtils excel = new ExcelUtils();

    @DataProvider(name="getProductName")
    public Object[][] getProductName()
    {
        try
        {
            Object[][] arr;

            int firstRow = excel.getFirstRowCountFromSheet("Product_Name");
            int lastRow = excel.getLastRowCountFromSheet("Product_Name");

            int firstCell = excel.getFirstCellCountFromRowInSheet("Product_Name",firstRow);
            int lastCell = excel.getLastCellCountFromRowInSheet("Product_Name",firstRow);

            arr = new Object[lastRow-firstRow][lastCell-firstCell];

            for(int r=firstRow+1;r<=lastRow;r++)
            {
                for(int c=firstCell;c<lastCell;c++)
                {
                    arr[r-1][c] = excel.getSingleCellData("Product_Name",r,c);
                }
            }

            return arr;
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        return null;
    }
}
