package com.example.rterter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClubService {
    @Autowired
    ClubRepository clubRepository;
    @Autowired
    ComputerRepository computerRepository;
    @Autowired
    VipComputerRepository vipComputerRepository;
    public void feelWithComputers(Club club, int count) {
        for(int i = 0; i < count; i++) {
            Computer a = new Computer(club.costForComputerUse);
            computerRepository.save(a);
            club.computers.add(a);
        }
    }

    public void feelWithVipComputers(Club club, int count) {
        for(int i = 0; i < count; i++) {
            VipComputer a = new VipComputer(club.costForVipComputers);
            vipComputerRepository.save(a);
            club.VipComputers.add(a);
        }
    }

    public void registerClub(String name, String address, int totalComputers, double costForComputerUse, int totalVipComputers, double costForVipComputers) {
        if(!clubRepository.existsByAddress(address)) {
            Club c = new Club(name, address, totalComputers, costForComputerUse, totalVipComputers, costForVipComputers);
            feelWithComputers(c, totalComputers);
            feelWithVipComputers(c, totalVipComputers);
            clubRepository.save(c);
        }
    }

    public Club getClubInfo(int id) {
        return clubRepository.findById(id).orElseThrow(() -> new RuntimeException("клуба с таким айди нету"));
    }
}
