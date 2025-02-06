package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Admin;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;

import java.util.function.Function;

public class AdminToDtoConverter implements Function<Admin, AdminDto> {

    @Override
    public AdminDto apply(Admin admin) {
        return new AdminDto(admin.getId_admin(), admin.getOauth(), admin.getUsername(), admin.isIs_owner(), admin.isActive());
    }
}
