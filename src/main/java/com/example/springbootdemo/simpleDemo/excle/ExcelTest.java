package com.example.springbootdemo.simpleDemo.excle;

import lombok.SneakyThrows;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * @author 25619
 * @date 2024/12/23 16:05:49
 * @Description:
 */
public class ExcelTest {

    @SneakyThrows
    public static void main(String[] args) {
        FileInputStream is= new FileInputStream("C:\\Users\\25619\\Desktop\\12.xlsx");
        Workbook workbook=new XSSFWorkbook(is);
        Sheet sheet=workbook.getSheetAt(0);
        Row row=sheet.getRow(0);
        System.out.println(row.getCell(3));
//        FileOutputStream fileOutputStream=new FileOutputStream("qwe.xlsx");
//        workbook.write(fileOutputStream);
//        fileOutputStream.close();
        is.close();
        System.out.println("================================Excel生成完成=====================================");



    }
}
