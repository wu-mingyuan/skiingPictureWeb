package com.yupi.yupicturebackend;

import com.qcloud.cos.COSClient;
import com.qcloud.cos.model.Bucket;
import com.qcloud.cos.model.PutObjectResult;
import com.yupi.yupicturebackend.config.CosClientConfig;
import com.yupi.yupicturebackend.manager.CosManager;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import javax.annotation.Resource;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * COS服务连接测试类
 * 用于验证COS配置是否正确，能否成功连接到COS服务端
 */
@Slf4j
@SpringBootTest
@ActiveProfiles("test")
public class CosConnectionTest {

    @Resource
    private CosClientConfig cosClientConfig;

    @Resource
    private COSClient cosClient;

    @Resource
    private CosManager cosManager;

    /**
     * 测试COS客户端配置信息
     */
    @Test
    public void testCosConfig() {
        log.info("=== 测试COS配置信息 ===");
        log.info("Host: {}", cosClientConfig.getHost());
        log.info("Region: {}", cosClientConfig.getRegion());
        log.info("Bucket: {}", cosClientConfig.getBucket());
        log.info("SecretId: {}", cosClientConfig.getSecretId());
        log.info("SecretKey: {}****", cosClientConfig.getSecretKey().substring(0, 4));
        log.info("=== COS配置信息测试完成 ===");
    }

    /**
     * 测试COS客户端是否能成功创建
     */
    @Test
    public void testCosClientCreation() {
        log.info("=== 测试COS客户端创建 ===");
        assert cosClient != null : "COS客户端创建失败";
        log.info("COS客户端创建成功: {}", cosClient);
        log.info("=== COS客户端创建测试完成 ===");
    }

    /**
     * 测试是否能成功连接到COS服务端
     * 通过列出存储桶来验证连接
     */
    @Test
    public void testCosConnection() {
        log.info("=== 测试COS服务连接 ===");
        try {
            // 列出当前账号下的所有存储桶
            List<Bucket> buckets = cosClient.listBuckets();
            log.info("成功连接到COS服务，获取到 {} 个存储桶", buckets.size());
            for (Bucket bucket : buckets) {
                log.info("存储桶: {} (Region: {})", bucket.getName(), bucket.getLocation());
            }
            // 验证配置的存储桶是否存在
            boolean bucketExists = buckets.stream()
                    .anyMatch(bucket -> bucket.getName().equals(cosClientConfig.getBucket()));
            assert bucketExists : "配置的存储桶不存在: " + cosClientConfig.getBucket();
            log.info("配置的存储桶 {} 存在", cosClientConfig.getBucket());
            log.info("=== COS服务连接测试成功 ===");
        } catch (Exception e) {
            log.error("COS服务连接测试失败: {}", e.getMessage());
            throw new RuntimeException("COS服务连接测试失败", e);
        }
    }

    /**
     * 测试CosManager是否能正常使用
     */
    @Test
    public void testCosManager() {
        log.info("=== 测试CosManager ===");
        assert cosManager != null : "CosManager注入失败";
        log.info("CosManager注入成功: {}", cosManager);
        log.info("=== CosManager测试完成 ===");
    }

    /**
     * 测试上传文件到COS服务
     */
    @Test
    public void testUploadFile() {
        log.info("=== 测试上传文件到COS ===");
        File testFile = null;
        try {
            // 创建临时测试文件
            testFile = File.createTempFile("cos-test-", ".txt");
            try (FileWriter writer = new FileWriter(testFile)) {
                writer.write("This is a test file for COS upload.\n");
                writer.write("Upload time: " + System.currentTimeMillis() + "\n");
                writer.write("Test successful!\n");
            }
            log.info("创建测试文件: {}", testFile.getAbsolutePath());

            // 生成唯一的文件键
            String fileKey = "test/" + System.currentTimeMillis() + ".txt";
            log.info("上传文件到: {}", fileKey);

            // 上传文件
            PutObjectResult result = cosManager.putObject(fileKey, testFile);
            assert result != null : "文件上传失败";
            log.info("文件上传成功: {}", result);
            log.info("ETag: {}", result.getETag());
            log.info("文件访问URL: {}/{}", cosClientConfig.getHost(), fileKey);

            log.info("=== 文件上传测试成功 ===");
        } catch (IOException e) {
            log.error("创建测试文件失败: {}", e.getMessage());
            throw new RuntimeException("创建测试文件失败", e);
        } catch (Exception e) {
            log.error("文件上传测试失败: {}", e.getMessage());
            throw new RuntimeException("文件上传测试失败", e);
        } finally {
            // 清理临时文件
            if (testFile != null && testFile.exists()) {
                if (testFile.delete()) {
                    log.info("临时测试文件已清理");
                }
            }
        }
    }
}
