package com.secondhand.util;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import javax.servlet.http.Part;

/** 图片上传工具：校验格式与大小，生成唯一文件名 */
public class UploadUtil {
    public static final long MAX_SIZE = 2 * 1024 * 1024;  // 2MB

    /** 校验并生成保存文件名，不合格抛 IllegalArgumentException */
    public static String checkAndName(Part part) {
        if (part == null || part.getSize() == 0) return "";
        if (part.getSize() > MAX_SIZE) throw new IllegalArgumentException("图片大小不能超过2MB");
        String submitted = part.getSubmittedFileName();
        if (submitted == null || submitted.trim().isEmpty()) return "";
        String ext = submitted.substring(submitted.lastIndexOf('.')).toLowerCase();
        if (!ext.equals(".jpg") && !ext.equals(".jpeg") && !ext.equals(".png")
                && !ext.equals(".gif") && !ext.equals(".bmp")) {
            throw new IllegalArgumentException("图片格式不支持，仅支持 jpg/png/gif/bmp");
        }
        String name = new SimpleDateFormat("yyyyMMdd").format(new Date())
                    + "_" + UUID.randomUUID().toString().substring(0, 8) + ext;
        return name;
    }
}
