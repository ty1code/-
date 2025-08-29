package com.heart.service.impl;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class FileOut {

    public void shutFile(){
        String filePath = "/root/heartau/sound.mp3";
        //String filePath = "D:\\IDEA\\code\\heart\\src\\main\\sound.mp3";
        Path path = Paths.get(filePath);

        try {
            // 尝试删除文件，如果不存在则忽略
            boolean deleted = Files.deleteIfExists(path);
            if (deleted) {
                System.out.println("文件删除成功！");
            } else {
                System.out.println("文件不存在，无需删除。");
            }
        } catch (IOException e) {
            System.err.println("删除文件时发生错误: " + e.getMessage());
        }
    }
}
