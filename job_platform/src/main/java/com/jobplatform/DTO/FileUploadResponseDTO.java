package com.jobplatform.DTO;


import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileUploadResponseDTO {
    private String fileName;      // Original file name
    private String url;           // Cloudinary URL
    private String folder;        // Folder where file is stored
    private LocalDateTime uploadedAt; // Timestamp of upload
}
