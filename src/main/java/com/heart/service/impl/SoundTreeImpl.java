package com.heart.service.impl;

import com.heart.service.SoundTree;
import com.heart.util.Result;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class SoundTreeImpl implements SoundTree {

    @Override
    public void createUserDir(int userid) {
        String path="/root/heartau/soundTree/user"+userid;
        Path dirPath = Paths.get(path);
        try {
            // 检查目录是否存在，如果不存在则创建
            if (!Files.exists(dirPath)) {
                Files.createDirectory(dirPath);
                System.out.println("目录创建成功：" + dirPath);
            } else {
                System.out.println("目录已存在，无需重复创建：" + dirPath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }



    }


}
