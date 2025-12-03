package com.features.sb4.controller;

import com.features.sb4.exceptions.CustomClientApiException;
import com.features.sb4.infra.CustomApiInterface;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(value = "/api")
public class CommonController {
    private CustomApiInterface customApiInterface;

    public CommonController(CustomApiInterface customApiInterface) {
        this.customApiInterface = customApiInterface;
    }

    @GetMapping(value = "/objects")
    public ResponseEntity<?> getObjects() throws CustomClientApiException {
        return ResponseEntity.ok().body(customApiInterface.getObjects());
    }

    @GetMapping(value = "/objects/{id}")
    public ResponseEntity<?> getObjectById(@PathVariable String id) throws  CustomClientApiException {
        return ResponseEntity.ok().body(customApiInterface.getObjectById(id));
    }

    @GetMapping(value = "/{version}/meta/{tag}", version = "1.0")
    public ResponseEntity<?> getMetaTag(@PathVariable String tag) {
        String res = customApiInterface.getMetaTag(tag);
        return ResponseEntity.ok().body(res != null ? res.length() : 0);
    }
}
