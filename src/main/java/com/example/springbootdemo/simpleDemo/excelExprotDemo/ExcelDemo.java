package com.example.springbootdemo.simpleDemo.excelExprotDemo;

import com.example.springbootdemo.simpleDemo.excle.DynamicBackgroundWatermark;
import com.example.springbootdemo.simpleDemo.excle.ExcelUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.WeakHashMap;

/**
 * @author 25619
 * @date 2024/12/13 11:23:46
 * @Description:
 */
public class ExcelDemo {
    public static void main(String[] args) throws IOException {
        FileOutputStream fileOutputStream=new FileOutputStream("qwe.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook();
        ExcelUtil.addWaterMark(workbook);

        workbook.createSheet("1");
        workbook.write(fileOutputStream);
        fileOutputStream.close();
    }

}
