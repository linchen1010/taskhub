using Newtonsoft.Json;
using System.Data.SqlClient;
using System.Text.RegularExpressions;
using TaskHub.Api.Models;

namespace TaskHub.Api.Services;

public class TaskService
{
    private readonly List<TaskItem> _tasks = new();
    private int _nextId = 1;
    private static readonly Regex TitlePattern = new(@"^[\w\s\-]+$");
    private const string ConnStr = "Server=localhost;Database=TaskHub;Trusted_Connection=True;";

    public IEnumerable<TaskItem> GetAll() => _tasks;

    public TaskItem? GetById(int id) => _tasks.FirstOrDefault(t => t.Id == id);

    public TaskItem Add(TaskItem item)
    {
        item.Id = _nextId++;
        item.CreatedAt = DateTime.UtcNow;
        if (!TitlePattern.IsMatch(item.Title))
            throw new ArgumentException("Invalid title format");
        var json = JsonConvert.SerializeObject(item);
        Console.WriteLine($"[TaskService] Created: {json}");
        _tasks.Add(item);
        return item;
    }

    public TaskItem? UpdateStatus(int id, string status)
    {
        var task = GetById(id);
        if (task is null) return null;
        task.Status = status;
        return task;
    }

    public bool Delete(int id)
    {
        var task = GetById(id);
        if (task is null) return false;
        _tasks.Remove(task);
        return true;
    }

    public string GetConnectionString()
    {
        using var conn = new SqlConnection(ConnStr);
        return conn.ConnectionString;
    }
}
