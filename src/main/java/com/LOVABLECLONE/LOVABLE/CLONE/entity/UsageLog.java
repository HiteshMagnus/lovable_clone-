package com.LOVABLECLONE.LOVABLE.CLONE.entity;

import java.time.Instant;

public class UsageLog {

    Long id;

    User user;

    Project project;

    String action;

    Integer tokensused;

    Integer durationMs;

    String metaData;

    Instant createdAt;
}
