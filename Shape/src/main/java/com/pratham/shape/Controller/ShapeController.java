package com.pratham.shape.Controller;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.List;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.pratham.shape.Model.Shape;
import com.pratham.shape.Service.ShapeService;
import com.pratham.shape.Utills.ImageUtility;

import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@RequestMapping("/api/shape")
public class ShapeController {

    @Autowired
    private ShapeService shapeService;

    private static final String UPLOAD_DIR = "uploads/";

    // ✅ Async list
    @GetMapping("/list")
    public Mono<ResponseEntity<List<Shape>>> getAllCategory() {
        return Mono.fromCallable(() -> shapeService.getShape())
                .subscribeOn(Schedulers.boundedElastic()) // run blocking call on worker pool
                .map(shapes -> ResponseEntity.ok(shapes))
                .onErrorResume(e -> Mono.just(ResponseEntity.internalServerError().build()));
    }

    // ✅ Async get by ID
    @GetMapping("/list/{id}")
    public Mono<ResponseEntity<Shape>> getShapeById(@PathVariable Long id) {
        return Mono.fromCallable(() -> shapeService.getShapeById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .map(shape -> ResponseEntity.ok(shape))
                .onErrorResume(e -> Mono.just(ResponseEntity.internalServerError().build()));
    }

    // ✅ Async file upload & conversion
    @PostMapping("/upload")
    public Mono<ResponseEntity<Shape>> fileUpload(@RequestParam("image") MultipartFile image,
                                                  @RequestParam("name") String name,
                                                  @RequestParam("id") Long id) {

        return Mono.fromCallable(() -> {
            Shape s = new Shape();

            BufferedImage originalImage = ImageIO.read(image.getInputStream());

            // Convert to WebP
            ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
            ImageUtility.convertToWebP(originalImage, webpOutputStream);
            byte[] webpBytes = webpOutputStream.toByteArray();

            // Save file
            String imageName = ImageUtility.generateRandomImageName(".webp");
            File outputFile = new File(UPLOAD_DIR + imageName);
            FileUtils.writeByteArrayToFile(outputFile, webpBytes);

            // Save to DB
            s.setName(name);
            s.setPimage(outputFile.getPath());
            s.setType(".webp");
            s.setId(id);
            shapeService.createShape(s);

            return new ResponseEntity<>(s, HttpStatus.OK);
        }).subscribeOn(Schedulers.boundedElastic()) // run heavy image/file ops on worker pool
          .onErrorResume(e -> {
              e.printStackTrace();
              return Mono.just(ResponseEntity.internalServerError().build());
          });
    }
}
