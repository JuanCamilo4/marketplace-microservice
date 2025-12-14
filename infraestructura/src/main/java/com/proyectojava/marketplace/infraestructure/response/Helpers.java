package com.proyectojava.marketplace.infraestructure.response;

import com.proyectojava.marketplace.infraestructure.advice.AdvicesArchitecture;

import java.util.ArrayList;
import java.util.List;

public class Helpers {

    public static <T> ResponseRest<T> buildResponse(String status, T data, List<String> advice) {
        ResponseRest<T> out = new ResponseRest<>();
        out.setStatus(status);
        out.setData(data);
        List<String> adviceStr = new ArrayList<>();
        for (String e : advice) {
            adviceStr.add(AdvicesArchitecture.getMessageByCode(e));
        }
        out.setAdvice(adviceStr);
        return out;
    }

    public static <T> ResponseRest<T> buildResponse(T data) {
        ResponseRest<T> out = new ResponseRest<>();
        out.setStatus(StatusRest.SUCCESS.toString());
        out.setData(data);
        out.setAdvice(new ArrayList<>());
        return out;
    }

    public static <T> ResponseRest<T> buildResponse(T data, List<String> advice) {
        ResponseRest<T> out = new ResponseRest<>();
        out.setStatus(StatusRest.FAILURE.toString());
        out.setData(data);
        List<String> adviceStr = new ArrayList<>();
        for (String e : advice) {
            adviceStr.add(AdvicesArchitecture.getMessageByCode(e));
        }
        out.setAdvice(adviceStr);
        return out;
    }

    public static <T> ResponseRest<T> buildResponse(List<String> advice) {
        ResponseRest<T> out = new ResponseRest<>();
        out.setStatus(StatusRest.FAILURE.toString());
        out.setData(null);
        List<String> adviceStr = new ArrayList<>();
        for (String e : advice) {
            adviceStr.add(AdvicesArchitecture.getMessageByCode(e));
        }
        out.setAdvice(adviceStr);
        return out;
    }

}
