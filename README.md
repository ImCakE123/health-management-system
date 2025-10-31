# Health + Gym Management (Java + Swing + SQLite)

A simple desktop DBMS project for managing gym membership plans and members.

## Features
- Members: search/list, add, update, delete
- Membership Plans: search/list, add, update, delete
- SQLite database auto-initialized on first run (`health_gym.db` in app folder)

## Tech Stack
- Java 17
- Swing with FlatLaf
- SQLite (via `sqlite-jdbc`)
- Maven

## Run
1. Ensure Java 17+ and Maven are installed and on PATH.
2. In the project directory:

```bash
mvn clean package
java -cp target/health-gym-manager-1.0.0.jar;target/lib/* com.gym.App
```

On PowerShell (Windows):
```powershell
mvn clean package
java -cp "target/health-gym-manager-1.0.0.jar;target/lib/*" com.gym.App
```

## Seed Data (optional)
- Create a few plans first (e.g., Basic 1m ₹1000, Standard 3m ₹2500, Annual 12m ₹9000).
- Then add members and assign them to plans.

## Project Structure
```
src/
  main/
    java/
      com/gym/
        App.java
        db/Database.java
        model/{Member, MembershipPlan}.java
        dao/{MemberDao, PlanDao}.java
        dao/impl/{MemberDaoImpl, PlanDaoImpl}.java
        ui/{MembersPanel, PlansPanel}.java
```

## Notes
- Database file is created in the working directory.
- Date format for start/end is `YYYY-MM-DD`.
- You can extend with trainers, classes, attendance, and payment receipts similarly.
