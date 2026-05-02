package org.cj.Indian_Heritage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import java.io.IOException;
import java.nio.file.Files;

@SpringBootApplication
public class IndianHeritageBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(IndianHeritageBackendApplication.class, args);
    }
}

@RestController
class SpaController {

    @GetMapping(value = "/{path:[^\\.]*}", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> serveSpa(@PathVariable String path) throws IOException {
        Resource resource = new ClassPathResource("static/index.html");
        String html = new String(Files.readAllBytes(resource.getFile().toPath()));
        return ResponseEntity.ok(html);
    }
}