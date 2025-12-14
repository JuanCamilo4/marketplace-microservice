package com.proyectojava.marketplace.app.usuarios.infraestructure.rest;

import com.proyectojava.marketplace.app.usuarios.application.IProfileInteractor;
import com.proyectojava.marketplace.app.usuarios.domain.model.Profile;
import com.proyectojava.marketplace.app.usuarios.infraestructure.rest.dto.RProfile;
import com.proyectojava.marketplace.app.usuarios.infraestructure.rest.mapper.ProfileControllerMapper;
import com.proyectojava.marketplace.infraestructure.advice.Advice;
import com.proyectojava.marketplace.infraestructure.response.ResponseRest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static com.proyectojava.marketplace.infraestructure.response.Helpers.buildResponse;

@RestController(value = "/")
@Slf4j
public class ProfileController {

    @Autowired
    private ProfileControllerMapper mapper;

    @Autowired
    private IProfileInteractor profileInteract;

    @Autowired
    private Advice advice;

    @PostMapping("/create-profile")
    public ResponseEntity<ResponseRest<String>> createProfile(@RequestBody RProfile RProfile) {
        Profile profile = ProfileControllerMapper.mapProfileControllerToProfileDomain(RProfile);
        log.info("Map profile rest to profile: {}", profile.toString());
        Profile interact = profileInteract.createProfile(profile);
        log.info("Create profile: {}", interact.toString());
        String response = ProfileControllerMapper.mapProfileDomainToProfileId(interact);
        log.info("Id profile response profile: {}", response);

        if (!advice.getAdvice().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(buildResponse(advice.getAdvice()));
        }
        return ResponseEntity.ok(buildResponse(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseRest<RProfile>> findProfile(@PathVariable String id) {
        log.info("Start method findProfile");
        Profile interact = profileInteract.findProfile(id);
        log.info("Find profile with id {}: {}", id, interact);

        if (!advice.getAdvice().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(buildResponse(advice.getAdvice()));
        }

        RProfile response = ProfileControllerMapper.mapProfileDomainToProfileController(interact);
        log.info("Response find profile: {}", response.toString());
        return ResponseEntity.ok(buildResponse(response));
    }

    @PutMapping("/edit-profile/{id}")
    public ResponseEntity<ResponseRest<RProfile>> editProfile(@PathVariable String id, @RequestBody RProfile profile) {
        log.info("Start method edit profile");
        Profile profileEdit = ProfileControllerMapper.mapProfileControllerToProfileDomain(profile);
        Profile interact = profileInteract.editProfile(id, profileEdit);

        if (!advice.getAdvice().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(buildResponse(advice.getAdvice()));
        }
        RProfile response = ProfileControllerMapper.mapProfileDomainToProfileController(interact);
        log.info("Response edit profile: {}", response.toString());
        return ResponseEntity.ok(buildResponse(response));
    }

}
