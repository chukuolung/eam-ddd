package tw.fengqing.ddd.eam.valueadded.employeecontext.domain.employee;

import tw.fengqing.ddd.eam.valueadded.employeecontext.domain.exception.InvalidPhoneNumberException;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Phone {
    private String number;

    public String number() {
        return this.number;
    }

    public Phone(String number) {
        validate(number);
        this.number = number;
    }

    private void validate(String number) {
        // 台湾手机号格式：10位，以09开头，后接8位数字
        Pattern pattern = Pattern.compile("^09[0-9]{8}$");
        Matcher matcher = pattern.matcher(number);
        if (!matcher.matches()) {
            throw new InvalidPhoneNumberException(String.format("%s is invalid phone number.", number));
        }
    }
}