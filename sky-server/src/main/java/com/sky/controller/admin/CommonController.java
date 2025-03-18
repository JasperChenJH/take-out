package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.utils.AliOssUtil;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.channels.MulticastChannel;
import java.util.UUID;

/**
 * 同用接口
 */
@RestController
@RequestMapping("/admin/common")
@Slf4j
@Api(tags = "通用接口")
public class CommonController {
    @Autowired
    private AliOssUtil aliOssUtil;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        log.info("文件上传{}",file);
        //获取原始文件名名称
        String originalFileName = file.getOriginalFilename();
        //截取原始文件名的后缀
        String extension = originalFileName.substring(originalFileName.lastIndexOf("."));
        //构建文件名称
        String objectName = UUID.randomUUID().toString()+extension;
        //文件请求路径
        String filePath = aliOssUtil.upload(file.getBytes(),objectName);

        return Result.success(filePath);
    }
}
