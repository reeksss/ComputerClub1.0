package com.example.rterter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class ClubService {
    @Autowired
    ClubRepository clubRepository;
    @Autowired
    ComputerRepository computerRepository;
    public enum Type {
        COMMON, VIP
    }
    @Transactional
    public void feelWithComputers(int clubId, int count, double costForMinute, boolean DefaultNeedPay, boolean PremNeedPay,
                                  boolean PremCanPlay, boolean DefaultCanPlay, Type type) {
        Club club = clubRepository.findById(clubId).orElseThrow(() -> new RuntimeException("Клуба с таким айди не существует"));
        if(type == Type.COMMON) {
            for(int i = 0; i < count; i++) {
                Computer a = new Computer(costForMinute, DefaultNeedPay, PremNeedPay, PremCanPlay, DefaultCanPlay);
                a.setPriceToMinute(costForMinute);
                computerRepository.save(a);
                club.getComputers().add(a);
            }
            club.setTotalComputers(club.getTotalComputers()+count);
            clubRepository.save(club);
        }
        if(type == Type.VIP) {
            for(int i = 0; i < count; i++) {
                VipComputer a = new VipComputer(costForMinute, DefaultNeedPay, PremNeedPay, PremCanPlay, DefaultCanPlay);
                a.setPriceToMinute(costForMinute);
                computerRepository.save(a);
                club.getComputers().add(a);
            }
            club.setTotalComputers(club.getTotalComputers()+count);
            clubRepository.save(club);
        }
    }

    public void registerClub(String name, String address, String password) {
        if(!name.trim().isEmpty() && !address.trim().isEmpty()) {
            if(!clubRepository.existsByAddress(address)) {
                Club c = new Club(name, address, password);
                clubRepository.save(c);
            }
        } else {
            throw new RuntimeException("Название или адрес не могут быть пустыми");
        }
    }

    public Club getClubInfo(int id) {
        return clubRepository.findById(id).orElseThrow(() -> new RuntimeException("клуба с таким айди нету"));
    }

    @Transactional
    public void OffAllComps(int clubId, String password) {
        Club club = clubRepository.findById(clubId).orElseThrow(() -> new RuntimeException("Такого клуба нету"));
        if(Objects.equals(password, club.getPassword())) {
            if(!club.getComputers().isEmpty()) {
                for(AbstractComputer c : club.getComputers()) {
                    c.setFree(true);
                    c.setBusyUntil(null);
                }
                clubRepository.save(club);
            }
        } else {
            throw new RuntimeException("Неверный пароль");
        }
    }

    @Transactional
    public void DeleteAllComps(int clubId, String password) {
        Club club = clubRepository.findById(clubId).orElseThrow(() -> new RuntimeException("Такого клуба нету"));
        if(Objects.equals(password, club.getPassword())) {
            if(!club.getComputers().isEmpty()) {
                club.getComputers().clear();
                club.setTotalComputers(0);
                clubRepository.save(club);
            }
        } else {
            throw new RuntimeException("Неверный пароль");
        }
    }

    public void DeleteComp(int clubId, int compId ,String password) {
        Club club = clubRepository.findById(clubId).orElseThrow(() -> new RuntimeException("Такого клуба нету"));
        AbstractComputer comp = club.getComputers().stream().filter(c -> c.id == compId).
                findFirst().orElseThrow(() -> new RuntimeException("Компьютер с таким айди не существует, либо находится в другом клубе"));
            if(Objects.equals(password, club.getPassword())) {
                club.getComputers().remove(comp);
                club.setTotalComputers(club.getTotalComputers()-1);
                clubRepository.save(club);
            } else {
                throw new RuntimeException("Неверный пароль");
            }
        }

    public void SetPriceComp(int clubId, int compId, double price, String password) {
        Club club = clubRepository.findById(clubId).orElseThrow(() -> new RuntimeException("Такого клуба нету"));
        AbstractComputer comp = club.getComputers().stream().filter(c -> c.id == compId).
                findFirst().orElseThrow(() -> new RuntimeException("Компьютер с таким айди не существует, либо находится в другом клубе"));
        if(Objects.equals(password, club.getPassword())) {
            comp.setPriceToMinute(price);
            clubRepository.save(club);
        } else {
            throw new RuntimeException("Неверный пароль");
        }
    }

    @Transactional
    public void SetPriceForALlComps(int clubId, double price, String password) {
        Club club = clubRepository.findById(clubId).orElseThrow(() -> new RuntimeException("Такого клуба нету"));
        if(Objects.equals(password, club.getPassword())) {
            if(!club.getComputers().isEmpty()) {
                for(AbstractComputer c : club.getComputers()) {
                    c.setPriceToMinute(price);
                }
                clubRepository.save(club);
            }
        } else {
            throw new RuntimeException("Неверный пароль");
        }
    }


}
