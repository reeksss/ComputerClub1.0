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
    public List<Club> clubs() {
        return clubRepository.findAll();
    }

    @GetMapping("/clubs/{id}")
    public Club clubInfo(@PathVariable int id) {
        return clubService.getClubInfo(id);
    }

    @PostMapping("/OffComps/")
    public void Off(@RequestParam int clubId, @RequestParam String password) {
        clubService.OffAllComps(clubId, password);
    }

    @PostMapping("/DeleteAllComps/")
    public void Del(@RequestParam int clubId, @RequestParam String password) {
        clubService.DeleteAllComps(clubId, password);
    }

    @PostMapping("/SetPrice/")
    public void SetPRice(@RequestParam int clubId, @RequestParam double price, @RequestParam String password) {
        clubService.SetPriceForALlComps(clubId, price, password);
    }

    @PostMapping("/DeleteComp/")
    public void DelComp(@RequestParam int clubId, @RequestParam int compId, @RequestParam String password) {
        clubService.DeleteComp(clubId, compId, password);
    }

    @PostMapping("/SetPriceComp/")
    public void SetPriceComp(@RequestParam int clubId, @RequestParam int compId, @RequestParam double price, @RequestParam String password) {
        clubService.SetPriceComp(clubId, compId, price, password);
    }

    @PostMapping("/feelComps/")
    public void fellComps(@RequestParam int clubId, @RequestParam int count, @RequestParam double costForMinute, @RequestParam boolean DefaultNeedPay,
                          @RequestParam boolean PremNeedPay, @RequestParam boolean PremCanPlay, @RequestParam boolean DefaultCanPlay, @RequestParam ClubService.Type type) {
        clubService.feelWithComputers(clubId, count, costForMinute, DefaultNeedPay, PremNeedPay, PremCanPlay, DefaultCanPlay, type);
    }

    @PostMapping("/regclub/")
    public void getCl(@RequestParam String name, @RequestParam String address, @RequestParam String password) {
        clubService.registerClub(name, address, password);
    }
}
