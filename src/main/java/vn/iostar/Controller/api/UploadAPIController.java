package vn.iostar.Controller.api;

import java.util.Map;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import vn.iostar.service.IStorageService;

@RestController
@RequestMapping("/api/upload")
public class UploadAPIController {

    @Autowired
    private IStorageService storageService;

    @PostMapping
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "File rỗng"));
        }
        String uuid = UUID.randomUUID().toString();
        String savedFilename = storageService.getSorageFilename(file, uuid);
        storageService.store(file, savedFilename);
        return ResponseEntity.ok(Map.of("filename", savedFilename));
    }
}