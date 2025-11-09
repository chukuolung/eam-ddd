package tw.fengqing.ddd.eam.valueadded.employeecontext.domain.employee;

import org.junit.jupiter.api.Test;
import tw.fengqing.ddd.eam.valueadded.employeecontext.domain.employee.Phone;
import tw.fengqing.ddd.eam.valueadded.employeecontext.domain.exception.InvalidPhoneNumberException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PhoneTest {
    @Test
    public void should_throw_InvalidPhoneNumberException_given_wrong_phone_number() {
        assertThatThrownBy(() -> new Phone("1111111111"))
        .isInstanceOf(InvalidPhoneNumberException.class)
        .hasMessageContaining("invalid phone number");
    }

    @Test
    public void should_set_number_given_correct_phone_number() {
        String phoneNumber = "0910123456";
        Phone phone = new Phone(phoneNumber);

        assertThat(phone.number()).isEqualTo(phoneNumber);
    }
}