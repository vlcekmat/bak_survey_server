package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent.*;
import cz.cvut.fit.tjv.vlcekm15.survey.business.RespondentService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/respondent")
public class RespondentController extends AbstractCrudController<Respondent, RespondentDto, String>{
    public RespondentController(RespondentService service) {
        super(service);
        fromDtoConverter = new RespondentFromDtoConverter();
        toDtoConverter = new RespondentToDtoConverter();
        toDtoConverterCollection = new RespondentToDtoConverterCollection();
        fromDtoConverterCollection = new RespondentFromDtoConverterCollection();
    }
}

