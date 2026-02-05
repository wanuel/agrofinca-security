package co.agrocima.granja.security.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.HashMap;

@RestController
public class IndexController {

    @GetMapping(path = "/info")
    public HashMap index() {
        // get a successful user login
        OAuth2User user = ((OAuth2User) SecurityContextHolder.getContext().getAuthentication().getPrincipal());
        return new HashMap() {{
            put("principal", user.getName());
//            put("sub", user.getAttribute("sub"));
            put("hello", user.getAttribute("name"));
//            put("given_name", user.getAttribute("given_name"));
//            put("family_name", user.getAttribute("family_name"));
            put("your email is", user.getAttribute("email"));
        }};
//        String principal = ((String) SecurityContextHolder.getContext().getAuthentication().getPrincipal());
//        return new HashMap(){{put("Principal",principal);}};
    }


    @GetMapping(path = "/unauthenticated")
    public HashMap unauthenticatedRequests() {
        return new HashMap() {{
            put("this is ", "unauthenticated endpoint");
        }};
    }

    @GetMapping("/user")
    public String index(Principal principal) {
        return principal.getName();
    }
}
