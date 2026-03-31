@echo off
git init
git add .
git commit -m "Initial commit - test automation suite"
git branch -M main
git remote remove origin 2>nul
git remote add origin https://github.com/sathiyakumGH/TestAutomation.git
git push -u origin main
pause
