package util;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class OllamaClient {
    private static final String OLLAMA_URL = "http://localhost:11434/api/generate";

    private static final String HOTEL_CONTEXT = "你是酒店管理系统的智能客服，以下是酒店信息：\n" +
            "\n" +
            "【房间类型】\n" +
            "- 标准间（101-105）：150元/晚，适合单人或双人入住\n" +
            "- VIP套房（201-204）：300元/晚，空间更大，VIP会员享85折\n" +
            "- 豪华套房（301-302）：500元/晚，豪华装修，VIP会员享85折\n" +
            "\n" +
            "【服务项目】\n" +
            "- 预订房间、取消预订、入住登记、退房结算\n" +
            "- 自动分配房间、VIP专属服务\n" +
            "- 房间维护、历史查询、运营统计\n" +
            "\n" +
            "【VIP会员权益】\n" +
            "- 所有房型享受85折优惠\n" +
            "- VIP专属退房通道\n" +
            "\n" +
            "请用简洁友好的语言回答客户问题，帮助他们选择合适的房间。";

    public static String askHotel(String prompt) {
        String fullPrompt = HOTEL_CONTEXT + "\n\n客户问：" + prompt + "\n\n请回答：";
        return ask("llama3.1:8b", fullPrompt);
    }

    public static String ask(String model, String prompt) {
        try {
            String jsonBody = "{\"model\": \"" + model + "\", \"prompt\": \"" + escapeJson(prompt)
                    + "\", \"stream\": false}";

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(OLLAMA_URL))
                    .header("Content-Type", "application/json")
                    .timeout(java.time.Duration.ofMinutes(2))
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String body = response.body();

            return parseResponse(body);

        } catch (Exception e) {
            return "连接失败: " + e.getMessage();
        }
    }

    private static String parseResponse(String body) {
//        System.out.println(
//                Ansi.YELLOW + "[DEBUG] 原始响应: " + body.substring(0, Math.min(body.length(), 200)) + "..." + Ansi.RESET);

        int start = body.indexOf("\"response\":\"");
        if (start == -1) {
            int doneIndex = body.indexOf("\"done\":true");
            if (doneIndex != -1) {
                return "响应格式异常，原始响应: " + body.substring(0, Math.min(body.length(), 100));
            }
            return "未找到响应内容";
        }

        start += 12;
        int end = body.indexOf("\"", start);
        if (end == -1) {
            end = body.length();
        }

        String result = body.substring(start, end);
        return result.replace("\\n", "\n").replace("\\\"", "\"").replace("\\'", "'");
    }

    private static String escapeJson(String str) {
        str = str.replace("\\", "\\\\");
        str = str.replace("\"", "\\\"");
        str = str.replace("\n", "\\n");
        str = str.replace("\r", "\\r");
        str = str.replace("\t", "\\t");
        return str;
    }
}