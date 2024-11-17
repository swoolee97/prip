package com.ssafy.prip.plan;

public class PlanNotFoundException extends RuntimeException {
    public PlanNotFoundException() {
        super("찾을 수 없는 계획입니다");
    }
}
