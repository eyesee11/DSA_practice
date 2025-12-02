# Create bin directory
New-Item -ItemType Directory -Force -Path bin | Out-Null

Write-Host "=" * 60 -ForegroundColor Cyan
Write-Host "  Advanced DSA - Compiling All Modules" -ForegroundColor Cyan
Write-Host "=" * 60 -ForegroundColor Cyan

# Compile all Java files
Write-Host "`n📦 Compiling utilities..." -ForegroundColor Yellow
javac -d bin -sourcepath src src/utils/*.java

Write-Host "📦 Compiling Module 1: Time & Space Complexity..." -ForegroundColor Yellow
javac -d bin -sourcepath src src/module1/*.java

Write-Host "📦 Compiling Module 2: Problem Solving Techniques..." -ForegroundColor Yellow
javac -d bin -sourcepath src src/module2/*.java

Write-Host "📦 Compiling Module 3: Backtracking..." -ForegroundColor Yellow
javac -d bin -sourcepath src src/module3/*.java

Write-Host "📦 Compiling Module 4: Trees..." -ForegroundColor Yellow
javac -d bin -sourcepath src src/module4/*.java

Write-Host "📦 Compiling Module 5: Heaps..." -ForegroundColor Yellow
javac -d bin -sourcepath src src/module5/*.java

Write-Host "📦 Compiling Module 6: Greedy & DP..." -ForegroundColor Yellow
javac -d bin -sourcepath src src/module6/*.java

Write-Host "📦 Compiling Module 8: Graphs..." -ForegroundColor Yellow
javac -d bin -sourcepath src src/module8/*.java

Write-Host "📦 Compiling Module 9: Hashing..." -ForegroundColor Yellow
javac -d bin -sourcepath src src/module9/*.java

Write-Host "`n✅ Compilation Complete!" -ForegroundColor Green
Write-Host "`n📚 To run a module:" -ForegroundColor Cyan
Write-Host "   java -cp bin module1.TimeSpaceComplexity" -ForegroundColor White
Write-Host "   java -cp bin module2.ProblemSolvingTechniques" -ForegroundColor White
Write-Host "   java -cp bin module3.Backtracking" -ForegroundColor White
Write-Host "   ... and so on`n" -ForegroundColor White
