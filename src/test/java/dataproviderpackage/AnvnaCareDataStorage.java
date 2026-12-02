package dataproviderpackage;

import org.testng.annotations.DataProvider;
import utilitypackage.ExcelUtils;

public class AnvnaCareDataStorage
{
    ExcelUtils excel;

    @DataProvider(name = "DummyData")
    public Object[][] getDummyData()
    {
        Object[][] arr = new Object[3][2];

        arr[0][0]="Java";
        arr[0][1]="Selenium";
        arr[1][0]="Javascript";
        arr[1][1]="PlayWright";
        arr[2][0]="Python";
        arr[2][1]="API";

        return arr;
    }

    @DataProvider(name="ExcelData")
    public Object[][] getExcelData()
    {
        Object[][] arr;

        try
        {
            excel = new ExcelUtils();

            int firstRow = excel.getFirstRowCountFromSheet("DataSheet");
            int lastRow = excel.getLastRowCountFromSheet("DataSheet");

            int firstCell = excel.getFirstCellCountFromRowInSheet("DataSheet",firstRow);
            int lastCell = excel.getLastCellCountFromRowInSheet("DataSheet",firstRow);

            arr = new Object[lastRow-firstRow][lastCell-firstCell];

            for(int r=firstRow+1;r<=lastRow;r++)
            {
                for(int c=firstCell;c<lastCell;c++)
                {
                    arr[r-1][c]= excel.getSingleCellData("DataSheet",r,c);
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
