package com.jobplatform.Service;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.jobplatform.Security.CloudnaryConfig;

@Service
@Transactional
public class FileUploadService {

    @Autowired
    private CloudnaryConfig cloudnaryConfig;

    @Autowired
    private Cloudinary cloudinary;

    public String uploadFile(MultipartFile file, String folder) throws IOException {
        try {
            Map uploadResult = cloudnaryConfig.cloudinary()
                    .uploader()
                    .upload(file.getBytes(), ObjectUtils.asMap("folder", folder));
            return (String) uploadResult.get("secure_url"); // fixed key
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException("File upload failed");
        }
    }
}
