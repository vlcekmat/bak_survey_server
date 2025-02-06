package cz.cvut.fit.tjv.vlcekm15.survey.business;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.AdminRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.CrudRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.RespondentRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.Optional;

@Service
public class RespondentService extends AbstractCrudService<Respondent, String>{

    private AdminRepository adminRepository;

    public RespondentService(RespondentRepository repository, AdminRepository adminRepository) {

        super(repository);
        this.adminRepository = adminRepository;
    }

    @Override
    @PreAuthorize("authentication.name == #entity.id_respondent")
    public Respondent create(Respondent entity) throws EntityStateException{

        if (entity.getId() != null){
            if (repository.existsById(entity.getId())){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This item already exists");
            }
        }
        return repository.save(entity);
    }

    @Override
    public Collection<Respondent> readAll(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        var requester = adminRepository.findByOauth(authentication.getName());
        if (requester.isEmpty()){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
        }
        else {
            requester.forEach(a -> {
                if (!a.isActive()){
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
                }
            });
            Collection<Respondent> foundItems = repository.findAll();
            return foundItems;
        }
    }


}


