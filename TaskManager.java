
import java.util.ArrayList;
import java.time.LocalDate;

public class TaskManager
{
    private ArrayList<Task> tasks = new ArrayList<Task>();
    // 여러 일정 객체를 저장하기 위한 ArrayList를 생성한다.

    public void addTask(Task task)
    {
        tasks.add(task);
        System.out.println("일정이 등록되었습니다.");
    }
    // 새로운 일정 객체를 리스트에 추가한다.

    public void showTasks()
    {
        if(tasks.isEmpty())
        {
            System.out.println("등록된 일정이 없습니다.");
            return;
        }

        for(int i = 0; i < tasks.size(); i++)
        {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }
    // 등록된 모든 일정을 번호와 함께 출력한다.

    public boolean isValidIndex(int index)
    {
        return index >= 0 && index < tasks.size();
    }
    // 입력받은 인덱스가 리스트의 범위에 포함되는지 확인한다.

    public boolean updateTask(int index, Task task)
    {
        if(!isValidIndex(index))
        {
            System.out.println("존재하지 않는 일정입니다.");
            return false;
        }

        task.setCompleted(tasks.get(index).isCompleted());
        tasks.set(index, task);
        System.out.println("일정이 수정되었습니다.");
        return true;
    }
    // 선택한 일정을 수정하고 기존 완료 상태는 유지한다.

    public boolean deleteTask(int index)
    {
        if(!isValidIndex(index))
        {
            System.out.println("존재하지 않는 일정입니다.");
            return false;
        }

        tasks.remove(index);
        System.out.println("일정이 삭제되었습니다.");
        return true;
    }
    // 선택한 일정을 리스트에서 삭제한다.

    public void searchTask(String subject)
    {
        boolean found = false;

        for(int i = 0; i < tasks.size(); i++)
        {
            if(tasks.get(i).getSubject().equalsIgnoreCase(subject))
            {
                System.out.println((i + 1) + ". " + tasks.get(i));
                found = true;
            }
        }

        if(!found)
            System.out.println("해당 과목의 일정이 없습니다.");
    }
    // 입력받은 과목명과 일치하는 일정을 검색한다.

    public void sortByDeadline()
    {
        if(tasks.isEmpty())
        {
            System.out.println("등록된 일정이 없습니다.");
            return;
        }

        ArrayList<Task> sorted = new ArrayList<Task>(tasks);

        for(int i = 0; i < sorted.size() - 1; i++)
        {
            for(int j = i + 1; j < sorted.size(); j++)
            {
                if(sorted.get(i).getDeadline().isAfter(
                        sorted.get(j).getDeadline()))
                {
                    Task temp = sorted.get(i);
                    sorted.set(i, sorted.get(j));
                    sorted.set(j, temp);
                }
            }
        }
        // 마감일을 비교하여 날짜가 빠른 일정부터 정렬한다.

        System.out.println("===== 마감일 순 일정 =====");

        for(int i = 0; i < sorted.size(); i++)
        {
            System.out.println(sorted.get(i));
        }
    }

    public boolean changeStatus(int index)
    {
        if(!isValidIndex(index))
        {
            System.out.println("존재하지 않는 일정입니다.");
            return false;
        }

        Task task = tasks.get(index);
        task.setCompleted(!task.isCompleted());

        System.out.println("완료 상태가 변경되었습니다.");
        return true;
    }
    // 선택한 일정의 완료 상태를 반대로 변경한다.

    public void showStatistics()
    {
        int total = tasks.size();
        int completed = 0;
        int overdue = 0;

        for(int i = 0; i < tasks.size(); i++)
        {
            Task task = tasks.get(i);

            if(task.isCompleted())
                completed++;
            else if(task.getDeadline().isBefore(LocalDate.now()))
                overdue++;
        }
        // 완료된 일정과 마감일이 지난 미완료 일정을 계산한다.

        int incomplete = total - completed;
        double rate = 0.0;

        if(total != 0)
            rate = (double) completed / total * 100;

        // 전체 일정에 대한 완료율을 계산한다.

        System.out.println("===== 학업 진행률 =====");
        System.out.println("전체 일정: " + total + "개");
        System.out.println("완료 일정: " + completed + "개");
        System.out.println("미완료 일정: " + incomplete + "개");
        System.out.println("마감 초과 일정: " + overdue + "개");
        System.out.printf("전체 완료율: %.2f%%\n", rate);
    }

    public void recommendTasks()
    {
        ArrayList<Task> recommended = new ArrayList<Task>();

        for(int i = 0; i < tasks.size(); i++)
        {
            if(!tasks.get(i).isCompleted())
                recommended.add(tasks.get(i));
        }
        // 완료되지 않은 일정만 추천 리스트에 추가한다.

        if(recommended.isEmpty())
        {
            System.out.println("추천할 미완료 일정이 없습니다.");
            return;
        }

        for(int i = 0; i < recommended.size() - 1; i++)
        {
            for(int j = i + 1; j < recommended.size(); j++)
            {
                Task a = recommended.get(i);
                Task b = recommended.get(j);

                if(a.getPriorityScore() < b.getPriorityScore()
                    || (a.getPriorityScore() == b.getPriorityScore()
                    && a.getDeadline().isAfter(b.getDeadline())))
                {
                    recommended.set(i, b);
                    recommended.set(j, a);
                }
            }
        }
        // 우선순위 점수가 높은 순서대로 일정을 정렬한다.
        // 점수가 같으면 마감일이 빠른 일정을 우선한다.

        System.out.println("===== 우선순위 추천 =====");

        for(int i = 0; i < recommended.size(); i++)
        {
            Task task = recommended.get(i);

            System.out.println((i + 1) + "순위: " + task);
            System.out.println("우선순위 점수: "
                    + task.getPriorityScore() + "/8점");
        }
    }

    public ArrayList<Task> getTasks()
    {
        return new ArrayList<Task>(tasks);
    }
    // 파일 저장에 사용할 일정 목록의 복사본을 반환한다.

    public void setTasks(ArrayList<Task> tasks)
    {
        this.tasks = new ArrayList<Task>(tasks);
    }
    // 파일에서 불러온 일정 목록을 저장한다.
}