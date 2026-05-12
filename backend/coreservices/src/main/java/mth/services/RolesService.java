package mth.services;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Roles;
import mth.repository.RolesRepository;

@Service
public class RolesService {

    @Autowired
    RolesRepository RR;

    public Object addRole(Roles r) {

        Map<String, Object> response = new HashMap<>();

        try {

            RR.save(r);

            response.put("status", true);
            response.put("message", "Role Added Successfully");

        } catch (Exception e) {

            response.put("status", false);
            response.put("message", e.getMessage());
        }

        return response;
    }
}