package com.csm.usermanagement.execption;

public class BusinessRuleViolation extends RuntimeException{

    BusinessRuleViolation(String msg){
        super(msg);
    }
}
