package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Admin.AdminDto;
import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Admin.AdminFromDtoConverter;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class QuestionCollectionIdentity implements Function<Collection<Question>, Collection<Question>> {
    @Override
    public Collection<Question> apply(Collection<Question> questions) {
        return questions;
    }
}
