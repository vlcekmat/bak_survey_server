package cz.cvut.fit.tjv.vlcekm15.survey.domain;

// Helper class that encapsulates generated login code and password code that can be assigned to a respondent
public class AccessPair {
    public final String login_code;
    public final String password_code;

    public AccessPair(String login_code, String password_code) {
        this.login_code = login_code;
        this.password_code = password_code;
    }

    @Override
    public String toString() {
        return "AccessPair{" + "login_code=" + login_code + ", password_code=" + password_code + '}';
    }

    public String getLoginCode() {
        return login_code;
    }

    public String getPasswordCode() {
        return password_code;
    }
}
