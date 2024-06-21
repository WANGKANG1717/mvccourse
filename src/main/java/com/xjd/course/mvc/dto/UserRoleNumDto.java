package com.xjd.course.mvc.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
public class UserRoleNumDto {
    private Integer dtosNum;
    private List<UserRoleDto> dtos;

    public UserRoleNumDto(Integer dtosNum, List<UserRoleDto> dtos) {
        this.dtosNum = dtosNum;
        this.dtos = dtos;
    }

    public Integer getTotalElements() {
        return dtosNum;
    }

    public List<UserRoleDto> getUsers() {
        return dtos;
    }

    public void setTotalElements(Integer totalElements) {
        this.dtosNum = totalElements;
    }

    public void setUsers(List<UserRoleDto> users) {
        this.dtos = users;
    }
}
