package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.util.Objects;

@Entity
public class Admin implements DomainEntity<Long>{

    public Admin (String oauth, String username, boolean is_owner, boolean active){
        this.oauth = oauth;
        this.username = Objects.requireNonNull(username);
        this.is_owner = is_owner;
        this.active = active;
    }

    @Id
    @GeneratedValue
    private Long id_admin;


    @Column(unique = true, nullable = false)
    private String oauth;

    private String username;


    private boolean is_owner;

    private boolean active;

    public Admin() {

    }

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

    public boolean isIs_owner() {
        return is_owner;
    }

    public void setIs_owner(boolean is_owner) {
        this.is_owner = is_owner;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Long getId(){
        return getId_admin();
    }

    @Override
    public void setId(Long newId) {
        setId_admin(newId);
    }

    public String getOauth() {
        return oauth;
    }

    public void setOauth(String oauth) {
        this.oauth = oauth;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Admin admin = (Admin) o;

        return getId_admin().equals(admin.getId_admin());
    }

    public int hashCode() {
        return getId_admin().hashCode();
    }

}
