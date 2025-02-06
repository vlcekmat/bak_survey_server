package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Admin;

import cz.cvut.fit.tjv.vlcekm15.survey.business.AdminService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;

import java.util.function.Function;

public class AdminFromDtoConverter implements Function<AdminDto, Admin> {
    

    @Override
    public Admin apply(AdminDto adminDto) {
        Admin newAdmin = new Admin(adminDto.getOauth(), adminDto.getUsername(), adminDto.isOwner(), adminDto.isActive());
        newAdmin.setId_admin(adminDto.getId_admin());
        return newAdmin;
    }
}
