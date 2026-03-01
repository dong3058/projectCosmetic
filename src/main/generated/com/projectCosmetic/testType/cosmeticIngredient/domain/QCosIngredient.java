package com.projectCosmetic.testType.cosmeticIngredient.domain;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QCosIngredient is a Querydsl query type for CosIngredient
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCosIngredient extends EntityPathBase<CosIngredient> {

    private static final long serialVersionUID = -871089139L;

    public static final QCosIngredient cosIngredient = new QCosIngredient("cosIngredient");

    public final NumberPath<Long> cosmeticId = createNumber("cosmeticId", Long.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final ComparablePath<java.util.UUID> ingredientId = createComparable("ingredientId", java.util.UUID.class);

    public final NumberPath<Long> order = createNumber("order", Long.class);

    public QCosIngredient(String variable) {
        super(CosIngredient.class, forVariable(variable));
    }

    public QCosIngredient(Path<? extends CosIngredient> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCosIngredient(PathMetadata metadata) {
        super(CosIngredient.class, metadata);
    }

}

