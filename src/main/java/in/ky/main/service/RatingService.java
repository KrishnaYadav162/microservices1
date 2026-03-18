package in.ky.main.service;

import java.util.List;

import in.ky.main.entity.Rating;

public interface RatingService {
	
	Rating CreateRating(Rating rating);
	List<Rating> getAll();
	List<Rating> getRatingByUserId(String userId);
	List<Rating> getRatingByHotelId(String hotelId);
	

}
