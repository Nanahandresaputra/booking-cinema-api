package com.bookingcinema.api.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.List;

import javax.imageio.ImageIO;

import org.apache.tika.Tika;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.bookingcinema.api.dto.external.CloudfareR2PropertiesDto;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;

import java.awt.image.BufferedImage;

@Component
public class R2StorageTools {

    private final Tika tika;
    private final S3Client s3Client;
    private final CloudfareR2PropertiesDto cloudfareR2Properties;

    public R2StorageTools(Tika tika, S3Client s3Client, CloudfareR2PropertiesDto cloudfareR2Properties) {
        this.tika = tika;
        this.s3Client = s3Client;
        this.cloudfareR2Properties = cloudfareR2Properties;
    }

    public String uploadImageToR2(MultipartFile file, String folderTarget, String name, List<String> allowedType) {

        try {

            // check available file
            String detectedType = tika.detect(file.getInputStream());

            if (!allowedType.contains(detectedType)) {
                throw new IllegalArgumentException("File Type Not Allowed");
            }

            // image conversion to webp
            BufferedImage image = ImageIO.read(file.getInputStream());

            if (image == null) {
                throw new IllegalArgumentException();
            }

            ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();

            boolean writerFound = ImageIO.write(image, "webp", webpOutputStream);

            if (!writerFound) {
                throw new IllegalArgumentException();
            }

            byte[] webpByte = webpOutputStream.toByteArray();

            // upload to r2
            DateTimeFormatter formatDate = new DateTimeFormatterBuilder()
                    .append(DateTimeFormatter.ofPattern("yyyyMMDDHHmmss"))
                    .parseDefaulting(ChronoField.HOUR_OF_DAY, 0)
                    .toFormatter();

            String strDate = LocalDateTime.now(ZoneId.systemDefault()).format(formatDate);

            String filename = folderTarget + File.separator + name.toLowerCase().replace(" ", "") + strDate + ".webp";

            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(cloudfareR2Properties.getBucketName())
                    .key(filename)
                    .contentType("image/webp").build();

            s3Client.putObject(putObjectRequest,
                    RequestBody.fromInputStream(new ByteArrayInputStream(webpByte), webpByte.length));

            return cloudfareR2Properties.getPublicUrl() + "/" + filename;

        } catch (IOException e) {
            throw new IllegalArgumentException();
        }

    }

    public void deleteImageFromR2(String imgUrl) {
        try {
            DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
                    .bucket(cloudfareR2Properties.getBucketName())
                    .key(imgUrl.replace(cloudfareR2Properties.getPublicUrl() + "/", ""))
                    .build();

                s3Client.deleteObject(deleteObjectRequest);

        } catch (S3Exception e) {
            throw new RuntimeException("Failed to delete file from Cloudflare R2: " + e.awsErrorDetails().errorMessage(), e);
        }
    }

}
