package cz.cvut.fit.tjv.vlcekm15.survey.business;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.AdminRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.CrudRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.OAuth2Token;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import javax.transaction.Transactional;
import java.util.Collection;

@Service
public class AdminService extends AbstractCrudService<Admin, Long>{
    protected AdminService(AdminRepository repository) {
        super(repository);
    }

    @Override
    @PreAuthorize("authentication.name == #entity.username")
    public Admin create(Admin entity) throws EntityStateException {

        Collection<Admin> foundAdmins_username = ((AdminRepository) repository).findByUsername(entity.getUsername());
        Collection<Admin> foundAdmins_oauth = ((AdminRepository) repository).findByOauth(entity.getOauth());

        if (!foundAdmins_username.isEmpty() || !foundAdmins_oauth.isEmpty()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This admin already exists");
        }
        else{
            Collection<Admin> allAdmins = repository.findAll();
            if(allAdmins.isEmpty()){
                entity.setActive(true);
                entity.setIs_owner(true);
            }
            else {
                entity.setActive(false);
                entity.setIs_owner(false);
            }
            return super.create(entity);
        }
    }

    @Override
    public void deleteById(Long delete_id) {
        // must be deleted by public owner
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        var deleter = ((AdminRepository)repository).findByOauth(authentication.getName());
        if (deleter.isEmpty()){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
        }
        else {
            deleter.forEach(a -> {
                if (!a.isIs_owner()){
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
                }
            });
            repository.deleteById(delete_id);
        }
    }

    @Override
    public Admin update (Admin entity) throws EntityStateException{
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        var editor = ((AdminRepository)repository).findByOauth(authentication.getName());
        String newUsername = entity.getUsername();
        if (!((AdminRepository)repository).findByUsername(newUsername).isEmpty()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username already taken");
        }

        if (editor.isEmpty()){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
        }
        else {
            editor.forEach(a -> {
                if (!a.isIs_owner()){
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to do this");
                }
            });
            if (repository.existsById(entity.getId()))
                return repository.save(entity);
            else
                throw new EntityStateException(entity);
        }
    }

}
