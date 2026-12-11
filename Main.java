
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.io.IOException;

public class Main
{
    private Scanner scanner = new Scanner(System.in);
    private TaskManager manager = new TaskManager();
    private FileManager fileManager = new FileManager();
    // 사용자 입력, 일정 관리, 파일 입출력을 위한 객체를 생성한다.

    public static void main(String[] args)
    {
        Main app = new Main();
        app.run();
    }
    // 프로그램 실행을 시작하는 main 메소드이다.

    public void run()
    {
        try
        {
            manager.setTasks(fileManager.loadTasks());
        }
        catch(IOException e)
        {
            System.out.println("일정 파일을 불러올 수 없습니다.");
            System.out.println("파일을 확인한 후 다시 실행해 주세요.");
            return;
        }
        // 프로그램 시작 시 기존에 저장된 일정을 불러온다.

        while(true)
        {
            showMenu();

            int menu = inputNumber("메뉴를 선택하세요 >> ", 0, 9);

            switch(menu)
            {
                case 1:
                    manager.addTask(inputTask());
                    saveData();
                    break;

                case 2:
                    manager.showTasks();
                    break;

                case 3:
                    updateTask();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    searchTask();
                    break;

                case 6:
                    manager.sortByDeadline();
                    break;

                case 7:
                    changeStatus();
                    break;

                case 8:
                    manager.showStatistics();
                    break;

                case 9:
                    manager.recommendTasks();
                    break;

                case 0:
                    saveData();
                    System.out.println("프로그램을 종료합니다.");
                    scanner.close();
                    return;
            }
        }
    }
    // 사용자가 선택한 메뉴에 따라 해당 기능을 실행한다.

    public void showMenu()
    {
        System.out.println("\n========================================");
        System.out.println("     대학생 학업 일정 관리 시스템");
        System.out.println("========================================");
        System.out.println("1. 일정 등록");
        System.out.println("2. 전체 일정 조회");
        System.out.println("3. 일정 수정");
        System.out.println("4. 일정 삭제");
        System.out.println("5. 과목별 일정 검색");
        System.out.println("6. 마감일 순 정렬");
        System.out.println("7. 완료 상태 변경");
        System.out.println("8. 학업 진행률 조회");
        System.out.println("9. 우선순위 추천");
        System.out.println("0. 저장 및 종료");
        System.out.println("========================================");
    }
    // 프로그램의 메인 메뉴를 출력한다.

    public int inputNumber(String message, int min, int max)
    {
        while(true)
        {
            System.out.print(message);
            String input = scanner.nextLine();

            try
            {
                int number = Integer.parseInt(input);

                if(number >= min && number <= max)
                    return number;

                System.out.println("올바른 범위의 숫자를 입력하세요.");
            }
            catch(NumberFormatException e)
            {
                System.out.println("숫자만 입력해 주세요.");
            }
        }
    }
    // 숫자를 입력받고 잘못된 입력을 검사한다.

    public String inputText(String message)
    {
        while(true)
        {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if(input.isEmpty())
            {
                System.out.println("빈칸은 입력할 수 없습니다.");
            }
            else if(input.contains("|"))
            {
                System.out.println("| 기호는 사용할 수 없습니다.");
            }
            else
            {
                return input;
            }
        }
    }
    // 문자열을 입력받고 빈칸 및 구분 기호를 검사한다.
    
    public String inputType()
    {
        while(true)
        {
            String type = inputText(
                "일정 유형 (과제/시험/프로젝트/기타) >> ");

            if(type.equals("과제") || type.equals("시험")
                || type.equals("프로젝트") || type.equals("기타"))
            {
                return type;
            }
            else
            {
                System.out.println("과제, 시험, 프로젝트, 기타 중에서 입력하세요.");
            }
        }
    }

    public LocalDate inputDate()
    {
        while(true)
        {
            System.out.print("마감일 (YYYY-MM-DD) >> ");
            String input = scanner.nextLine();

            try
            {
                return LocalDate.parse(input);
            }
            catch(DateTimeParseException e)
            {
                System.out.println("날짜 형식이 잘못되었습니다.");
                System.out.println("예: 2026-12-15");
            }
        }
    }
    // 날짜를 입력받고 올바른 형식인지 검사한다.

    public Task inputTask()
    {
        System.out.println("===== 일정 정보 입력 =====");

        String subject = inputText("과목명 >> ");
        String title = inputText("일정명 >> ");
        String type = inputType();
        LocalDate deadline = inputDate();

        int importance = inputNumber(
                "중요도 (1: 하, 2: 중, 3: 상) >> ", 1, 3);

        Task task = new Task(subject, title, type,
                deadline, importance, false);

        return task;
    }
    // 사용자에게 일정 정보를 입력받아 Task 객체를 생성한다.

    public int inputTaskIndex()
    {
        if(manager.getTasks().isEmpty())
        {
            System.out.println("등록된 일정이 없습니다.");
            return -1;
        }

        manager.showTasks();

        int index = inputNumber("일정 번호 >> ",
                1, manager.getTasks().size());

        return index - 1;
    }
    // 사용자에게 일정 번호를 입력받아 ArrayList의 인덱스로 변환한다.

    public void updateTask()
    {
        int index = inputTaskIndex();

        if(index == -1)
            return;

        System.out.println("수정할 일정 정보를 입력하세요.");

        Task task = inputTask();

        if(manager.updateTask(index, task))
            saveData();
    }
    // 선택한 일정의 정보를 수정한다.

    public void deleteTask()
    {
        int index = inputTaskIndex();

        if(index == -1)
            return;

        System.out.println("정말 삭제하시겠습니까?");
        System.out.println("1. 삭제  2. 취소");

        int choice = inputNumber("선택 >> ", 1, 2);

        if(choice == 1)
        {
            if(manager.deleteTask(index))
                saveData();
        }
        else
        {
            System.out.println("삭제가 취소되었습니다.");
        }
    }
    // 사용자가 선택한 일정을 삭제한다.

    public void searchTask()
    {
        String subject = inputText("검색할 과목명 >> ");
        manager.searchTask(subject);
    }
    // 입력한 과목명에 해당하는 일정을 검색한다.

    public void changeStatus()
    {
        int index = inputTaskIndex();

        if(index == -1)
            return;

        if(manager.changeStatus(index))
            saveData();
    }
    // 선택한 일정의 완료 상태를 변경한다.

    public void saveData()
    {
        fileManager.saveTasks(manager.getTasks());
    }
    // 현재 등록된 모든 일정을 파일에 저장한다.
}