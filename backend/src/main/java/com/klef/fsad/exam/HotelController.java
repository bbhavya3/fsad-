
package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotel")
@CrossOrigin("*")
public class HotelController {

    @Autowired
    HotelRepository repo;

    @PostMapping("/add")
    public Hotel addHotel(@RequestBody Hotel h) {
        return repo.save(h);
    }

    @PutMapping("/update/{id}")
    public Hotel updateHotel(@PathVariable int id, @RequestBody Hotel h) {
        Hotel hotel = repo.findById(id).orElse(null);
        if(hotel!=null) {
            hotel.setName(h.getName());
            hotel.setDate(h.getDate());
            hotel.setStatus(h.getStatus());
            return repo.save(hotel);
        }
        return null;
    }
}
