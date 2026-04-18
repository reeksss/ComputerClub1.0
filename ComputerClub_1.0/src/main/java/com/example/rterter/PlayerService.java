package com.example.rterter;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PlayerService {
    @Autowired
    PlayerRepository playerRepository;
    @Autowired
    ClubRepository clubRepository;
    @Autowired
    ComputerRepository computerRepository;
    static double costPremium = 9999;

    public void create(String nickname, String email) {
        Player p = new Player(nickname, email, 0, 1);
        if(!playerRepository.existsByEmail(email)) {
            p.setPlays(0);
            playerRepository.save(p);
        }
    }
    @Transactional
    public void deposit(int id, double amount) {
        if(amount > 0) {
            Player p = playerRepository.findById(id).orElseThrow(() -> new RuntimeException("Нет такого игрока!"));
            double pb = p.getBalance();
            p.setBalance(pb+amount);
            playerRepository.save(p);
        } else {
            throw new RuntimeException("Депозит не может быть нулевым или отрицательным");
        }
    }

    public boolean canAccess(Player player, AbstractComputer freeComp, int minutes) {
        boolean canAccess = false;
        if(player != null && freeComp != null) {
            if(player.isPremium()) {
                if(freeComp.PremCanPlay) {
                    if(freeComp.PremNeedPay) {
                        if(player.getBalance() >= freeComp.getPriceToMinute()*minutes) {
                            canAccess = true;
                        }
                    } else {
                        canAccess = true;
                    }
                }
            } else {
                if(freeComp.DefaultCanPlay) {
                    if(freeComp.DefaultNeedPay) {
                        if(player.getBalance() >= freeComp.getPriceToMinute()*minutes) {
                            canAccess = true;
                        }
                    } else {
                        canAccess = true;
                    }
                }
            }
        } else {
            throw new RuntimeException("Ошибка данных");
        } return canAccess;
    }

    @Transactional
    public void PlayComp(int playerId, int minutes, int compId) {
        if(minutes > 0) {
            Player player = playerRepository.findById(playerId).orElseThrow(() -> new RuntimeException("Нет такого игрока!"));
            AbstractComputer freeComp = computerRepository.findById(compId).orElseThrow(() -> new RuntimeException("Нету компа с таким id"));
            double pb = player.getBalance();
            if(canAccess(player, freeComp, minutes)){
                LocalDateTime finish = LocalDateTime.now().plusMinutes(minutes);
                if(freeComp.isFree || freeComp.getBusyUntil().isBefore(LocalDateTime.now())) {
                    freeComp.setFree(false);
                    freeComp.setBusyUntil(finish);

                    player.setPlays(player.getPlays()+1);
                    if(minutes >= 60) {
                        player.setPlaysMore60Min(player.getPlaysMore60Min()+1);
                    }
                    if(player.getPlaysMore60Min() >0 && player.getPlaysMore60Min() % 5 == 0) {
                        player.setLevel(player.getLevel()+1);
                    }
                    if(!player.isPremium()) {
                        if(player.getLevel() < 20) {
                            player.setBalance(pb - freeComp.getPriceToMinute() * minutes);
                        } else {
                            player.setBalance(pb - freeComp.getPriceToMinute() * minutes * 0.85);
                        }
                    }
                    playerRepository.save(player);
                    computerRepository.save(freeComp);
                } else {
                    throw new RuntimeException("Этот компьютер занят");
                }
            } else {
                throw new RuntimeException("Отказано в доступе");
            }
        } else {
            throw new RuntimeException("Время не может быть отрицательным или нулевым");
        }
    }

    @Transactional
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
