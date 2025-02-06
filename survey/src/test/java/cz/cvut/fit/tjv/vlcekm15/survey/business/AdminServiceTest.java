package cz.cvut.fit.tjv.vlcekm15.survey.business;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.AdminRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.jpa.AdminJpaRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.stubbing.Answer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;

@ContextConfiguration(classes = AdminService.class)
@SpringBootTest
public class AdminServiceTest {

    @Autowired
    AdminService adminService;

    @MockBean
    AdminJpaRepository adminRepository;

    @Test
    void create(){
        Admin firstAdmin = new Admin();
        firstAdmin.setOauth("56165062161");
        firstAdmin.setUsername("Bořek Stavitel");

        Admin adminFromRepo = firstAdmin;
        adminFromRepo.setId_admin(0L);

        Mockito.when(adminRepository.findAll()).thenReturn(new LinkedList<Admin>());
        Mockito.when(adminRepository.save(any(Admin.class))).thenAnswer(i -> i.getArguments()[0]);

        firstAdmin = adminService.create(firstAdmin);

        Assertions.assertTrue(firstAdmin.isActive());
        Assertions.assertTrue(firstAdmin.isIs_owner());
    }
}
