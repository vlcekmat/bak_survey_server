package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Admin.*;
import cz.cvut.fit.tjv.vlcekm15.survey.business.AdminService;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.AdminRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController extends AbstractCrudController<Admin, AdminDto, Long>{
    public AdminController(AdminService service) {
        super(service);
        fromDtoConverter = new AdminFromDtoConverter();
        toDtoConverter = new AdminToDtoConverter();
        toDtoConverterCollection = new AdminToDtoConverterCollection();
        fromDtoConverterCollection = new AdminFromDtoConverterCollection();
    }
}
