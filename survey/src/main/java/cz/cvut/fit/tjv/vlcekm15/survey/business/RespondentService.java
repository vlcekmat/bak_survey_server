package cz.cvut.fit.tjv.vlcekm15.survey.business;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.AdminRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.CrudRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.RespondentRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.AccessPair;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Optional;

@Service
public class RespondentService extends AbstractCrudService<Respondent, String>{

    private static final Logger log = LoggerFactory.getLogger(RespondentService.class);
    private AdminRepository adminRepository;
    final String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public RespondentService(RespondentRepository repository, AdminRepository adminRepository) {

        super(repository);
        this.adminRepository = adminRepository;
    }

    @Override
    // @PreAuthorize("authentication.name == #entity.id_respondent")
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
            return repository.findAll();
        }
    }

    private Collection<AccessPair> generateAccessPairs(int num, String survey_string){
        Collection<AccessPair> pairs = new LinkedList<>();
        for (int i = 0; i < num; i++){
            String login_code = survey_string + i;
            String password_code = generatePasswordCode(10);
            pairs.add(new AccessPair(login_code, password_code));
        }
        return pairs;
    }

    private String generatePasswordCode(int len){
        SecureRandom random = new SecureRandom();
        StringBuilder password_code = new StringBuilder();
        for (int i = 0; i < len; i++){
            int index = random.nextInt(characters.length());
            password_code.append(characters.charAt(index));
        }

        return password_code.toString();
    }
}


