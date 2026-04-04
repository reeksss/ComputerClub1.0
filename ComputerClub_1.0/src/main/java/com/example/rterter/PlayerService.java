package com.example.rterter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PlayerService {
    @Autowired
    PlayerRepository playerRepository;
    @Autowired
    ClubRepository clubRepository;
    @Autowired
    ComputerRepository computerRepository;
    @Autowired
    VipComputerRepository vipComputerRepository;
    static double costPremium = 9999;

    public void create(String nickname, String email) {
        Player p = new Player(nickname, email, 0, 1);
        if(!playerRepository.existsByEmail(email)) {
            p.setPlays(0);
            playerRepository.save(p);
        }
    }

    public void deposit(int id, double amount) {
        Player p = playerRepository.findById(id).orElseThrow(() -> new RuntimeException("Нет такого игрока!"));
        double pb = p.getBalance();
        p.setBalance(pb+amount);
        playerRepository.save(p);
    }

    public void PlayComp(int clubId, int playerId, int minutes) {
        if(minutes > 0) {
            Player p = playerRepository.findById(playerId).orElseThrow(() -> new RuntimeException("Нет такого игрока!"));
            Club c = clubRepository.findById(clubId).orElseThrow(() -> new RuntimeException("Нет такого клуба!"));
            double pb = p.balance;
            if(pb >= c.costForComputerUse * minutes || p.isPremium) {
                java.time.LocalDateTime finish = LocalDateTime.now().plusMinutes(minutes);
                List<Computer> comps = c.getComputers();
                Computer freeComp = comps.stream().filter(f -> f.isFree || f.getBusyUntil().isBefore(LocalDateTime.now())).
                        findFirst().orElseThrow(() -> new RuntimeException("мест нет"));
                freeComp.setFree(false);
                freeComp.setBusyUntil(finish);

                p.setPlays(p.getPlays()+1);
                if(p.getPlays() % 5 == 0) {
                    p.setLevel(p.getLevel()+1);
                }
                if(!p.isPremium()) {
                    if(p.getLevel() < 20) {
                        p.setBalance(pb - freeComp.getPriceToMinute() * minutes);
                    } else {
                        p.setBalance(pb - freeComp.getPriceToMinute() * minutes * 0.85);
                    }
                }
                playerRepository.save(p);
                computerRepository.save(freeComp);
            } else {
                throw new RuntimeException("Недостаточно денег и нету премиума");
            }
        } else {
            throw new RuntimeException("Время не может быть отрицательным или нулевым");
        }
    }

    public void PlayVipComp(int clubId, int playerId, int minutes) {
        if(minutes > 0) {
            Player p = playerRepository.findById(playerId).orElseThrow(() -> new RuntimeException("Нет такого игрока!"));
            Club c = clubRepository.findById(clubId).orElseThrow(() -> new RuntimeException("Нет такого клуба!"));
            double pb = p.balance;
            if(pb >= c.costForVipComputers * minutes || p.isPremium) {
                java.time.LocalDateTime finish = LocalDateTime.now().plusMinutes(minutes);
                List<VipComputer> comps = c.getVipComputers();
                VipComputer freeComp = comps.stream().filter(f -> f.isFree || f.getBusyUntil().isBefore(LocalDateTime.now())).
                        findFirst().orElseThrow(() -> new RuntimeException("мест нет"));
                freeComp.setFree(false);
                freeComp.setBusyUntil(finish);

                p.setPlays(p.getPlays()+1);
                if(p.getPlays() % 5 == 0) {
                    p.setLevel(p.getLevel()+1);
                }
                if(!p.isPremium()) {
                    if(p.getLevel() < 20) {
                        p.setBalance(pb - freeComp.getPriceToMinute() * minutes);
                    } else {
                        p.setBalance(pb - freeComp.getPriceToMinute() * minutes * 0.85);
                    }
                }
                playerRepository.save(p);
                vipComputerRepository.save(freeComp);
            } else {
                throw new RuntimeException("Недостаточно денег и нету премиума");
            }
        } else {
            throw new RuntimeException("Время не может быть отрицательным или нулевым");
        }
    }

    public void buyPremium(int id) {
        Player p = playerRepository.findById(id).orElseThrow(() -> new RuntimeException("Нет такого игрока!"));
        double pb = p.getBalance();
        if(!p.isPremium()) {
            if(pb >= costPremium) {
                p.setBalance(pb - costPremium);
                p.setPremium(true);
                playerRepository.save(p);
            } else {
                throw new RuntimeException("Недостаточно денег на премку");
            }
        }
    }

    public void BanPlayer(int id) {
        Player p = playerRepository.findById(id).orElseThrow(() -> new RuntimeException("Нет такого игрока!"));
        playerRepository.delete(p);
    }
}
