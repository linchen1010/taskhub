# TaskHub

TaskHub is a toy task management system with a C# ASP.NET Core API backend and a Java Maven worker service. It is intended for demo and SBOM scanning purposes only — do not use in production.

## Build

```bash
dotnet build api/
mvn package -f worker/pom.xml
```
