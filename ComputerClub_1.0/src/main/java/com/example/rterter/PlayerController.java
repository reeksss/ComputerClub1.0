package com.example.rterter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PlayerController {
    @Autowired
    PlayerRepository playerRepository;

    @Autowired
    PlayerService playerService;

    @GetMapping("/players")
    public List<Player> getPl() {
        return playerRepository.findAll();
    }

    @PostMapping("/players/add")
    public void addP(@RequestParam String nickname, @RequestParam String email) {
        playerService.create(nickname, email);
    }

    @PostMapping("/buyPremium/{id}")
    public void BP(@PathVariable int id) {
        playerService.buyPremium(id);
    }

    @PostMapping("/banPlayer/{id}")
    public void ban(@PathVariable int id) {
        playerService.BanPlayer(id);
    }

    @PostMapping("/playComp/")
    public void play(@RequestParam int clubId, @RequestParam int id, @RequestParam int minutes) {
        playerService.PlayComp(clubId, id, minutes);
    }

    @PostMapping("/playVipComp/")
    public void playVip(@RequestParam int clubId, @RequestParam int id, @RequestParam int minutes) {
        playerService.PlayVipComp(clubId, id, minutes);
    }

    @PostMapping("/deposit/")
    public void dep(@RequestParam int id, @RequestParam double amount) {
        playerService.deposit(id,amount);
    }

}