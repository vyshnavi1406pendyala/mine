package com.mineops.main;
import java.time.LocalDate;
import java.util.Scanner;

import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;

import com.mineops.dao.*;
import com.mineops.entity.*;
public class MainApp {

	public static void main(String[] args) throws SecurityException, RollbackException, HeuristicMixedException, HeuristicRollbackException, SystemException {
		Scanner sc = new Scanner(System.in);

        MineSiteDAO mineDAO = new MineSiteDAO();
        EquipmentDAO equipmentDAO = new EquipmentDAO();
        WorkerDAO workerDAO = new WorkerDAO();
        ShiftLogDAO shiftDAO = new ShiftLogDAO();
        ProductionLogDAO productionDAO = new ProductionLogDAO();
        EquipmentUsageDAO usageDAO = new EquipmentUsageDAO();
        SafetyIncidentDAO incidentDAO = new SafetyIncidentDAO();

        while (true) {

            System.out.println("\n===== MineOps Lite Menu =====");
            System.out.println("1. Register Mine Site");
            System.out.println("2. Update Mine Status");
            System.out.println("3. Register Equipment");
            System.out.println("4. Transfer Equipment");
            System.out.println("5. Register Worker");
            System.out.println("6. Create Shift Log");
            System.out.println("7. Record Daily Production");
            System.out.println("8. Record Equipment Usage");
            System.out.println("9. Report Safety Incident");
            System.out.println("10. Close Safety Incident");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                // UC-CRUD-01
                case 1:
                    MineSite mine = new MineSite();
                    System.out.print("MineId: ");
                    mine.setMineId(sc.nextInt());
                    System.out.print("Name: ");
                    mine.setName(sc.next());
                    System.out.print("Location: ");
                    mine.setLocation(sc.next());
                    System.out.print("Status (ACTIVE/INACTIVE): ");
                    mine.setStatus(sc.next());

                    System.out.println(
                        mineDAO.registerMine(mine)
                        ? "Mine Site Registered"
                        : "MineId already exists"
                    );
                    break;

                // UC-CRUD-02
                case 2:
                    System.out.print("MineId: ");
                    int mid = sc.nextInt();
                    System.out.print("New Status (ACTIVE/INACTIVE): ");
                    String status = sc.next();

                    System.out.println(
                        mineDAO.updateMineStatus(mid, status)
                        ? "Mine Status Updated"
                        : "Mine not found"
                    );
                    break;

                // UC-CRUD-03
                case 3:
                    Equipment eq = new Equipment();
                    System.out.print("EquipmentId: ");
                    eq.setEquipmentId(sc.nextInt());
                    System.out.print("MineId: ");
                    eq.setMineId(sc.nextInt());
                    System.out.print("Name: ");
                    eq.setName(sc.next());
                    System.out.print("Type: ");
                    eq.setType(sc.next());
                    System.out.print("Status: ");
                    eq.setStatus(sc.next());
                    System.out.print("Purchase Date (yyyy-mm-dd): ");
                    eq.setPurchaseDate(LocalDate.parse(sc.next()));

                    equipmentDAO.registerEquipment(eq);
                    System.out.println("Equipment Registered");
                    break;

                // UC-CRUD-04
                case 4:
                    System.out.print("EquipmentId: ");
                    int eid = sc.nextInt();
                    System.out.print("New MineId: ");
                    int newMine = sc.nextInt();

                    System.out.println(
                        equipmentDAO.transferEquipment(eid, newMine)
                        ? "Equipment Transferred"
                        : "Equipment not found"
                    );
                    break;

                // UC-CRUD-05
                case 5:
                    Worker w = new Worker();
                    System.out.print("WorkerId: ");
                    w.setWorkerId(sc.nextInt());
                    System.out.print("MineId: ");
                    w.setMineId(sc.nextInt());
                    System.out.print("Name: ");
                    w.setName(sc.next());
                    System.out.print("Role: ");
                    w.setRole(sc.next());
                    System.out.print("Phone: ");
                    w.setPhone(sc.next());

                    workerDAO.registerWorker(w);
                    System.out.println("Worker Registered");
                    break;

                // UC-CRUD-06
                case 6:
                    ShiftLog sl = new ShiftLog();
                    System.out.print("ShiftId: ");
                    sl.setShiftId(sc.nextInt());
                    System.out.print("MineId: ");
                    sl.setMineId(sc.nextInt());
                    System.out.print("Shift Date (yyyy-mm-dd): ");
                    sl.setShiftDate(LocalDate.parse(sc.next()));
                    System.out.print("Shift Type (DAY/NIGHT): ");
                    sl.setShiftType(sc.next());
                    System.out.print("SupervisorId: ");
                    sl.setSupervisorId(sc.nextInt());

                    System.out.println(
                        shiftDAO.createShift(sl)
                        ? "Shift Log Created"
                        : "Duplicate ShiftId"
                    );
                    break;

                // UC-CRUD-07
                case 7:
                    ProductionLog pl = new ProductionLog();
                    System.out.print("ProductionId: ");
                    pl.setProdId(sc.nextInt());
                    System.out.print("MineId: ");
                    pl.setMineId(sc.nextInt());
                    System.out.print("Log Date (yyyy-mm-dd): ");
                    pl.setLogDate(LocalDate.parse(sc.next()));
                    System.out.print("Tonnes: ");
                    pl.setTonnes(sc.nextDouble());
                    System.out.print("Grade: ");
                    pl.setGrade(sc.nextDouble());
                    System.out.print("ShiftId (0 if none): ");
                    int sid = sc.nextInt();
                    pl.setShiftId(sid == 0 ? null : sid);

                    System.out.println(
                        productionDAO.recordProduction(pl)
                        ? "Production Recorded"
                        : "Invalid Production Data"
                    );
                    break;

                // UC-CRUD-08
                case 8:
                    EquipmentUsage eu = new EquipmentUsage();
                    System.out.print("UsageId: ");
                    eu.setUsageId(sc.nextInt());
                    System.out.print("MineId: ");
                    eu.setMineId(sc.nextInt());
                    System.out.print("EquipmentId: ");
                    eu.setEquipmentId(sc.nextInt());
                    System.out.print("Usage Date (yyyy-mm-dd): ");
                    eu.setUsageDate(LocalDate.parse(sc.next()));
                    System.out.print("Running Hours: ");
                    eu.setRunningHours(sc.nextDouble());
                    System.out.print("Breakdown (Y/N): ");
                    eu.setBreakdown(sc.next());
                    System.out.print("Downtime Hours: ");
                    eu.setDowntimeHours(sc.nextDouble());

                    usageDAO.recordUsage(eu);
                    System.out.println("Equipment Usage Recorded");
                    break;

                // UC-CRUD-09
                case 9:
                    SafetyIncident si = new SafetyIncident();
                    System.out.print("IncidentId: ");
                    si.setIncidentId(sc.nextInt());
                    System.out.print("MineId: ");
                    si.setMineId(sc.nextInt());
                    System.out.print("Incident Date (yyyy-mm-dd): ");
                    si.setIncidentDate(LocalDate.parse(sc.next()));
                    System.out.print("Type: ");
                    si.setType(sc.next());
                    System.out.print("Severity (1-5): ");
                    si.setSeverity(sc.nextInt());
                    System.out.print("Cost: ");
                    si.setCost(sc.nextDouble());

                    System.out.println(
                        incidentDAO.reportIncident(si)
                        ? "Incident Reported (OPEN)"
                        : "Invalid Severity"
                    );
                    break;

                // UC-CRUD-10
                case 10:
                    System.out.print("IncidentId: ");
                    int incId = sc.nextInt();

                    System.out.println(
                        incidentDAO.closeIncident(incId)
                        ? "Incident Closed"
                        : "Incident not found / already closed"
                    );
                    break;

                case 0:
                    System.out.println("Exiting MineOps Lite...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}