package mth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mth.models.Roles;
import mth.services.RolesService;

@RestController
@RequestMapping("/roles")
@CrossOrigin("*")
public class RolesController {

    @Autowired
    RolesService RS;

    @PostMapping("/add")
    public Object addRole(@RequestBody Roles r) {

        return RS.addRole(r);
    }
}