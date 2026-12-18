
package com.demo.Service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.demo.dao.SalaryDao;
import com.demo.dao.SalaryDaoImpl;
import com.demo.exception.DuplicateSalaryException;
import com.demo.exception.EmployeeException;
import com.demo.model.Salary;

public class SalaryServiceImpl implements SalaryService {

    private final SalaryDao dao = new SalaryDaoImpl();

    @Override
    public void add(Salary s)
            throws DuplicateSalaryException, EmployeeException {

        // Validate salary object
        if (s == null) {
            throw new EmployeeException("Salary details cannot be empty.");
        }

        // Validate month format: YYYY-MM
        if (s.getMonth() == null ||
            !s.getMonth().matches("\\d{4}-(0[1-9]|1[0-2])")) {

            throw new EmployeeException(
                "Month must be in YYYY-MM format."
            );
        }

        // Validate salary amounts
        if (s.getBasic() == null ||
            s.getAllowances() == null ||
            s.getDeductions() == null ||
            s.getBasic().signum() <= 0 ||
            s.getAllowances().signum() < 0 ||
            s.getDeductions().signum() < 0) {

            throw new EmployeeException(
                "Enter valid positive amounts."
            );
        }

        // Calculate net salary
        BigDecimal netSalary = s.getBasic()
                .add(s.getAllowances())
                .subtract(s.getDeductions());

        if (netSalary.signum() < 0) {
            throw new EmployeeException(
                "Deductions cannot exceed earnings."
            );
        }

        s.setNetSalary(netSalary);

        // Save salary
        try {

            dao.add(s);

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                throw new DuplicateSalaryException(
                    "Salary for this month already exists."
                );
            }

            throw new EmployeeException(
                "Unable to save salary.", e
            );

        } catch (Exception e) {

            throw new EmployeeException(
                "Unable to save salary.", e
            );
        }
    }

    @Override
    public List<Salary> find(Integer employeeId)
            throws EmployeeException {

        try {

            return dao.find(employeeId);

        } catch (Exception e) {

            throw new EmployeeException(
                "Unable to fetch salaries.", e
            );
        }
    }

    @Override
    public void delete(int id) throws EmployeeException {

        try {

            if (!dao.delete(id)) {
                throw new EmployeeException(
                    "Salary record not found."
                );
            }

        } catch (EmployeeException e) {

            throw e;

        } catch (Exception e) {

            throw new EmployeeException(
                "Delete failed.", e
            );
        }
    }
}
