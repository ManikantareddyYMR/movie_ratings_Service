package com.deloite.controller;

import com.deloite.model.Rating;
import com.deloite.model.RatingRequest;
import com.deloite.service.RatingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@Slf4j
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    RatingService ratingService;

    @GetMapping("/{name}")
    public ResponseEntity<Rating>getRatings(@PathVariable String name) {


        Rating ratings = ratingService.fetchRating(name);
        log.info("Returning rating for movie :{}", name);
        return ResponseEntity.ok(ratings);
    }

    @PostMapping
    public ResponseEntity<Rating> updateRatings(@RequestBody RatingRequest request) {
        Rating rating = ratingService.upadateAverage(request.getName(), request.getStars());
        log.info("returning new average for movie :{}", request.getName());
        return ResponseEntity.ok(rating);
    }

}
