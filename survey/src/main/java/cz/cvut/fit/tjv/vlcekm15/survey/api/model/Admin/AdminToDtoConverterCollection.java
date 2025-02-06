package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Admin;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class AdminToDtoConverterCollection implements Function<Collection<Admin>, Collection<AdminDto>> {

    @Override
    public Collection<AdminDto> apply(Collection<Admin> admins) {
        AdminToDtoConverter adminToDtoConverter = new AdminToDtoConverter();
        Collection<AdminDto> adminDtos = new HashSet<AdminDto>();

        for (Admin admin: admins) {
            adminDtos.add(adminToDtoConverter.apply(admin));
        }
        return adminDtos;
    }
}
