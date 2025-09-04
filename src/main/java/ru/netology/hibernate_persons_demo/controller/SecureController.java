package ru.netology.hibernate_persons_demo.controller;

import org.springframework.security.access.annotation.Secured;
import jakarta.annotation.security.RolesAllowed;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/secure")
public class SecureController {

    //Доступ только для роли READ
    @GetMapping("/read")
    @Secured("ROLE_READ")
    public String readOnly() {
        return "Доступ разрешён для роли READ";
    }

    //Доступ только для роли WRITE
    @GetMapping("/write")
    @RolesAllowed("ROLE_WRITE")
    public String writeOnly() {
        return "Доступ разрешён для роли WRITE";
    }

    //Доступ если есть хотя бы одна из ролей WRITE или DELETE
    @GetMapping("/modify")
    @PreAuthorize("hasAnyRole('WRITE','DELETE')")
    public String modify() {
        return "Доступ разрешён для ролей WRITE или DELETE";
    }

    //Доступ только если username совпадает с текущим пользователем
    @GetMapping("/self")
    @PreAuthorize("#username == authentication.name")
    public String selfOnly(@RequestParam String username, Authentication auth) {
        return "Привет, " + auth.getName() + "! Ты получил доступ к своим данным.";
    }
}

