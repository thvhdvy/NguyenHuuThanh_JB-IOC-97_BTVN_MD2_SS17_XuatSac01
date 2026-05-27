package xuatsac01_quanlynhanvien.manager;

import xuatsac01_quanlynhanvien.entity.Employee;
import xuatsac01_quanlynhanvien.entity.Project;
import config.ConnectionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Management {

    // THEM NHAN VIEN
    public boolean addEmployee(Employee employee) {

        String checkSql =
                "SELECT * FROM employees WHERE name = ?";

        String insertSql =
                """
                INSERT INTO employees(name, department, salary)
                VALUES (?, ?, ?)
                """;

        try (Connection conn = ConnectionDB.openConnection()) {

            PreparedStatement checkStmt =
                    conn.prepareStatement(checkSql);

            checkStmt.setString(1, employee.getName());

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {

                System.out.println("Nhan vien da ton tai!");
                return false;
            }

            PreparedStatement insertStmt =
                    conn.prepareStatement(insertSql);

            insertStmt.setString(1, employee.getName());
            insertStmt.setString(2, employee.getDepartment());
            insertStmt.setDouble(3, employee.getSalary());

            int rows = insertStmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // THEM DU AN
    public boolean addProject(Project project) {

        String checkSql =
                "SELECT * FROM projects WHERE name = ?";

        String insertSql =
                """
                INSERT INTO projects(name, budget)
                VALUES (?, ?)
                """;

        try (Connection conn = ConnectionDB.openConnection()) {

            PreparedStatement checkStmt =
                    conn.prepareStatement(checkSql);

            checkStmt.setString(1, project.getName());

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {

                System.out.println("Du an da ton tai!");
                return false;
            }

            PreparedStatement insertStmt =
                    conn.prepareStatement(insertSql);

            insertStmt.setString(1, project.getName());
            insertStmt.setDouble(2, project.getBudget());

            int rows = insertStmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // GAN NHAN VIEN VAO DU AN
    public boolean assignEmployeeToProject(
            int employeeId,
            int projectId,
            String role
    ) {

        String checkEmployee =
                "SELECT * FROM employees WHERE id = ?";

        String checkProject =
                "SELECT * FROM projects WHERE id = ?";

        String insertSql =
                """
                INSERT INTO assignments(employee_id,
                                        project_id,
                                        role)
                VALUES (?, ?, ?)
                """;

        try (Connection conn = ConnectionDB.openConnection()) {

            PreparedStatement empStmt =
                    conn.prepareStatement(checkEmployee);

            empStmt.setInt(1, employeeId);

            ResultSet empRs = empStmt.executeQuery();

            if (!empRs.next()) {

                System.out.println("Nhan vien khong ton tai!");
                return false;
            }

            PreparedStatement proStmt =
                    conn.prepareStatement(checkProject);

            proStmt.setInt(1, projectId);

            ResultSet proRs = proStmt.executeQuery();

            if (!proRs.next()) {

                System.out.println("Du an khong ton tai!");
                return false;
            }

            PreparedStatement insertStmt =
                    conn.prepareStatement(insertSql);

            insertStmt.setInt(1, employeeId);
            insertStmt.setInt(2, projectId);
            insertStmt.setString(3, role);

            int rows = insertStmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // HIEN THI NHAN VIEN & DU AN
    public void listEmployeesAndProjects() {

        String sql =
                """
                SELECT e.id,
                       e.name AS employee_name,
                       p.name AS project_name,
                       a.role
                       
                FROM assignments a
                
                JOIN employees e
                ON a.employee_id = e.id
                
                JOIN projects p
                ON a.project_id = p.id
                
                ORDER BY e.id
                """;

        try (Connection conn = ConnectionDB.openConnection()) {

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id")
                                + " | "
                                + rs.getString("employee_name")
                                + " | "
                                + rs.getString("project_name")
                                + " | "
                                + rs.getString("role")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // CAP NHAT LUONG
    public boolean updateEmployeeSalary(
            int employeeId,
            double newSalary
    ) {

        String checkSql =
                "SELECT * FROM employees WHERE id = ?";

        String updateSql =
                """
                UPDATE employees
                SET salary = ?
                WHERE id = ?
                """;

        try (Connection conn = ConnectionDB.openConnection()) {

            PreparedStatement checkStmt =
                    conn.prepareStatement(checkSql);

            checkStmt.setInt(1, employeeId);

            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {

                System.out.println("Nhan vien khong ton tai!");
                return false;
            }

            PreparedStatement updateStmt =
                    conn.prepareStatement(updateSql);

            updateStmt.setDouble(1, newSalary);
            updateStmt.setInt(2, employeeId);

            int rows = updateStmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}