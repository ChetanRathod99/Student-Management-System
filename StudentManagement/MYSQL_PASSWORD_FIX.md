# Fix MySQL Password Error

## Error Message
```
Access denied for user 'root'@'localhost' (using password: YES)
```

## Solution Options

### Option 1: Update Password in hibernate.cfg.xml (Recommended)

1. **Find your actual MySQL root password**
   - Check if you remember your MySQL root password
   - Or check your MySQL installation notes

2. **Update the password in `src/main/resources/hibernate.cfg.xml`**
   - Line 9: Change `<property name="hibernate.connection.password">database@123</property>`
   - Replace `database@123` with your actual MySQL root password

### Option 2: Reset MySQL Root Password

If you forgot your MySQL password, reset it:

**For Windows (Command Prompt as Administrator):**

1. Stop MySQL service:
   ```cmd
   net stop MySQL80
   ```
   (Replace `MySQL80` with your MySQL service name)

2. Start MySQL in safe mode:
   ```cmd
   mysqld --skip-grant-tables --console
   ```

3. Open another Command Prompt and connect:
   ```cmd
   mysql -u root
   ```

4. Reset password:
   ```sql
   USE mysql;
   UPDATE user SET authentication_string=PASSWORD('database@123') WHERE User='root';
   FLUSH PRIVILEGES;
   EXIT;
   ```

5. Stop the safe mode MySQL and restart normally

**For MySQL 8.0+ (Newer method):**
```sql
ALTER USER 'root'@'localhost' IDENTIFIED BY 'database@123';
FLUSH PRIVILEGES;
```

### Option 3: Verify Current Password

Test your MySQL connection manually:

1. Open Command Prompt
2. Try to connect:
   ```cmd
   mysql -u root -p
   ```
3. Enter your password when prompted
4. If it works, use that password in `hibernate.cfg.xml`
5. If it doesn't work, you need to reset the password (Option 2)

### Option 4: Create a New MySQL User (Alternative)

Instead of using root, create a dedicated user:

1. Connect to MySQL as root:
   ```cmd
   mysql -u root -p
   ```

2. Create new user and database:
   ```sql
   CREATE DATABASE student_db;
   CREATE USER 'studentuser'@'localhost' IDENTIFIED BY 'studentpass123';
   GRANT ALL PRIVILEGES ON student_db.* TO 'studentuser'@'localhost';
   FLUSH PRIVILEGES;
   EXIT;
   ```

3. Update `hibernate.cfg.xml`:
   ```xml
   <property name="hibernate.connection.username">studentuser</property>
   <property name="hibernate.connection.password">studentpass123</property>
   ```

## Quick Check

**To verify your MySQL is running:**
```cmd
mysql -u root -p
```

If this command works with a password, use that same password in `hibernate.cfg.xml`.

## Current Configuration

The file currently has:
- Username: `root`
- Password: `database@123`

**Update line 9 in `src/main/resources/hibernate.cfg.xml` with your correct MySQL password.**

