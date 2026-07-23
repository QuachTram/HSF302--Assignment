package demo.web_banhoatuoi.controller;


import demo.web_banhoatuoi.entity.Flower;
import demo.web_banhoatuoi.service.FlowerService;


import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController

@RequestMapping("/api/flowers")

@RequiredArgsConstructor

public class FlowerController {



    private final FlowerService flowerService;



    // Lấy tất cả hoa

    @GetMapping
    public List<Flower> getAllFlowers(){

        return flowerService.getAllFlowers();

    }



    // Chi tiết hoa

    @GetMapping("/{id}")
    public Flower getFlowerById(
            @PathVariable int id){

        return flowerService.getFlowerById(id);

    }



    // Thêm / sửa hoa

    @PostMapping
    public Flower saveFlower(
            @RequestBody Flower flower){

        return flowerService.saveFlower(flower);

    }



    // Xóa hoa

    @DeleteMapping("/{id}")
    public String deleteFlower(
            @PathVariable int id){

        flowerService.deleteFlower(id);

        return "Delete success";

    }

}