package com.example.springbootdemo.simpleDemo.excle;

/**
 * @author 25619
 * @date 2024/12/23 10:43:43
 * @Description:
 */


//import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.xssf.usermodel.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class DynamicBackgroundWatermark {
    public static void main(String[] args) throws Exception {
        XSSFWorkbook workbook = new XSSFWorkbook(); // 创建新的Excel工作簿

        XSSFSheet sheet = workbook.createSheet("Sheet1"); // 创建一个工作表


        // 创建一个绘图并设置位置
        XSSFDrawing drawing = sheet.createDrawingPatriarch();

        XSSFClientAnchor anchor = drawing.createAnchor(0,0,0,0,0,0,0,0);

//        anchor.setAnchorType(3);

        ByteArrayOutputStream byteArrayOutputStream = DynamicBackgroundWatermark.createWaterMark("admin");

        int pictureIdx = workbook.addPicture(byteArrayOutputStream.toByteArray(),Workbook.PICTURE_TYPE_PNG);

        // 创建一个绘图
        XSSFPicture picture = drawing.createPicture(anchor, pictureIdx);
        picture.resize();


        // 设置背景图片作为水印
//        sheet.groupoup(ImageIO.read(new File("watermark.jpg")), CellImageType.THUMBNAIL);
        //userxx是导出人员账号和姓名的动态变量，根据自己的需求设置



        // 写入文件
        FileOutputStream fileOut = new FileOutputStream("dynamic_background_watermark.xlsx");
        workbook.write(fileOut);
        fileOut.close();




    }



    public static ByteArrayOutputStream createWaterMark(String content)
            throws IOException {
        int width = 200;
        int height = 150;
        BufferedImage image = new BufferedImage(width, height,
                BufferedImage.TYPE_INT_RGB);// 获取bufferedImage对象
        String fontType = "微软雅黑";
        int fontStyle = Font.ANSI_CHARSET;
        int fontSize = 20;
        java.awt.Font font = new java.awt.Font(fontType,fontStyle,fontSize);
        Graphics2D g2d = image.createGraphics(); // 获取Graphics2d对象
        image = g2d.getDeviceConfiguration().createCompatibleImage(width,
                height, Transparency.TRANSLUCENT);
        g2d.dispose();
        g2d = image.createGraphics();
        g2d.setColor(new java.awt.Color(0, 0, 0, 20)); // 设置字体颜色和透明度，最后一个参数为透明度
        g2d.setStroke(new BasicStroke(1)); // 设置字体
        g2d.setFont((java.awt.Font) font); // 设置字体类型 加粗 大小
        g2d.rotate(-0.5, (double) image.getWidth() / 2,
                (double) image.getHeight() / 2);// 设置倾斜度
        FontRenderContext context = g2d.getFontRenderContext();
        Rectangle2D bounds = font.getStringBounds(content, context);
        double x = (width - bounds.getWidth()) / 2;
        double y = (height - bounds.getHeight()) / 2;
        double ascent = -bounds.getY();
        double baseY = y + ascent;
        // 写入水印文字原定高度过小，所以累计写水印，增加高度
        g2d.drawString(content, (int) x, (int) baseY);
        // 设置透明度
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER));
        // 释放对象
        g2d.dispose();
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(image, "png", os);
        return os;

    }

}