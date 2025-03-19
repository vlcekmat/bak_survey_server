package cz.cvut.fit.tjv.vlcekm15.survey.dao.jpa;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.ChoiceRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Choice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChoiceJpaRepository extends ChoiceRepository, JpaRepository<Choice, Long> {
}
