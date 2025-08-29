//package com.heart.service;
//
//import com.google.gson.Gson;
//import okhttp3.HttpUrl;
//import org.java_websocket.WebSocket;
//import org.java_websocket.client.WebSocketClient;
//import org.java_websocket.handshake.ServerHandshake;
//import org.springframework.stereotype.Service;
//
//import javax.crypto.Mac;
//import javax.crypto.spec.SecretKeySpec;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.io.OutputStream;
//import java.net.URI;
//import java.net.URL;
//import java.nio.charset.StandardCharsets;
//import java.text.SimpleDateFormat;
//import java.util.*;
//
//@Service
//public class XunfeiService {
//    // 地址与鉴权信息
//    public static final String hostUrl = "https://tts-api.xfyun.cn/v2/tts";
//    // 均到控制台-语音合成页面获取
//    public static final String APPID = "";
//    public static final String APISecret = "";
//    public static final String APIKey = "";
//    // 合成文本
//    public static String TEXT ;//= "如果此刻你心里有一些沉甸甸的情绪，比如委屈、焦虑，或是说不清楚的低落，都可以慢慢讲给我听";
//    // 合成文本编码格式
//    public static final String TTE = "UTF8"; // 小语种必须使用UNICODE编码作为值
//    // 发音人参数。到控制台-我的应用-语音合成-添加试用或购买发音人，添加后即显示该发音人参数值，若试用未添加的发音人会报错11200
//    public static final String VCN = "x4_yezi";
//    // 合成文件存储地址以及名称
//    public static final String OUTPUT_FILE_PATH = "/root/heartau/" + "sound.mp3";
//    // json
//    public static final Gson gson = new Gson();
//    public static boolean wsCloseFlag = false;
//
//    public void Tts(String text) throws Exception {
//        this.TEXT=text;
//        String wsUrl = getAuthUrl(hostUrl, APIKey, APISecret).replace("https://", "wss://");
//        OutputStream outputStream = new FileOutputStream(OUTPUT_FILE_PATH);
//        websocketWork(wsUrl, outputStream);
//    }
//
//    // Websocket方法
//    public static void websocketWork(String wsUrl, OutputStream outputStream) {
//        try {
//            URI uri = new URI(wsUrl);
//            WebSocketClient webSocketClient = new WebSocketClient(uri) {
//                @Override
//                public void onOpen(ServerHandshake serverHandshake) {
//                    System.out.println("ws建立连接成功...");
//                }
//
//                @Override
//                public void onMessage(String text) {
//                    //System.out.println(text);//打印响应参数到控制台
//                    JsonParse myJsonParse = gson.fromJson(text, JsonParse.class);
//                    if (myJsonParse.code != 0) {
//                        System.out.println("发生错误，错误码为：" + myJsonParse.code);
//                        System.out.println("本次请求的sid为：" + myJsonParse.sid);
//                    }
//                    if (myJsonParse.data != null) {
//                        try {
//                            byte[] textBase64Decode = Base64.getDecoder().decode(myJsonParse.data.audio);
//                            outputStream.write(textBase64Decode);
//                            outputStream.flush();
//                        } catch (Exception e) {
//                            e.printStackTrace();
//                        }
//                        if (myJsonParse.data.status == 2) {
//                            try {
//                                outputStream.close();
//                            } catch (IOException e) {
//                                e.printStackTrace();
//                            }
//                            System.out.println("本次请求的sid==>" + myJsonParse.sid);
//                            System.out.println("合成成功，文件保存路径为==>" + OUTPUT_FILE_PATH);
//                            // 可以关闭连接，释放资源
//                            wsCloseFlag = true;
//                        }
//                    }
//                }
//
//                @Override
//                public void onClose(int i, String s, boolean b) {
//                    System.out.println("ws链接已关闭，本次请求完成...");
//                }
//
//                @Override
//                public void onError(Exception e) {
//                    System.out.println("发生错误 " + e.getMessage());
//                }
//            };
//            // 建立连接
//            webSocketClient.connect();
//            while (!webSocketClient.getReadyState().equals(WebSocket.READYSTATE.OPEN)) {
//                //System.out.println("正在连接...");
//                Thread.sleep(100);
//            }
//            MyThread webSocketThread = new MyThread(webSocketClient);
//            webSocketThread.start();
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
//    }
//
//    // 线程来发送音频与参数
//    static class MyThread extends Thread {
//        WebSocketClient webSocketClient;
//
//        public MyThread(WebSocketClient webSocketClient) {
//            this.webSocketClient = webSocketClient;
//        }
//
//        public void run() {
//            String requestJson;//请求参数json串
//            try {
//                requestJson = "{\n" +
//                        "  \"common\": {\n" +
//                        "    \"app_id\": \"" + APPID + "\"\n" +
//                        "  },\n" +
//                        "  \"business\": {\n" +
//                        "    \"aue\": \"lame\",\n" +
//                        "    \"tte\": \"" + TTE + "\",\n" +
//                        "    \"ent\": \"intp65\",\n" +
//                        "    \"vcn\": \"" + VCN + "\",\n" +
//                        "    \"pitch\": 50,\n" +
//                        "    \"speed\": 50\n" +
//                        "  },\n" +
//                        "  \"data\": {\n" +
//                        "    \"status\": 2,\n" +
//                        "    \"text\": \"" + Base64.getEncoder().encodeToString(TEXT.getBytes(StandardCharsets.UTF_8)) + "\"\n" +
//                        //"    \"text\": \"" + Base64.getEncoder().encodeToString(TEXT.getBytes("UTF-16LE")) + "\"\n" +
//                        "  }\n" +
//                        "}";
//                webSocketClient.send(requestJson);
//                // 等待服务端返回完毕后关闭
//                while (!wsCloseFlag) {
//                    Thread.sleep(200);
//                }
//                webSocketClient.close();
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    // 鉴权方法
//    public static String getAuthUrl(String hostUrl, String apiKey, String apiSecret) throws Exception {
//        URL url = new URL(hostUrl);
//        // 时间
//        SimpleDateFormat format = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
//        format.setTimeZone(TimeZone.getTimeZone("GMT"));
//        String date = format.format(new Date());
//        // 拼接
//        String preStr = "host: " + url.getHost() + "\n" +
//                "date: " + date + "\n" +
//                "GET " + url.getPath() + " HTTP/1.1";
//        //System.out.println(preStr);
//        // SHA256加密
//        Mac mac = Mac.getInstance("hmacsha256");
//        SecretKeySpec spec = new SecretKeySpec(apiSecret.getBytes(StandardCharsets.UTF_8), "hmacsha256");
//        mac.init(spec);
//        byte[] hexDigits = mac.doFinal(preStr.getBytes(StandardCharsets.UTF_8));
//        // Base64加密
//        String sha = Base64.getEncoder().encodeToString(hexDigits);
//        // 拼接
//        String authorization = java.lang.String.format("api_key=\"%s\", algorithm=\"%s\", headers=\"%s\", signature=\"%s\"", apiKey, "hmac-sha256", "host date request-line", sha);
//        // 拼接地址
//        HttpUrl httpUrl = Objects.requireNonNull(HttpUrl.parse("https://" + url.getHost() + url.getPath())).newBuilder().//
//                addQueryParameter("authorization", Base64.getEncoder().encodeToString(authorization.getBytes(StandardCharsets.UTF_8))).//
//                addQueryParameter("date", date).//
//                addQueryParameter("host", url.getHost()).//
//                build();
//
//        return httpUrl.toString();
//    }
//
//    //返回的json结果拆解
//    class JsonParse {
//        int code;
//        String sid;
//        Data data;
//    }
//
//    class Data {
//        int status;
//        String audio;
//    }
//}




package com.heart.service.impl;

import com.google.gson.Gson;
import okhttp3.HttpUrl;
import org.java_websocket.WebSocket;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class XunfeiService {
    // 地址与鉴权信息
    public final String hostUrl = "https://tts-api.xfyun.cn/v2/tts";
    // 均到控制台-语音合成页面获取
    public final String APPID = "6da93241";
    public final String APISecret = "MjZkMWFjNWJhMWZmZDgzNmUxZjljZWI0";
    public final String APIKey = "f237cae74d78af65710a437f179f34a9";
    // 合成文本
    public String TEXT ;//= "如果此刻你心里有一些沉甸甸的情绪，比如委屈、焦虑，或是说不清楚的低落，都可以慢慢讲给我听";
    // 合成文本编码格式
    public final String TTE = "UTF8"; // 小语种必须使用UNICODE编码作为值
    // 发音人参数。到控制台-我的应用-语音合成-添加试用或购买发音人，添加后即显示该发音人参数值，若试用未添加的发音人会报错11200
    public final String VCN = "x4_yezi";
    // 合成文件存储地址以及名称
    public final String OUTPUT_FILE_PATH = "/root/heartau/" + "sound.mp3";
    //public final String OUTPUT_FILE_PATH = "D:\\IDEA\\code\\heart\\src\\main\\" + "sound.mp3";
    // json
    public final Gson gson = new Gson();
    public boolean wsCloseFlag = false;

    public void Tts(String text) throws Exception {
        this.TEXT=text;
        this.wsCloseFlag=false;
        String wsUrl = getAuthUrl(hostUrl, APIKey, APISecret).replace("https://", "wss://");
        OutputStream outputStream = new FileOutputStream(OUTPUT_FILE_PATH);
        websocketWork(wsUrl, outputStream);
    }

    // Websocket方法
    public void websocketWork(String wsUrl, OutputStream outputStream) {
        try {
            URI uri = new URI(wsUrl);
            WebSocketClient webSocketClient = new WebSocketClient(uri) {
                @Override
                public void onOpen(ServerHandshake serverHandshake) {
                    System.out.println("ws建立连接成功...");
                }

                @Override
                public void onMessage(String text) {
                    //System.out.println(text);//打印响应参数到控制台
                    JsonParse myJsonParse = gson.fromJson(text, JsonParse.class);
                    if (myJsonParse.code != 0) {
                        System.out.println("发生错误，错误码为：" + myJsonParse.code);
                        System.out.println("本次请求的sid为：" + myJsonParse.sid);
                    }
                    if (myJsonParse.data != null) {
                        try {
                            byte[] textBase64Decode = Base64.getDecoder().decode(myJsonParse.data.audio);
                            outputStream.write(textBase64Decode);
                            outputStream.flush();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (myJsonParse.data.status == 2) {
                            try {
                                outputStream.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            System.out.println("本次请求的sid==>" + myJsonParse.sid);
                            System.out.println("合成成功，文件保存路径为==>" + OUTPUT_FILE_PATH);
                            // 可以关闭连接，释放资源
                            wsCloseFlag = true;
                        }
                    }
                }


                @Override
                public void onClose(int i, String s, boolean b) {
                    System.out.println("ws链接已关闭，本次请求完成...");
                }

                @Override
                public void onError(Exception e) {
                    System.out.println("发生错误 " + e.getMessage());
                }
            };
            // 建立连接
            webSocketClient.connect();
            while (!webSocketClient.getReadyState().equals(WebSocket.READYSTATE.OPEN)) {
                //System.out.println("正在连接...");
                Thread.sleep(100);
            }
            MyThread webSocketThread = new MyThread(webSocketClient);
            webSocketThread.start();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 线程来发送音频与参数
    class MyThread extends Thread {
        WebSocketClient webSocketClient;

        public MyThread(WebSocketClient webSocketClient) {
            this.webSocketClient = webSocketClient;
        }

        public void run() {
            String requestJson;//请求参数json串
            try {
                requestJson = "{\n" +
                        "  \"common\": {\n" +
                        "    \"app_id\": \"" + APPID + "\"\n" +
                        "  },\n" +
                        "  \"business\": {\n" +
                        "    \"aue\": \"lame\",\n" +
                        "    \"tte\": \"" + TTE + "\",\n" +
                        "    \"ent\": \"intp65\",\n" +
                        "    \"vcn\": \"" + VCN + "\",\n" +
                        "    \"pitch\": 50,\n" +
                        "    \"speed\": 50\n" +
                        "  },\n" +
                        "  \"data\": {\n" +
                        "    \"status\": 2,\n" +
                        "    \"text\": \"" + Base64.getEncoder().encodeToString(TEXT.getBytes(StandardCharsets.UTF_8)) + "\"\n" +
                        //"    \"text\": \"" + Base64.getEncoder().encodeToString(TEXT.getBytes("UTF-16LE")) + "\"\n" +
                        "  }\n" +
                        "}";
                webSocketClient.send(requestJson);
                // 等待服务端返回完毕后关闭
                while (!wsCloseFlag) {
                    Thread.sleep(200);
                }
                webSocketClient.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // 鉴权方法
    public static String getAuthUrl(String hostUrl, String apiKey, String apiSecret) throws Exception {
        URL url = new URL(hostUrl);
        // 时间
        SimpleDateFormat format = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("GMT"));
        String date = format.format(new Date());
        // 拼接
        String preStr = "host: " + url.getHost() + "\n" +
                "date: " + date + "\n" +
                "GET " + url.getPath() + " HTTP/1.1";
        //System.out.println(preStr);
        // SHA256加密
        Mac mac = Mac.getInstance("hmacsha256");
        SecretKeySpec spec = new SecretKeySpec(apiSecret.getBytes(StandardCharsets.UTF_8), "hmacsha256");
        mac.init(spec);
        byte[] hexDigits = mac.doFinal(preStr.getBytes(StandardCharsets.UTF_8));
        // Base64加密
        String sha = Base64.getEncoder().encodeToString(hexDigits);
        // 拼接
        String authorization = java.lang.String.format("api_key=\"%s\", algorithm=\"%s\", headers=\"%s\", signature=\"%s\"", apiKey, "hmac-sha256", "host date request-line", sha);
        // 拼接地址
        HttpUrl httpUrl = Objects.requireNonNull(HttpUrl.parse("https://" + url.getHost() + url.getPath())).newBuilder().//
                addQueryParameter("authorization", Base64.getEncoder().encodeToString(authorization.getBytes(StandardCharsets.UTF_8))).//
                addQueryParameter("date", date).//
                addQueryParameter("host", url.getHost()).//
                build();

        return httpUrl.toString();
    }

    //返回的json结果拆解
    class JsonParse {
        int code;
        String sid;
        Data data;
    }

    class Data {
        int status;
        String audio;
    }
}


