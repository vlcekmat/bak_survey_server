package cz.cvut.fit.tjv.vlcekm15.survey.domain;

// Helper class that encapsulates generated login code and password code that can be assigned to a respondent
public class AccessPair {
    public final String loginCode;
    public final String passwordCode;

    public AccessPair(String loginCode, String passwordCode) {
        this.loginCode = loginCode;
        this.passwordCode = passwordCode;
    }

    @Override
    public String toString() {
        return "AccessPair{" + "login_code=" + loginCode + ", password_code=" + passwordCode + '}';
    }

    public String getLoginCode() {
        return loginCode;
    }

    public String getPasswordCode() {
        return passwordCode;
    }
}
