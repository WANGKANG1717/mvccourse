package com.xjd.course.mvc.model;


import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.io.Serializable;

import java.util.Objects;

@Entity
@Table(name = "user_role")
@EntityListeners(AuditingEntityListener.class)
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRole {
    @EmbeddedId
    private UserRoleId userRoleId;

    @Embeddable
    @Setter
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserRoleId implements Serializable {
        @Column(name = "ur_u_id")
        private int uId;

        @Column(name = "ur_r_id")
        private int rId;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            UserRoleId that = (UserRoleId) o;
            return uId == that.uId && rId == that.rId;
        }

        @Override
        public int hashCode() {
            return Objects.hash(uId, rId);
        }
    }
}
