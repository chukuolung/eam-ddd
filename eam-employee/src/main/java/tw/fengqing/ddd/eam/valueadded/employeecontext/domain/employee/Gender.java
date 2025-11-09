package tw.fengqing.ddd.eam.valueadded.employeecontext.domain.employee;

public enum Gender {
    Male, Female;

    public boolean isMale() {
        return this == Male;
    }

    public boolean isFemale() {
        return this == Female;
    }
}