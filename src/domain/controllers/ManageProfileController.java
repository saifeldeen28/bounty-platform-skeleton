package domain.controllers;

import dataaccess.daos.UserDAO;
import domain.entities.Developer;

public class ManageProfileController {
    private UserDAO userDAO;

    public ManageProfileController() {
    }

    public Developer createProfile() {
        return null;
    }

    public Developer getProfile(String userId) {
        return null;
    }

    public boolean updateProfile(String userId, String name, String gitAccount, String country, String payoutDetails, String preferredCurrency) {
        return false;
    }
}
