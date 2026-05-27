package xuatsac01_quanlynhanvien;

import xuatsac01_quanlynhanvien.entity.Employee;
import xuatsac01_quanlynhanvien.entity.Project;
import xuatsac01_quanlynhanvien.manager.Management;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Management management = new Management();

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Them nhan vien");
            System.out.println("2. Them du an");
            System.out.println("3. Gan nhan vien vao du an");
            System.out.println("4. Hien thi nhan vien va du an");
            System.out.println("5. Cap nhat luong nhan vien");
            System.out.println("0. Thoat");

            System.out.print("Nhap lua chon: ");

            try {

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:

                        try {

                            System.out.println(
                                    "\n=== THEM NHAN VIEN ==="
                            );

                            System.out.print("Nhap ten: ");
                            String name = sc.nextLine();

                            if (name.isBlank()) {
                                throw new Exception(
                                        "Ten khong duoc rong!"
                                );
                            }

                            System.out.print("Nhap phong ban: ");
                            String department = sc.nextLine();

                            System.out.print("Nhap luong: ");
                            double salary =
                                    Double.parseDouble(sc.nextLine());

                            Employee employee =
                                    new Employee(
                                            name,
                                            department,
                                            salary
                                    );

                            boolean result =
                                    management.addEmployee(employee);

                            if (result) {

                                System.out.println(
                                        "Them nhan vien thanh cong!"
                                );

                            } else {

                                System.out.println(
                                        "Them nhan vien that bai!"
                                );
                            }

                        } catch (Exception e) {

                            System.out.println(e.getMessage());
                        }

                        break;

                    case 2:

                        try {

                            System.out.println(
                                    "\n=== THEM DU AN ==="
                            );

                            System.out.print("Nhap ten du an: ");
                            String projectName = sc.nextLine();

                            System.out.print("Nhap ngan sach: ");

                            double budget =
                                    Double.parseDouble(sc.nextLine());

                            Project project =
                                    new Project(projectName, budget);

                            boolean result =
                                    management.addProject(project);

                            if (result) {

                                System.out.println(
                                        "Them du an thanh cong!"
                                );

                            } else {

                                System.out.println(
                                        "Them du an that bai!"
                                );
                            }

                        } catch (Exception e) {

                            System.out.println(e.getMessage());
                        }

                        break;

                    case 3:

                        try {

                            System.out.println(
                                    "\n=== GAN NHAN VIEN VAO DU AN ==="
                            );

                            System.out.print("Nhap ID nhan vien: ");
                            int employeeId =
                                    Integer.parseInt(sc.nextLine());

                            System.out.print("Nhap ID du an: ");
                            int projectId =
                                    Integer.parseInt(sc.nextLine());

                            System.out.print("Nhap vai tro: ");
                            String role = sc.nextLine();

                            boolean result =
                                    management.assignEmployeeToProject(
                                            employeeId,
                                            projectId,
                                            role
                                    );

                            if (result) {

                                System.out.println(
                                        "Gan thanh cong!"
                                );

                            } else {

                                System.out.println(
                                        "Gan that bai!"
                                );
                            }

                        } catch (Exception e) {

                            System.out.println(e.getMessage());
                        }

                        break;

                    case 4:

                        System.out.println(
                                "\n=== DANH SACH NHAN VIEN & DU AN ==="
                        );

                        management.listEmployeesAndProjects();

                        break;

                    case 5:

                        try {

                            System.out.println(
                                    "\n=== CAP NHAT LUONG ==="
                            );

                            System.out.print("Nhap ID nhan vien: ");

                            int employeeId =
                                    Integer.parseInt(sc.nextLine());

                            System.out.print("Nhap luong moi: ");

                            double salary =
                                    Double.parseDouble(sc.nextLine());

                            boolean result =
                                    management.updateEmployeeSalary(
                                            employeeId,
                                            salary
                                    );

                            if (result) {

                                System.out.println(
                                        "Cap nhat thanh cong!"
                                );

                            } else {

                                System.out.println(
                                        "Cap nhat that bai!"
                                );
                            }

                        } catch (Exception e) {

                            System.out.println(e.getMessage());
                        }

                        break;

                    case 0:

                        System.out.println(
                                "Thoat chuong trinh..."
                        );

                        break;

                    default:

                        System.out.println(
                                "Lua chon khong hop le!"
                        );
                }

            } catch (NumberFormatException e) {

                System.out.println("Vui long nhap so!");
                choice = -1;
            }

        } while (choice != 0);

        sc.close();
    }
}