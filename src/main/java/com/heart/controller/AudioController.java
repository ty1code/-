package com.heart.controller;

import com.heart.service.impl.FileOut;
import com.heart.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
//import static com.heart.service.SoundService.getAuthUrl;
//import static com.heart.service.SoundService.websocketWork;

@RestController
@CrossOrigin
public class AudioController {

    @Autowired
    private FileOut fileOut;

    /**
     * 向前端发MP3
     * @param fileName
     * @return
     * http://47.108.52.221:8086/audio/sound 服务器存的MP3文件名就叫sound
     */
    @GetMapping("/audio/{fileName}")
    public ResponseEntity<Resource> getAudioFile(@PathVariable String fileName) {
        // 确定MP3文件的路径
        File file = new File("/root/heartau/" + fileName + ".mp3");
        //File file = new File("D:\\IDEA\\code\\heart\\src\\main\\" + fileName + ".mp3");
        Resource resource = new FileSystemResource(file);

        // 检查文件是否存在
        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        // 设置HTTP响应头
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=" + fileName + ".mp3");

        // 返回文件
        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.parseMediaType("audio/mpeg"))
                .body(resource);
    }


//    /**
//     * 讯飞语音
//     * @return
//     */
//    @PostMapping("/xunSound")
//    public void Tts(@RequestParam String text) throws Exception {
//        SoundConfig.text=text;
//        String wsUrl = getAuthUrl(hostUrl, APIKey, APISecret).replace("https://", "wss://");
//        OutputStream outputStream = new FileOutputStream(OUTPUT_FILE_PATH);
//        websocketWork(wsUrl, outputStream);
//    }


    @GetMapping("/fileout")
    public Result fileOut(){
        try{
            fileOut.shutFile();
        }catch (Exception e){
            return Result.success();
        }
            return Result.error("500","文件不存在，无需删除");
    }


}
