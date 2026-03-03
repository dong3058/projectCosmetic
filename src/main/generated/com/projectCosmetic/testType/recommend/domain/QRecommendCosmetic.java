package com.projectCosmetic.testType.recommend.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QRecommendCosmetic is a Querydsl query type for RecommendCosmetic
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRecommendCosmetic extends EntityPathBase<RecommendCosmetic> {

    private static final long serialVersionUID = -211822270L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QRecommendCosmetic recommendCosmetic = new QRecommendCosmetic("recommendCosmetic");

    public final com.projectCosmetic.testType.cosmeticIngredient.domain.QCosmetic cosmetic;

    public final EnumPath<com.projectCosmetic.testType.cosmeticIngredient.domain.Effect> effect = createEnum("effect", com.projectCosmetic.testType.cosmeticIngredient.domain.Effect.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public QRecommendCosmetic(String variable) {
        this(RecommendCosmetic.class, forVariable(variable), INITS);
    }

    public QRecommendCosmetic(Path<? extends RecommendCosmetic> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QRecommendCosmetic(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QRecommendCosmetic(PathMetadata metadata, PathInits inits) {
        this(RecommendCosmetic.class, metadata, inits);
    }

    public QRecommendCosmetic(Class<? extends RecommendCosmetic> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.cosmetic = inits.isInitialized("cosmetic") ? new com.projectCosmetic.testType.cosmeticIngredient.domain.QCosmetic(forProperty("cosmetic")) : null;
    }

}

