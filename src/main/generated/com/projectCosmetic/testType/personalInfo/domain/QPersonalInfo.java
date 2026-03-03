package com.projectCosmetic.testType.personalInfo.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QPersonalInfo is a Querydsl query type for PersonalInfo
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPersonalInfo extends EntityPathBase<PersonalInfo> {

    private static final long serialVersionUID = 2044544103L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QPersonalInfo personalInfo = new QPersonalInfo("personalInfo");

    public final EnumPath<com.projectCosmetic.testType.cosmeticIngredient.domain.Effect> effect = createEnum("effect", com.projectCosmetic.testType.cosmeticIngredient.domain.Effect.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final com.projectCosmetic.testType.member.domain.QMember member;

    public final NumberPath<Integer> score = createNumber("score", Integer.class);

    public QPersonalInfo(String variable) {
        this(PersonalInfo.class, forVariable(variable), INITS);
    }

    public QPersonalInfo(Path<? extends PersonalInfo> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QPersonalInfo(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QPersonalInfo(PathMetadata metadata, PathInits inits) {
        this(PersonalInfo.class, metadata, inits);
    }

    public QPersonalInfo(Class<? extends PersonalInfo> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.member = inits.isInitialized("member") ? new com.projectCosmetic.testType.member.domain.QMember(forProperty("member")) : null;
    }

}

