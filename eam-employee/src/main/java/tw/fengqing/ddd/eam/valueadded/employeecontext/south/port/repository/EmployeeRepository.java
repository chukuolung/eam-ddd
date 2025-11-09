package tw.fengqing.ddd.eam.valueadded.employeecontext.south.port.repository;

import tw.fengqing.ddd.core.stereotype.Port;
import tw.fengqing.ddd.core.stereotype.PortType;
import tw.fengqing.ddd.eam.valueadded.employeecontext.domain.employee.Employee;

import java.util.Optional;

@Port(PortType.Repository)
public interface EmployeeRepository {
    Optional<Employee> latestEmployee();
}