package com.xjd.course.mvc.controller.reponse;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Schema(description = "返回的分页用户列表")
public class PagedUsersResponse {
    private Integer totalElements;
    private List<ManageResponse> users;

    public PagedUsersResponse(Integer totalElements,List<ManageResponse> users) {
        this.totalElements = totalElements;
        this.users = users;
    }

}
