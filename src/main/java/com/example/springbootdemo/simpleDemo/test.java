package com.example.springbootdemo.simpleDemo;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.io.StringWriter;

/**
 * @author 25619
 * @date 2025/4/19 08:25:01
 * @Description:
 */
public class test {

        public static void main(String[] args) {
            try {
                DocumentBuilderFactory documentFactory = DocumentBuilderFactory.newInstance();
                DocumentBuilder documentBuilder = documentFactory.newDocumentBuilder();
                Document document = documentBuilder.newDocument();
                document.setXmlVersion(String.valueOf(1.1));//xml声明修改版本
                document.setXmlStandalone(true);

                // 创建根元素
                Element root = document.createElement("Roots");
                document.appendChild(root);

                // 创建子元素并添加到根元素
                Element head = document.createElement("head");
                root.appendChild(head);
                Element title = document.createElement("title");
                title.appendChild(document.createTextNode("Java Basics"));
                head.appendChild(title);
                Element author = document.createElement("author");
                author.appendChild(document.createTextNode("John Doe"));
                head.appendChild(author);
                Element body=document.createElement("body");
                root.appendChild(body);
                Element h1=document.createElement("h1");
                h1.appendChild(document.createTextNode("sade"));
                body.appendChild(h1);
                Element h2 =document.createElement("h2");
                h2.appendChild(document.createTextNode("sala"));
                body.appendChild(h2);

                // 写入文件
                TransformerFactory transformerFactory = TransformerFactory.newInstance();
                Transformer transformer = transformerFactory.newTransformer();
                DOMSource domSource = new DOMSource(document);
                StreamResult streamResult = new StreamResult(new StringWriter());
                transformer.setOutputProperty("encoding", "GBK"); // 设置编码为输出的一部分。
                transformer.setOutputProperty(OutputKeys.INDENT, "yes"); // 设置缩进，使 XML 更易读
                transformer.transform(domSource, streamResult);
                System.out.println(streamResult.getWriter().toString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }


}


