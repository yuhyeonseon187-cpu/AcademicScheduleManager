
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Task
{
    private String subject;
    private String title;
    private String type;
    private LocalDate deadline;
    private int importance;
    private boolean completed;
    // 개별 일정의 정보를 저장하는 필드이다.

    public Task(String subject, String title, String type,
                LocalDate deadline, int importance, boolean completed)
    {
        this.subject = subject;
        this.title = title;
        this.type = type;
        this.deadline = deadline;
        this.importance = importance;
        this.completed = completed;
        // 생성자를 통해 일정의 정보를 초기화한다.
    }

    public String getSubject()
    {
        return subject;
    }

    public String getTitle()
    {
        return title;
    }

    public String getType()
    {
        return type;
    }

    public LocalDate getDeadline()
    {
        return deadline;
    }

    public int getImportance()
    {
        return importance;
    }

    public boolean isCompleted()
    {
        return completed;
    }

    // 각 필드에 저장된 정보를 반환하는 메소드이다.

    public void setSubject(String subject)
    {
        this.subject = subject;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public void setType(String type)
    {
        this.type = type;
    }

    public void setDeadline(LocalDate deadline)
    {
        this.deadline = deadline;
    }

    public void setImportance(int importance)
    {
        this.importance = importance;
    }

    public void setCompleted(boolean completed)
    {
        this.completed = completed;
    }

    // 기존 일정의 정보를 수정하는 메소드이다.

    public long getRemainingDays()
    {
        return ChronoUnit.DAYS.between(LocalDate.now(), deadline);
        // 현재 날짜부터 마감일까지 남은 일수를 반환한다.
    }

    public int getPriorityScore()
    {
        long days = getRemainingDays();
        int urgency;

        if(days <= 0)
            urgency = 5;
        else if(days <= 3)
            urgency = 4;
        else if(days <= 7)
            urgency = 3;
        else if(days <= 14)
            urgency = 2;
        else
            urgency = 1;

        // 마감일까지 남은 기간에 따라 긴급도를 결정한다.

        return urgency + importance;
        // 긴급도와 중요도를 합하여 우선순위 점수를 반환한다.
    }

    @Override
    public String toString()
    {
        String status;
        String dDay;
        String level;

        if(completed)
            status = "완료";
        else
            status = "미완료";

        long days = getRemainingDays();

        if(days == 0)
            dDay = "D-DAY";
        else if(days > 0)
            dDay = "D-" + days;
        else
            dDay = "D+" + (-days);

        if(importance == 3)
            level = "상";
        else if(importance == 2)
            level = "중";
        else
            level = "하";

        // 일정의 상태, 남은 기간, 중요도를 문자열로 변환한다.

        return "[" + status + "] " + subject + " | " + title
                + " | " + type + " | " + deadline
                + " (" + dDay + ") | 중요도: " + level;
    }
}