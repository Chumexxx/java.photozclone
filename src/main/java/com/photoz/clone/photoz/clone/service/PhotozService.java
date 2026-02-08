package com.photoz.clone.photoz.clone.service;

import com.photoz.clone.photoz.clone.model.Photo;
import com.photoz.clone.photoz.clone.repository.PhotozRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

//@Component
@Service
public class PhotozService {

    private final PhotozRepository photozReporitory;

    public PhotozService(PhotozRepository photozReporitory) {
        this.photozReporitory = photozReporitory;
    }

    public Iterable<Photo> get(){
        return photozReporitory.findAll();
    }

    public Photo get(Integer id) {
        return photozReporitory.findById(id).orElse(null);
    }

    public void remove(Integer id) {
        photozReporitory.deleteById(id);
    }

    public Photo save(String fileName, String contentType, byte[] data) {
        Photo photo = new Photo();
        photo.setContentType(contentType);
        photo.setFileName(fileName);
        photo.setData(data);
        photozReporitory.save(photo);
        return photo;
    }
}
