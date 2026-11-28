package com.ps016.booking.controller;

import com.ps016.booking.model.*;
import com.ps016.booking.service.BookingService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/bookings") public class BookingController{

 private final BookingService service; public BookingController(BookingService s){service=s;}

 @PostMapping public Booking create(@RequestBody BookingService.CreateRequest r,HttpServletRequest req){return service.create(Long.valueOf(req.getAttribute("userId").toString()),(String)req.getAttribute("userName"),(String)req.getAttribute("email"),r);}

 @GetMapping("/mine") public List<Booking> mine(HttpServletRequest req){return service.mine(Long.valueOf(req.getAttribute("userId").toString()));}

 @GetMapping("/admin/all") public List<Booking> all(HttpServletRequest req){requireAdmin(req);return service.all();}

 @GetMapping("/admin/summary") public Map<String,Object> summary(HttpServletRequest req){requireAdmin(req);return service.summary();}

 @GetMapping("/admin/staff") public List<Staff> staff(HttpServletRequest req){requireAdmin(req);return service.staff();}

 @GetMapping("/admin/housekeeping") public List<HousekeepingTask> housekeeping(HttpServletRequest req){requireAdmin(req);return service.housekeeping();}

 @PostMapping("/admin/housekeeping") public HousekeepingTask addHousekeeping(@RequestBody HousekeepingTask h,HttpServletRequest req){requireAdmin(req);return service.addHousekeeping(h);}

 @GetMapping("/admin/fnb") public List<FnbItem> fnb(HttpServletRequest req){requireAdmin(req);return service.fnb();}

 private void requireAdmin(HttpServletRequest r){if(!"ADMIN".equals(r.getAttribute("role")))throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.FORBIDDEN,"Admin only");}

}