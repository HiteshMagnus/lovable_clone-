package com.LOVABLECLONE.LOVABLE.CLONE.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Objects;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
@Builder
//@Table(name="")
public class ProjectMemberId {

  Long projectId;
  Long userId;


  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof ProjectMemberId)) return false;
    ProjectMemberId that = (ProjectMemberId) o;
    return Objects.equals(projectId, that.projectId) &&
            Objects.equals(userId, that.userId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(projectId, userId);
  }
}
