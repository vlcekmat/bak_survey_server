package cz.cvut.fit.tjv.vlcekm15.survey.business;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.ChoiceRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Choice;
import org.springframework.stereotype.Service;

@Service
public class ChoiceService extends AbstractCrudService<Choice, Long> {
    protected ChoiceService(ChoiceRepository repository) {
        super(repository);
    }
}
