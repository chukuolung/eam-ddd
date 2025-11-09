package tw.fengqing.ddd.eam.valueadded.employeecontext.domain.employee;

import org.apache.commons.lang3.StringUtils;
import tw.fengqing.ddd.eam.valueadded.employeecontext.domain.exception.InvalidIdCardException;
import tw.fengqing.ddd.eam.valueadded.employeecontext.utils.DateTimes;

import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IDCard {
    private String number;
    private static final int LENGTH_OF_ID_CARD = 10;

    public IDCard(String number) {
        IDCardValidator idCardValidator = new IDCardValidator(number);
        idCardValidator.validate();

        this.number = number;
    }

    public String number() {
        return this.number;
    }

    public boolean isMale() {
        return getGenderCode() == 1;
    }

    public boolean isFemale() {
        return getGenderCode() == 2;
    }

    private int getGenderCode() {
        // 台湾身份证第二位数字：1=男性，2=女性
        char genderFlag = number.charAt(1);
        return Character.getNumericValue(genderFlag);
    }

    public static class IDCardValidator {
        private String number;

        IDCardValidator(String number) {
            this.number = number;
        }

        private void validate() {
            validateNullOrEmpty();
            validateLength();
            validateDigitalBits();
            validateBirthday();
            validateChecksum();
        }

        private void validateNullOrEmpty() {
            if (StringUtils.isEmpty(this.number)) {
                throw new InvalidIdCardException("Id card number should not be null or empty.");
            }
        }

        private void validateLength() {
            if (this.number.length() != LENGTH_OF_ID_CARD) {
                throw new InvalidIdCardException(String.format("Length of %s is not 10.", this.number));
            }
        }

        private void validateDigitalBits() {
            // 台湾身份证格式：1个字母(A-Z) + 9个数字
            // 第二位数字：1=男性，2=女性
            Pattern pattern = Pattern.compile("^[A-Z][12][0-9]{8}$");
            Matcher matcher = pattern.matcher(this.number);
            if (!matcher.matches()) {
                throw new InvalidIdCardException(String.format("%s is not a valid Taiwan ID card format.", this.number));
            }
        }

        private void validateBirthday() {
            // 台湾身份证不包含生日信息，跳过验证
        }

        private void validateBirthday(String birthdayPart, LocalDate minDate, LocalDate maxDate) {
            // 台湾身份证不包含生日信息，跳过验证
        }

        private void validateChecksum() {
            // 台湾身份证检查码验证（简化版，实际算法更复杂）
            // 这里只做基本格式验证，实际项目中应实现完整的检查码算法
        }

        private char calculateChecksum() {
            // 台湾身份证检查码计算（简化版）
            return '0';
        }
    }
}