# Health + Gym Management (Java + Swing + SQLite)

A simple desktop DBMS project for managing gym membership plans and members.

## Features
- **Dashboard**: View statistics for members registered this week/month and expired plans
- **Members**: search/list, add, update, delete
- **Membership Plans**: search/list, add, update, delete
- **SQLite database** auto-initialized on first run (`health_gym.db` in app folder)
- **Pre-loaded Plans**: Annual (12 months, ₹10,000) and Half-Yearly (6 months, ₹5,500)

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

## Seed Data
- Default plans are automatically created:
  - **Annual**: 12 months, ₹10,000
  - **Half-Yearly**: 6 months, ₹5,500

## Project Structure
```
src/
  main/
    java/
      com/gym/
        App.java
        db/Database.java
        model/{Member, MembershipPlan}.java
        dao/{MemberDao, PlanDao, StatsDao}.java
        dao/impl/{MemberDaoImpl, PlanDaoImpl, StatsDaoImpl}.java
        ui/{DashboardPanel, MembersPanel, PlansPanel}.java
```

## Notes
- Database file is created in the working directory.
- Date format for start/end is `YYYY-MM-DD`.
- You can extend with trainers, classes, attendance, and payment receipts similarly.
