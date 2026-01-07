package com.deloite.service;

import com.deloite.exception.NotFoundException;
import com.deloite.model.Rating;
import com.deloite.repo.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class RatingService {

    @Autowired
     RatingRepository ratingRepository;

    public Rating upadateAverage(String name, double stars) {

        Rating rating = ratingRepository.findByName(name);

        if (rating == null) {
            rating = new Rating();
            rating.setName(name);
            rating.setAvgRating(stars);
            rating.setCount(1);
        } else {

            int count = rating.getCount();
            double newAverage = (rating.getAvgRating() * count + stars) / (count + 1);

            rating.setAvgRating(newAverage);
            rating.setCount(++count);

        }
      return   ratingRepository.save(rating);
    }
    public Rating fetchRating(String name){
        Rating rating = ratingRepository.findByName(name);

        if (rating == null) {
            throw new NotFoundException("Movie not found with name " + name );
        }
        return rating;
    }
}
