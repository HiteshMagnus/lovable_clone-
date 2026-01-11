package com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption;

public record PlanResponse( Long id,

        String name,

        String stripePriceId,



        Integer maxProjects,

        Integer maxPreviews,

        Boolean unlimitedAi,

        Boolean active) {
}
