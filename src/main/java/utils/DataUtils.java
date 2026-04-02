package utils;

import org.testng.annotations.DataProvider;
import seBasics.S19_ReadFromExcel;

import java.io.IOException;

public class DataUtils {
    @DataProvider(name = "login", parallel = false)
    public String[][] getData(){

        String data[][] = new String[2][2];
        data[0][0]="karthispirit";
        data[0][1]="1234";
        data[1][0]="prema";
        data[1][1]="1234";

        return data;
    }

    @DataProvider(indices = {1})
    public String[][] getData1(){

        String data[][] = new String[2][2];
        data[0][0]="karthispirit1";
        data[0][1]="1234";
        data[1][0]="prema1";
        data[1][1]="1234";

        return data;
    }

    @DataProvider(name = "loginExcel", parallel = false)
    public String[][] getDataExcel() throws IOException {
        //String[][] excelData =
//          String data[][] = new String[2][2];
//        data[0][0]="karthispirit";
//        data[0][1]="1234";
//        data[1][0]="prema";
//        data[1][1]="1234";

        return S19_ReadFromExcel.getExcelData();
    }
}
