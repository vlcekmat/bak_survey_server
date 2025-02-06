package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Admin.AdminDto;
import cz.cvut.fit.tjv.vlcekm15.survey.business.AdminService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.EntityStateException;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.web.server.ResponseStatusException;

@SpringBootTest
public class AdminControllerIntegrationTest {
    @Autowired
    AdminController adminController;

    @Autowired
    AdminService adminService;

    @Test

    public void testCreateExists() {
        Admin admin = new Admin("651", "casablanca", false, false);
        adminService.create(admin);
        var dto = new AdminDto(0L, "651", "casablanca", false, false);

        Assertions.assertThrows(ResponseStatusException.class, () -> adminController.create(dto));

    }
}
