# Job Application Tracker — Java & JDBC

A console application for tracking job applications in PostgreSQL. It uses the DAO pattern to keep persistence logic separate from the menu interface.

## Features

- Add applications with company, position, status and application date
- Update status and delete by ID
- List applications
- View total applications and counts by Applied, Interviewing, Selected and Rejected

## Technology

Java (JDK 17 recommended), JDBC, PostgreSQL, bundled PostgreSQL JDBC driver, IntelliJ IDEA or command line.

## Database preparation

Create your own PostgreSQL database, configure local connection settings in `src/util/DBConnection.java`, and create a table matching the DAO queries:

```sql
CREATE TABLE jobs (
  id SERIAL PRIMARY KEY,
  company_name VARCHAR(255) NOT NULL,
  position VARCHAR(255) NOT NULL,
  status VARCHAR(50) NOT NULL,
  applied_date DATE NOT NULL
);
```

Never commit real database credentials.

## Run

```sh
git clone https://github.com/lokeshkumarrongali/JobApplicationTracker.git
cd JobApplicationTracker
mkdir -p out
javac -cp 'lib/*' -d out $(find src -name '*.java')
java -cp 'out:lib/*' Main
```

On Windows use `;` instead of `:` in the runtime classpath, or configure `lib/postgresql-42.7.8.jar` as a library in IntelliJ and run `Main`.

## Project structure

- `src/Main.java` — interactive menu
- `src/model/Job.java` — domain model
- `src/dao/JobDAO.java` and `JobDAOImpl.java` — CRUD and analytics queries
- `src/util/DBConnection.java` — JDBC configuration
- `lib/` — JDBC driver
