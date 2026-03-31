#!/bin/bash
set -e

git init
git add .
git commit -m "Initial commit - test automation suite" || true
git branch -M main
git remote remove origin 2>/dev/null || true
git remote add origin https://github.com/sathiyakumGH/TestAutomation.git
git push -u origin main
