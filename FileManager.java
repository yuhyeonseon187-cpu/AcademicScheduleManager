
import java.io.*;
import java.util.ArrayList;
import java.time.LocalDate;
import java.nio.charset.StandardCharsets;

public class FileManager
{
    private String fileName = "tasks.txt";
    // 일정 정보를 저장할 파일의 이름을 지정한다.

    public boolean saveTasks(ArrayList<Task> tasks)
    {
        try(BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(fileName),
                        StandardCharsets.UTF_8)))
        {
            // UTF-8 형식으로 파일에 데이터를 저장한다.
            // 파일이 존재하지 않으면 새로운 파일을 생성한다.

            for(int i = 0; i < tasks.size(); i++)
            {
                Task task = tasks.get(i);

                writer.write(task.getSubject() + "|"
                        + task.getTitle() + "|"
                        + task.getType() + "|"
                        + task.getDeadline() + "|"
                        + task.getImportance() + "|"
                        + task.isCompleted());

                writer.newLine();
                // 각 일정의 정보를 구분 기호와 함께 저장한다.
            }

            writer.flush();
            System.out.println("파일 저장이 완료되었습니다.");
            return true;
        }
        catch(IOException e)
        {
            System.out.println("파일 저장 중 오류가 발생했습니다.");
            System.out.println(e.getMessage());
            return false;
        }
        // 파일 저장 중 발생하는 입출력 오류를 처리한다.
    }

    public ArrayList<Task> loadTasks() throws IOException
    {
        ArrayList<Task> tasks = new ArrayList<Task>();
        File file = new File(fileName);

        if(!file.exists())
        {
            System.out.println("새로운 일정 관리 프로그램을 시작합니다.");
            return tasks;
        }
        // 저장된 파일이 없으면 빈 리스트를 반환한다.

        try(BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(file),
                        StandardCharsets.UTF_8)))
        {
            String line;
            int lineNumber = 0;

            while((line = reader.readLine()) != null)
            {
                lineNumber++;

                if(line.trim().isEmpty())
                    continue;

                try
                {
                    String[] data = line.split("\\|", -1);
                    // 구분 기호를 기준으로 일정 정보를 분리한다.

                    if(data.length != 6)
                        throw new IllegalArgumentException();

                    String subject = data[0];
                    String title = data[1];
                    String type = data[2];
                    LocalDate deadline = LocalDate.parse(data[3]);
                    int importance = Integer.parseInt(data[4]);

                    if(subject.trim().isEmpty()
                        || title.trim().isEmpty()
                        || type.trim().isEmpty())
                        throw new IllegalArgumentException();

                    if(importance < 1 || importance > 3)
                        throw new IllegalArgumentException();

                    if(!data[5].equals("true")
                        && !data[5].equals("false"))
                        throw new IllegalArgumentException();

                    boolean completed = Boolean.parseBoolean(data[5]);
                    // 파일에 저장된 데이터의 형식과 범위를 검사한다.

                    Task task = new Task(subject, title, type,
                            deadline, importance, completed);

                    tasks.add(task);
                    // 읽어온 정보를 일정 객체로 생성하여 저장한다.
                }
                catch(RuntimeException e)
                {
                    throw new IOException(
                            lineNumber + "번째 줄의 데이터 형식이 잘못되었습니다.", e);
                }
            }
        }
        catch(IOException e)
        {
            System.out.println("파일 불러오기 중 오류가 발생했습니다.");
            throw e;
        }

        System.out.println(tasks.size() + "개의 일정을 불러왔습니다.");

        return tasks;
        // 파일에서 불러온 전체 일정 리스트를 반환한다.
    }
}
