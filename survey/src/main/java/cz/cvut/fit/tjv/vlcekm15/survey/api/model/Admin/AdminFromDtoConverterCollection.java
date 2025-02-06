package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Admin;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class AdminFromDtoConverterCollection implements Function<Collection<AdminDto>, Collection<Admin>> {

    @Override
    public Collection<Admin> apply(Collection<AdminDto> adminDtos) {
        AdminFromDtoConverter adminFromDtoConverter = new AdminFromDtoConverter();
        Collection<Admin> admins = new HashSet<Admin>();

        for (AdminDto adminDto: adminDtos){
            admins.add(adminFromDtoConverter.apply(adminDto));
        }
        return admins;
    }
}
