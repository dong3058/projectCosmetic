package com.projectCosmetic.testType.security.domain;

import com.projectCosmetic.testType.util.MemberType;

import java.util.Map;

public class GoogleResponse implements OAuth2Response{
    private Map<String,Object> attrs;

    public GoogleResponse(Map<String, Object> attrs) {
        this.attrs = attrs;
    }

    @Override
    public MemberType getProvider() {
        return MemberType.GOOGLE;
    }

    @Override
    public String getEmail() {
        return (String) attrs.get("email");
    }
}
