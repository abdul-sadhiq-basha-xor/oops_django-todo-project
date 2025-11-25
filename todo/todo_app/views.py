from django.shortcuts import render, redirect, get_object_or_404
from .models import Task
from .forms import TaskForm

# Home (Read + Create)
def home(request):
    tasks = Task.objects.all()

    if request.method == 'POST':
        form = TaskForm(request.POST)
        if form.is_valid():
            form.save()
            return redirect('home')
    else:
        form = TaskForm()

    return render(request, 'todo_app/home.html', {'tasks': tasks, 'form': form})

# Update
def update_task(request, id):
    task = get_object_or_404(Task, id=id)
    form = TaskForm(request.POST or None, instance=task)

    if form.is_valid():
        form.save()
        return redirect('home')

    return render(request, 'todo_app/update.html', {'form': form})

# Delete
def delete_task(request, id):
    task = get_object_or_404(Task, id=id)
    task.delete()
    return redirect('home')
