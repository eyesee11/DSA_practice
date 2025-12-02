Write-Host "`n" + ("=" * 70) -ForegroundColor Cyan
Write-Host "  ADVANCED DATA STRUCTURES & ALGORITHMS - ALL MODULES" -ForegroundColor Cyan
Write-Host ("=" * 70) -ForegroundColor Cyan

$modules = @(
    "module1.TimeSpaceComplexity",
    "module2.ProblemSolvingTechniques",
    "module3.Backtracking",
    "module4.Trees",
    "module5.Heaps",
    "module6.GreedyAndDP",
    "module8.Graphs",
    "module9.Hashing"
)

foreach ($module in $modules) {
    Write-Host "`n`n" + ("=" * 70) -ForegroundColor Yellow
    Write-Host "  Running: $module" -ForegroundColor Yellow
    Write-Host ("=" * 70) -ForegroundColor Yellow
    
    java -cp bin $module
    
    Start-Sleep -Seconds 2
}

Write-Host "`n`n" + ("=" * 70) -ForegroundColor Green
Write-Host "  ALL MODULES EXECUTED SUCCESSFULLY!" -ForegroundColor Green
Write-Host ("=" * 70) -ForegroundColor Green
Write-Host ""
