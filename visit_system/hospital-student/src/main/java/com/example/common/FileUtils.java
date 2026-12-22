package com.example.common;

import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson.JSONObject;
import com.example.dto.imageRescourceDto.ImageUploadResultDto;
import com.example.exception.BizAssertUtils;
import com.qiniu.common.Zone;
import com.qiniu.http.Response;
import com.qiniu.storage.Configuration;
import com.qiniu.storage.UploadManager;
import com.qiniu.util.Auth;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
public class FileUtils {

    @Autowired
    SnowflakeUtils snowflake;

    @Value("${qiniuAK}")
    private String AK;
    @Value("${qiniuSk}")
    private String SK;
    // 要上传的空间
    @Value("${qiniubucketname}")
    private String IMAGE_PATH;

    //文件磁盘路径
    @Value("${files.upload.path}")
    private String FILE_UPLOAD_PATH;
//    private String FILE_UPLOAD_PATH = "d:/tmp/img/";

    // 图片允许的后缀扩展名
    public static String[] IMAGE_FILE_EXTD = new String[]{"png", "bmp", "jpg", "jpeg", "pdf"};

    // 测试域名，只有30天有效期
    private static String QINIU_IMAGE_DOMAIN = "http://img.ostomy.top/";

    // 简单上传，使用默认策略，只需要设置上传的空间名就可以了
    public String getUpToken() {
        // 密钥配置
        Auth auth = Auth.create(AK, SK);
        return auth.uploadToken(IMAGE_PATH);
    }

    /*public List<ImageUploadResultDto> upLoad(MultipartFile[] file, ImagePathEnum pathEnum) {
        List<ImageUploadResultDto> resultList = new ArrayList<>();
        try {
            // 构造一个带指定Zone对象的配置类,不同的七云牛存储区域调用不同的zone
            Configuration cfg = new Configuration(Zone.zoneNa0());
            UploadManager uploadManager = new UploadManager(cfg);
            for (MultipartFile multipartFile : file) {
                int dotPos = multipartFile.getOriginalFilename().lastIndexOf(".");
                if (dotPos >= 0) {
                    String fileExt = multipartFile.getOriginalFilename().substring(dotPos + 1).toLowerCase();
                    BizAssertUtils.isTrue(FileUtil.isFileAllowed(fileExt), "文件后缀不合法");
                    String fileName = UUID.randomUUID().toString().replaceAll("-", "") + "." + fileExt;
                    // 调用put方法上传
                    Response res = uploadManager.put(multipartFile.getBytes(), pathEnum + "/" + fileName, getUpToken());
                    // 打印返回的信息
                    if (res.isOK() && res.isJson()) {
                        // 返回这张存储照片的地址
                        String key = QINIU_IMAGE_DOMAIN + JSONObject.parseObject(res.bodyString()).get("key");
                        Long fileId = snowflake.snowflakeId();
                        ImageUploadResultDto image = new ImageUploadResultDto(key, fileId);
                        resultList.add(image);
                    }
                }
            }
            return resultList;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }*/

    public List<ImageUploadResultDto> upLoad(MultipartFile[] file, ImagePathEnum pathEnum) {
        List<ImageUploadResultDto> resultList = new ArrayList<>();
        File uploadFile = null;
        try {
            File uploadParentFile = new File(FILE_UPLOAD_PATH);
            if(!uploadParentFile.exists()) {
                uploadParentFile.mkdirs();
            }
            for (MultipartFile multipartFile : file) {
                //获取文件原始名称
                String originalFilename = multipartFile.getOriginalFilename();
                //获取文件的类型
                String type = FileUtil.extName(originalFilename).toLowerCase();
                //获取文件大小
                long size = multipartFile.getSize();

                int dotPos = originalFilename.lastIndexOf(".");
                if (dotPos >= 0) {
//                    BizAssertUtils.isTrue(FileUtils.isFileAllowed(type), "文件后缀不合法");
                    String fileName = UUID.randomUUID().toString().toLowerCase().replaceAll("-", "") + "." + type;
                    uploadFile = new File(FILE_UPLOAD_PATH + "/" + fileName);
                    multipartFile.transferTo(uploadFile);

                    Long fileId = snowflake.snowflakeId();
                    ImageUploadResultDto image = new ImageUploadResultDto("upload/"+fileName, fileId);
                    resultList.add(image);
                }
            }
            return resultList;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /*public ImageUploadResultDto upLoadQrCode(byte[] file,String fileName) {
        try {
            // 构造一个带指定Zone对象的配置类,不同的七云牛存储区域调用不同的zone
            Configuration cfg = new Configuration(Zone.zoneNa0());
            UploadManager uploadManager = new UploadManager(cfg);
            // 调用put方法上传
            Response res = uploadManager.put(file, fileName, getUpToken());
            // 打印返回的信息
            // 返回这张存储照片的地址
            String key = QINIU_IMAGE_DOMAIN + JSONObject.parseObject(res.bodyString()).get("key");
            Long fileId = snowflake.snowflakeId();
            ImageUploadResultDto image = new ImageUploadResultDto(key, fileId);
            return image;
        } catch (Exception e ) {
            e.printStackTrace();
        }
        return null;
    }*/

    public ImageUploadResultDto upLoadQrCode(byte[] file,String fileName) {
        try {
            File uploadParentFile = new File(FILE_UPLOAD_PATH);
            if(!uploadParentFile.exists()) {
                uploadParentFile.mkdirs();
            }

            String type = FileUtil.extName(fileName).toLowerCase();
            BizAssertUtils.isTrue(FileUtils.isFileAllowed(type), "文件后缀不合法");
            File uploadFile = new File(FILE_UPLOAD_PATH + "/" + fileName);
            FileUtil.writeBytes(file, uploadFile);

            Long fileId = snowflake.snowflakeId();
            ImageUploadResultDto image = new ImageUploadResultDto("upload/"+fileName, fileId);
            return image;
        } catch (Exception e ) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean isFileAllowed(String fileName) {
        for (String ext : IMAGE_FILE_EXTD) {
            if (ext.equals(fileName)) {
                return true;
            }
        }
        return false;
    }

}
