package cz.cvut.fit.tjv.vlcekm15.survey.business;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.AdminRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.CrudRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.QuestionRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.Optional;

@Service
public class QuestionService extends AbstractCrudService<Question, Long>{

    private AdminRepository adminRepository;
    public QuestionService(QuestionRepository repository, AdminRepository adminRepository) {
        super(repository);
        this.adminRepository = adminRepository;
    }

    @Override
    public Question create(Question entity) throws EntityStateException{
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        var creator = adminRepository.findByOauth(authentication.getName());

        /*if (creator.isEmpty()){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
        }
        else {*/ // UNCOMMENT
            creator.forEach(a -> {
                if (!a.isActive()){
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
                }
            });

            if (entity.getId() != null){
                if (repository.existsById(entity.getId())){
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This item already exists");
                }
            }

            return repository.save(entity);
        /*}*/ // UNCOMMENT

    }

    @Override
    public void deleteById(Long question_id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        var deleter = adminRepository.findByOauth(authentication.getName());
        //if (deleter.isEmpty()){
            //throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
        //}
        //else {
            /*deleter.forEach(a -> {
                if (!a.isActive()){
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
                }
            });*/
            repository.deleteById(question_id);
        //}
    }

    @Override
    public Question update (Question entity) throws EntityStateException{
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        var editor = adminRepository.findByOauth(authentication.getName());
        /*if (editor.isEmpty()){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
        }*/
        //else {
            /*editor.forEach(a -> {
                if (!a.isActive()){
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
                }
            });*/
            if (repository.existsById(entity.getId()))
                return repository.save(entity);
            else
                throw new EntityStateException(entity);
        //}
    }

    public Collection<Question> getQuestionsBySurveyId(Long survey_id){
        return ((QuestionRepository)repository).findAllBySurvey(survey_id);
    }
}
