package com.example.springbootdemo.simpleDemo.excle;

/**
 * @author 25619
 * @date 2024/12/24 09:11:42
 * @Description:
 */
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFRichTextString;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;

import java.io.FileOutputStream;

public class POIWatermarkExample {
    public static void main(String[] args) throws Exception {
        // 创建一个新的工作簿
        Workbook workbook = new XSSFWorkbook();

        // 创建一个工作表
        Sheet sheet = workbook.createSheet("Sheet1");

        // 创建一个绘图并设置其属性
        Drawing drawing = sheet.createDrawingPatriarch();
        ClientAnchor anchor = drawing.createAnchor(0, 0, 0, 0, 0, 5, 10, 15);

        // 创建一个水印
        Comment comment = drawing.createCellComment(anchor);
        comment.setString(new XSSFRichTextString("这是水印"));

        // 水印不会显示，除非你将它添加到一个单元格
        // 下面的代码是将水印添加到第一行第一列的单元格
        Row row = sheet.createRow(0);
        Cell cell = row.createCell(0);
        cell.setCellComment(comment);

        // 写入文件
        FileOutputStream fileOut = new FileOutputStream("watermark.xlsx");
        workbook.write(fileOut);
        fileOut.close();
    }
}