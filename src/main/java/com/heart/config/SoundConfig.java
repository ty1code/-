package com.heart.config;

import com.google.gson.Gson;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SoundConfig {
    // 地址与鉴权信息
    public static final String hostUrl = "https://tts-api.xfyun.cn/v2/tts";
    // 均到控制台-语音合成页面获取
    public static final String APPID = "6da93241";
    public static final String APISecret = "MjZkMWFjNWJhMWZmZDgzNmUxZjljZWI0";
    public static final String APIKey = "f237cae74d78af65710a437f179f34a9";
    // 合成文本
    public String text;  //"如果此刻你心里有一些沉甸甸的情绪，比如委屈、焦虑，或是说不清楚的低落，都可以慢慢讲给我听";
    // 合成文本编码格式
    public static final String TTE = "UTF8"; // 小语种必须使用UNICODE编码作为值
    // 发音人参数。到控制台-我的应用-语音合成-添加试用或购买发音人，添加后即显示该发音人参数值，若试用未添加的发音人会报错11200
//    public static final String VCN = "x4_yezi";
    public static final String VCN = "aisjiuxu";
    // 合成文件存储地址以及名称
//    public static final String OUTPUT_FILE_PATH = "D:\\IDEA\\code\\heart\\src\\main\\resources" + System.currentTimeMillis() + ".mp3";
//    public static final String OUTPUT_FILE_PATH = "D:\\IDEA\\code\\heart\\src\\main\\" + "sound.mp3";
    public static final String OUTPUT_FILE_PATH = "/root/heartau/" + "sound.mp3";

    // json
    public static final Gson gson = new Gson();
    public static boolean wsCloseFlag = false;
}
