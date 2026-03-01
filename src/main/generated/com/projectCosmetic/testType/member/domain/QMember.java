package com.projectCosmetic.testType.member.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QMember is a Querydsl query type for Member
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMember extends EntityPathBase<Member> {

    private static final long serialVersionUID = 370601087L;

    public static final QMember member = new QMember("member1");

    public final com.projectCosmetic.testType.util.QBaseTime _super = new com.projectCosmetic.testType.util.QBaseTime(this);

    public final EnumPath<com.projectCosmetic.testType.util.Country> country = createEnum("country", com.projectCosmetic.testType.util.Country.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createDate = _super.createDate;

    public final BooleanPath deleted = createBoolean("deleted");

    public final StringPath email = createString("email");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final EnumPath<com.projectCosmetic.testType.util.Master> master = createEnum("master", com.projectCosmetic.testType.util.Master.class);

    public final EnumPath<com.projectCosmetic.testType.util.MemberType> memberType = createEnum("memberType", com.projectCosmetic.testType.util.MemberType.class);

    public final StringPath nickName = createString("nickName");

    public final StringPath password = createString("password");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> updateDate = _super.updateDate;

    public QMember(String variable) {
        super(Member.class, forVariable(variable));
    }

    public QMember(Path<? extends Member> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMember(PathMetadata metadata) {
        super(Member.class, metadata);
    }

}

