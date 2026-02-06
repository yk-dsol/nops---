@echo off

netsh advfirewall firewall delete rule name="javaw"
netsh advfirewall firewall add rule name="javaw" dir=in action=allow program="C:\jdk1.8.0_121\bin\javaw.exe" enable=yes