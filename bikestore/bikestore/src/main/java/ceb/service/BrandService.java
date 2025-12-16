package ceb.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ceb.model.Brand;
import ceb.model.BrandRepository;

@Service
public class BrandService {
    @Autowired
    BrandRepository brandRepository;
    public Iterable<Brand> getBrands(){
        return brandRepository.findAll();
    }
}
