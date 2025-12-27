# Stock Management System

Simple stock management system made with Java Swing and MySQL.

## Setup

1. Create database:
```sql
mysql -u root -p < database/database_schema.sql
```

2. Update database password if needed in `src/com/univ/DB/DBConfig.java`

3. Run:
```
run.bat
```

## Features
- Add products
- Add customers
- Purchase tracking
- Stock management

## Requirements
- Java 11+
- MySQL
