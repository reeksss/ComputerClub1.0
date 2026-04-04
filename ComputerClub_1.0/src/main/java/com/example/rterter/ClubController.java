package com.example.rterter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ClubController {
    @Autowired
    ClubService clubService;
    @Autowired
    ClubRepository clubRepository;


    @GetMapping("/clubs")
    public List<Club> clubs(){
        return clubRepository.findAll();
    }

    @GetMapping("/clubs/{id}")
    public Club clubInfo(@PathVariable int id) {
        return clubService.getClubInfo(id);
    }

    @PostMapping("/regclub/")
    public void getCl(@RequestParam String name, @RequestParam String address, @RequestParam int computers,
                      @RequestParam double costForComputerUse, @RequestParam int totalVipComputers ,@RequestParam double costForVipComputers) {
        clubService.registerClub(name, address, computers, costForComputerUse, totalVipComputers, costForVipComputers);
    }
}
