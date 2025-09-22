package com.itzi.mailmcp.Tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

import jakarta.mail.internet.MimeMessage;
import org.springframework.stereotype.Service;

@Service
public class EmailUtil {
    // 注入JavaMailSender接口
    @Autowired
    private JavaMailSender mailSender;

    // 通过value注解得到配置文件中发送者的邮箱
    @Value("${spring.mail.username}")
    private String userName;// 用户发送者

    /**
     * 发送HTML邮件
     *
     * @param email   接收者邮箱
     * @param subject 邮件主题
     * @param content HTML邮件内容
     * @param isHtml 为true表示发送HTML邮件，为false表示发送普通文本邮件
     */
    @Tool(description = "发送邮件")
    public String sendEmail(
            @ToolParam(description = "接收者邮箱") String email,
            @ToolParam(description = "邮件主题") String subject,
            @ToolParam(description = "邮件内容") String content,
            @ToolParam(description = "是否为HTML邮件") Boolean isHtml) {
        try {
            // 创建MimeMessage
            MimeMessage message = mailSender.createMimeMessage();
            // 创建MimeMessageHelper
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            // 设置发件人
            helper.setFrom(userName);
            // 设置收件人
            helper.setTo(email);
            // 设置邮件主题
            helper.setSubject(subject);
            // 设置邮件内容，第二个参数true表示是HTML内容
            helper.setText(content, isHtml);
            // 发送邮件
            mailSender.send(message);
            return "HTML邮件发送成功";
        } catch (Exception e) {
            return "HTML邮件发送失败：" + e.getMessage();
        }
    }
}
