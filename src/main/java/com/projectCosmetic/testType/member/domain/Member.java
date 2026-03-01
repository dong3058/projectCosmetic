package com.projectCosmetic.testType.member.domain;


import com.projectCosmetic.testType.util.BaseTime;
import com.projectCosmetic.testType.util.Country;
import com.projectCosmetic.testType.util.Master;
import com.projectCosmetic.testType.util.MemberType;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Member extends BaseTime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String nickName;
    private String password;
    @Enumerated(EnumType.STRING)
    private Country country;
    @Enumerated(EnumType.STRING)
    private MemberType memberType;
    private Master master;
    private Boolean deleted=false;


    @Builder
    public Member(String email, String nickName, String password,
                  Country country, MemberType memberType, Master master) {
        this.email = email;
        this.nickName = nickName;
        this.password = password;
        this.country = country;
        this.memberType = memberType;
        this.master = master;
    }

    public void updateNickName(String nickName) {
        this.nickName = nickName;
    }

    public void updatePassword(String password) {
        this.password = password;
    }

    public void updateCountry(Country country) {
        this.country = country;
    }

    public void softDelete() {
        this.deleted = true;
    }
}
