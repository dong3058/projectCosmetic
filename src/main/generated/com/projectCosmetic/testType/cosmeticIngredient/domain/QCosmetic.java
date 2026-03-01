package com.projectCosmetic.testType.cosmeticIngredient.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QCosmetic is a Querydsl query type for Cosmetic
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCosmetic extends EntityPathBase<Cosmetic> {

    private static final long serialVersionUID = -579707814L;

    public static final QCosmetic cosmetic = new QCosmetic("cosmetic");

    public final com.projectCosmetic.testType.util.QBaseTime _super = new com.projectCosmetic.testType.util.QBaseTime(this);

    public final EnumPath<Category> category = createEnum("category", Category.class);

    public final StringPath company = createString("company");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createDate = _super.createDate;

    public final StringPath engName = createString("engName");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath koreanName = createString("koreanName");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> updateDate = _super.updateDate;

    public QCosmetic(String variable) {
        super(Cosmetic.class, forVariable(variable));
    }

    public QCosmetic(Path<? extends Cosmetic> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCosmetic(PathMetadata metadata) {
        super(Cosmetic.class, metadata);
    }

}

