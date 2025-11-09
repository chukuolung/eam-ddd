package tw.fengqing.ddd.eam.valueadded.employeecontext.domain.employee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tw.fengqing.ddd.eam.valueadded.employeecontext.domain.employee.IDCard;
import tw.fengqing.ddd.eam.valueadded.employeecontext.domain.exception.InvalidIdCardException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class IDCardTest {
    private static final String NULL_OR_EMPTY_ERROR_MESSAGE = "Id card number should not be null or empty";
    private static final String DIGIT_NUMBER_ERROR_MESSAGE = "is not a valid Taiwan ID card format";
    private String validIdCardNumberOfMale = "A120017561";
    private String validIdCardNumberOfFemale = "A220017562";

    @BeforeEach
    public void setUp() {
    }

    @Test
    public void should_throw_InvalidIdCardException_given_null_number() {
        assertThatThrownBy(() -> new IDCard(null))
                .isInstanceOf(InvalidIdCardException.class)
                .hasMessageContaining(NULL_OR_EMPTY_ERROR_MESSAGE);
    }

    @Test
    public void should_throw_InvalidIdCardException_given_empty_number() {
        assertThatThrownBy(() -> new IDCard(""))
                .isInstanceOf(InvalidIdCardException.class)
                .hasMessageContaining(NULL_OR_EMPTY_ERROR_MESSAGE);
    }

    @Test
    public void should_throw_InvalidIdCardException_given_number_which_length_is_not_10() {
        assertThatThrownBy(() -> new IDCard("A12001756"))
                .isInstanceOf(InvalidIdCardException.class)
                .hasMessageContaining("is not 10");
    }

    @Test
    public void should_throw_InvalidIdCardException_given_number_start_with_non_letter() {
        assertThatThrownBy(() -> new IDCard("1120017561"))
                .isInstanceOf(InvalidIdCardException.class)
                .hasMessageContaining(DIGIT_NUMBER_ERROR_MESSAGE);
    }

    @Test
    public void should_throw_InvalidIdCardException_given_number_with_invalid_gender_code() {
        assertThatThrownBy(() -> new IDCard("A320017561"))
                .isInstanceOf(InvalidIdCardException.class)
                .hasMessageContaining(DIGIT_NUMBER_ERROR_MESSAGE);
    }

    @Test
    public void should_throw_InvalidIdCardException_given_number_with_non_digit_after_gender() {
        assertThatThrownBy(() -> new IDCard("A1X0017561"))
                .isInstanceOf(InvalidIdCardException.class)
                .hasMessageContaining(DIGIT_NUMBER_ERROR_MESSAGE);
    }

    @Test
    public void should_throw_InvalidIdCardException_given_number_with_lowercase_letter() {
        assertThatThrownBy(() -> new IDCard("a120017561"))
                .isInstanceOf(InvalidIdCardException.class)
                .hasMessageContaining(DIGIT_NUMBER_ERROR_MESSAGE);
    }

    @Test
    public void should_set_number_for_id_card() {
        IDCard idCard = new IDCard(validIdCardNumberOfMale);

        assertThat(idCard.number()).isEqualTo(validIdCardNumberOfMale);
    }

    @Test
    public void should_be_male_given_number_with_gender_code_1() {
        IDCard idCard = new IDCard(validIdCardNumberOfMale);

        assertThat(idCard.isMale()).isTrue();
    }

    @Test
    public void should_be_female_given_number_with_gender_code_2() {
        IDCard idCard = new IDCard(validIdCardNumberOfFemale);

        assertThat(idCard.isFemale()).isTrue();
    }
}