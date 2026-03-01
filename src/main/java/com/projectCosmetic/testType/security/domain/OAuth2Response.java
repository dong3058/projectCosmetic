package com.projectCosmetic.testType.security.domain;

import com.projectCosmetic.testType.util.MemberType;

public interface OAuth2Response {
    MemberType getProvider();
    String getEmail();
}
