package com.example.springbootdemo.simpleDemo.excle;

/**
 * @author 25619
 * @date 2025/2/24 14:46:53
 * @Description:
 */
import org.apache.poi.sl.usermodel.SlideShow;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;

public class ExcelFormulaExecutor {
    public static void main(String[] args) throws Exception {
        // 1. 加载Excel文件（假设为.xlsx格式）
        Workbook workbook = new XSSFWorkbook(new FileInputStream("data.xlsx"));
        Sheet sheet = workbook.getSheetAt(0);

        // 2. 获取含公式的单元格（示例：A3单元格包含公式=A1+A2）
        Cell formulaCell = sheet.getRow(2).getCell(0);

        // 3. 创建公式评估器
        FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();

        // 4. 执行公式计算并获取结果
        CellValue cellValue = evaluator.evaluate(formulaCell);
        System.out.println("计算结果: " + cellValue.getNumberValue());



    }
}
