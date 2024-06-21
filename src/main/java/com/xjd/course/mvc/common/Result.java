package com.xjd.course.mvc.common;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Result {
    //成功
    public static final int SUCCESS_CODE = 0;

  /*
  *     errMsg: "邮箱未输入"             code: 1
		errMsg: "用户名未输入"            code: 2
		errMsg: "密码未输入"              code: 3
		errMsg: "验证码未输入"             code: 4
		errMsg: "邮箱格式不正确"           code: 5
		errMsg: "用户名格式不正确"         code: 6
		errMsg: "密码格式不正确"           code: 7*包括长度，不允许的特殊字符，汉字等
		errMsg: "邮箱重复"               code: 8
		errMsg: "用户名重复"             code: 9
		errMsg: "验证码不正确或已过期"    code: 10

  * */

    public static String err_message(int code){
        switch(code){
            case 1:
                return "邮箱未输入";
            case 2:
                return "用户名未输入";
            case 3:
                return "密码未输入";
            case 4:
                return "验证码未输入";
            case 5:
                return "邮箱格式不正确";
            case 6:
                return "用户名格式不正确";
            case 7:
                return "密码格式不正确";
            case 8:
                return "邮箱重复";
            case 9:
                return "用户名重复";
            case 10:
                return "验证码不正确或已过期";
            default:
                return "未知错误";
        }
    }

    //自定义错误
    public static final int CUSTOM_ERROR_CODE  = 11;


    public static Result success(){
        return new Result(SUCCESS_CODE, true, null, null);
    }

    public static Result success(Object data){
        return new Result(SUCCESS_CODE, true, null, data);
    }

    public static Result fail(int code){
        return new Result(code, false, err_message(code), null);
    }

    //尽量不要用，这个可能导致错误代码混乱
    public static Result fail(int code, String errMsg){
        return new Result(code, false, errMsg, null);
    }

    // 自定义错误
    public static Result failMSG(String errMsg){
        return new Result(CUSTOM_ERROR_CODE, false, errMsg, null);
    }

    private int code;
    private Boolean success;//是否成功
    private String errMsg;
    private Object data;

    private Result(int code, Boolean success, String errMsg, Object data) {
        this.code = code;
        this.success = success;
        this.errMsg = errMsg;
        this.data = data;
    }
}
