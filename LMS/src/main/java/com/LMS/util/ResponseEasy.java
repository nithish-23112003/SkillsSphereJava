package com.LMS.util;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
@Component
public class ResponseEasy<T> {
	public RequestResponse<T> setResponse(int code,String msg,T data) {

        RequestResponse<T> res = new RequestResponse<>();

        res.setCode(code);
        res.setMsg(msg);
        res.setData(data);

        return res;
    }
}
