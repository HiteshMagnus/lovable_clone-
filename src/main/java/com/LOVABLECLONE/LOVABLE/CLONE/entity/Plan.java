package com.LOVABLECLONE.LOVABLE.CLONE.entity;


import ch.qos.logback.core.joran.spi.DefaultClass;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level= AccessLevel.PRIVATE)
public class Plan {

    Long id;

    String name;

    String stripePriceId;



    Integer maxProjects;

    Integer maxPreviews;

    Boolean unlimitedAi;

    Boolean active;


}
