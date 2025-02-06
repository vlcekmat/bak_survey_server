package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Admin;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;

public class AdminDto {

    public AdminDto(Long id_admin, String oauth, String username, boolean owner, boolean active) {
        this.id_admin = id_admin;
        this.oauth = oauth;
        this.username = username;
        this.owner = owner;
        this.active = active;
    }

    private Long id_admin;
    private String username;

    private String oauth;

    private boolean owner;
    private boolean active;

    public Long getId_admin() {
        return id_admin;
    }

    public void setId_admin(Long id_admin) {
        this.id_admin = id_admin;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public boolean isOwner() {
        return owner;
    }

    public void setOwner(boolean owner) {
        this.owner = owner;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getOauth() {
        return oauth;
    }

    public void setOauth(String oauth) {
        this.oauth = oauth;
    }

}
