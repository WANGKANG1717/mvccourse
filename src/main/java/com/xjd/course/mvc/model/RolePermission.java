package com.xjd.course.mvc.model;


import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "role_permission")
@EntityListeners(AuditingEntityListener.class)
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RolePermission {
    @EmbeddedId
    private RolePermission.RolePermissionId rolePermissionId;

    @Embeddable
    @Setter
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RolePermissionId implements Serializable {
        @Column(name = "rp_r_id")
        private int rId;

        @Column(name = "rp_p_id")
        private int pId;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            RolePermission.RolePermissionId that = (RolePermission.RolePermissionId) o;
            return rId == that.rId && pId == that.pId;
        }

        @Override
        public int hashCode() {
            return Objects.hash(rId, pId);
        }
    }
}
