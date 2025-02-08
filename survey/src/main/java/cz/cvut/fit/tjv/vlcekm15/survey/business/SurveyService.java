package cz.cvut.fit.tjv.vlcekm15.survey.business;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.CrudRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;
import org.springframework.stereotype.Service;

@Service
public class SurveyService extends AbstractCrudService<Survey, Long>{
    protected SurveyService(CrudRepository<Survey, Long> repository) {
        super(repository);
    }
}
