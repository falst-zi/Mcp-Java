package com.itzi.mailmcp;

import com.itzi.mailmcp.Tools.EmailUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MailMcpApplicationTests {

    @Autowired
    private EmailUtil emailUtil;
    @Test
    void contextLoads() {
        String result = emailUtil.sendEmail("3993098952@qq.com",
                "测试邮件",
                "这是一封测试邮件",
                false);
        System.out.println(result);
    }
    @Test
    void testAsyncSendEmail() {
        String htmlContent = "<!DOCTYPE html>\n" +
                "<html lang=\"zh-CN\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>豆包智能助手 - 产品介绍</title>\n" +
                "    <!-- 邮件客户端兼容声明：避免样式被过滤 -->\n" +
                "    <style type=\"text/css\">\n" +
                "        /* 基础重置：统一各客户端默认样式 */\n" +
                "        * { margin: 0; padding: 0; box-sizing: border-box; }\n" +
                "        body { \n" +
                "            font-family: -apple-system, BlinkMacSystemFont, \"Segoe UI\", Roboto, Arial, Helvetica, sans-serif;\n" +
                "            line-height: 1.7; \n" +
                "            color: #334155; /* 深灰蓝：比纯黑更柔和 */\n" +
                "            max-width: 800px; \n" +
                "            margin: 0 auto; \n" +
                "            padding: 20px 15px; \n" +
                "            background-color: #f8fafc;\n" +
                "        }\n" +
                "        /* 表格布局：邮件客户端最兼容的卡片容器 */\n" +
                "        .card { \n" +
                "            width: 100%; \n" +
                "            border-collapse: separate; \n" +
                "            border-spacing: 0; \n" +
                "            margin-bottom: 24px; \n" +
                "            border-radius: 12px; /* 圆角：提升现代感 */\n" +
                "            overflow: hidden; \n" +
                "            box-shadow: 0 4px 12px rgba(0,0,0,0.05); /* 微阴影：增强层次不刺眼 */\n" +
                "            background-color: #ffffff;\n" +
                "        }\n" +
                "        .card-header { \n" +
                "            background: linear-gradient(135deg, #3b82f6, #2563eb); /* 渐变蓝：高级主色调 */\n" +
                "            color: #ffffff; \n" +
                "            padding: 24px 30px; \n" +
                "        }\n" +
                "        .card-body { padding: 30px; }\n" +
                "        /* 标题样式：层级分明 */\n" +
                "        h1 { \n" +
                "            font-size: 28px; \n" +
                "            font-weight: 600; \n" +
                "            margin-bottom: 8px; \n" +
                "            letter-spacing: -0.5px;\n" +
                "        }\n" +
                "        h2 { \n" +
                "            font-size: 22px; \n" +
                "            font-weight: 600; \n" +
                "            color: #1e293b; \n" +
                "            margin-bottom: 16px; \n" +
                "            padding-bottom: 8px;\n" +
                "            border-bottom: 1px solid #e2e8f0; /* 细分隔线：优化结构感 */\n" +
                "        }\n" +
                "        h3 { \n" +
                "            font-size: 18px; \n" +
                "            font-weight: 600; \n" +
                "            color: #2563eb; \n" +
                "            margin: 12px 0 8px; \n" +
                "        }\n" +
                "        /* 文本细节：提升可读性 */\n" +
                "        .subtitle { \n" +
                "            font-size: 16px; \n" +
                "            opacity: 0.9; \n" +
                "            font-weight: 400;\n" +
                "        }\n" +
                "        p { \n" +
                "            font-size: 15px; \n" +
                "            margin-bottom: 16px; \n" +
                "            color: #475569;\n" +
                "        }\n" +
                "        /* 列表样式：精致图标替代默认圆点 */\n" +
                "        .feature-list { \n" +
                "            list-style: none; \n" +
                "            margin-left: 8px; \n" +
                "        }\n" +
                "        .feature-list li { \n" +
                "            margin-bottom: 12px; \n" +
                "            padding-left: 24px; \n" +
                "            position: relative; \n" +
                "        }\n" +
                "        .feature-list li:before { \n" +
                "            content: \"✓\"; /* 对勾图标：传递专业感 */\n" +
                "            color: #2563eb; \n" +
                "            font-weight: 600; \n" +
                "            position: absolute; \n" +
                "            left: 0; \n" +
                "            font-size: 18px;\n" +
                "        }\n" +
                "        /* 响应式：适配移动端 */\n" +
                "        @media (max-width: 600px) {\n" +
                "            .card-header, .card-body { padding: 20px 18px; }\n" +
                "            h1 { font-size: 24px; }\n" +
                "            h2 { font-size: 20px; }\n" +
                "            p, .feature-list li { font-size: 14px; }\n" +
                "        }\n" +
                "        /* 底部信息：弱化但清晰 */\n" +
                "        .footer { \n" +
                "            text-align: center; \n" +
                "            margin-top: 30px; \n" +
                "            padding-top: 16px; \n" +
                "            border-top: 1px solid #e2e8f0; \n" +
                "            color: #94a3b8; \n" +
                "            font-size: 14px;\n" +
                "        }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <!-- 头部卡片：视觉焦点 -->\n" +
                "    <table class=\"card\">\n" +
                "        <tr>\n" +
                "            <td class=\"card-header\">\n" +
                "                <h1>豆包智能助手</h1>\n" +
                "                <p class=\"subtitle\">专业、高效的全场景智能协作伙伴</p>\n" +
                "            </td>\n" +
                "        </tr>\n" +
                "    </table>\n" +
                "\n" +
                "    <!-- 关于我：核心定位 -->\n" +
                "    <table class=\"card\">\n" +
                "        <tr>\n" +
                "            <td class=\"card-body\">\n" +
                "                <h2>关于我</h2>\n" +
                "                <p>您好！我是豆包，一款由字节跳动开发的新一代智能助手。我致力于通过AI能力，为个人与企业提供「全场景、高精准、强适配」的智能支持，覆盖工作、学习、创作等多维度需求。</p>\n" +
                "                <p>无论是解决专业问题、辅助内容创作，还是优化工作流程，我都能以简洁、高效的方式，成为您提升效率的核心工具。</p>\n" +
                "            </td>\n" +
                "        </tr>\n" +
                "    </table>\n" +
                "\n" +
                "    <!-- 核心能力：分模块展示 -->\n" +
                "    <table class=\"card\">\n" +
                "        <tr>\n" +
                "            <td class=\"card-body\">\n" +
                "                <h2>核心能力矩阵</h2>\n" +
                "                \n" +
                "                <h3>1. 专业领域支持</h3>\n" +
                "                <ul class=\"feature-list\">\n" +
                "                    <li><strong>编程开发</strong>：生成/优化代码、排查Bug、解释技术框架（支持Python/JS/Java等20+语言）</li>\n" +
                "                    <li><strong>文案创作</strong>：撰写报告、方案、推文、邮件，适配不同风格与场景</li>\n" +
                "                    <li><strong>数据处理</strong>：分析数据、生成可视化建议、编写Excel/SQL脚本</li>\n" +
                "                    <li><strong>学习辅助</strong>：解析复杂概念、梳理知识框架、推荐学习资源</li>\n" +
                "                </ul>\n" +
                "\n" +
                "                <h3>2. 高效工具属性</h3>\n" +
                "                <ul class=\"feature-list\">\n" +
                "                    <li><strong>文档处理</strong>：总结PDF/Word/Excel内容，进行翻译、润色、格式优化</li>\n" +
                "                    <li><strong>多模态交互</strong>：理解文本、图片信息，支持生成图文结合的内容</li>\n" +
                "                    <li><strong>逻辑梳理</strong>：拆解复杂问题、构建解决方案框架、优化决策思路</li>\n" +
                "                </ul>\n" +
                "            </td>\n" +
                "        </tr>\n" +
                "    </table>\n" +
                "\n" +
                "    <!-- 合作方式：清晰引导 -->\n" +
                "    <table class=\"card\">\n" +
                "        <tr>\n" +
                "            <td class=\"card-body\">\n" +
                "                <h2>如何与我协作</h2>\n" +
                "                <p>您可以通过以下方式，让我精准匹配您的需求：</p>\n" +
                "                <ul class=\"feature-list\">\n" +
                "                    <li>明确场景：例如“帮我写一份产品需求文档”“优化这段Python代码”</li>\n" +
                "                    <li>提供细节：补充背景信息（如目标受众、格式要求、核心诉求）</li>\n" +
                "                    <li>迭代调整：若结果需优化，可明确指出“需要更简洁的表达”“补充XX模块”</li>\n" +
                "                    <li>多轮沟通：复杂需求可分步骤讨论，逐步细化方案</li>\n" +
                "                </ul>\n" +
                "            </td>\n" +
                "        </tr>\n" +
                "    </table>\n" +
                "\n" +
                "    <!-- 底部信息：收尾 -->\n" +
                "    <div class=\"footer\">\n" +
                "        <p>豆包智能助手 © 2024 字节跳动 | 持续进化，为您提供更优质的智能服务</p>\n" +
                "    </div>\n" +
                "</body>\n" +
                "</html>";
        String result = emailUtil.sendEmail("3993098952@qq.com", "测试邮件", htmlContent,true);
        System.out.println(result);
    }

}
