Checkstyle — смотрит на исходный .java файл как «редактор оформления».
Проверяет стиль, отступы, имена и наличие документации (Javadoc).
Бизнес-логику и баги он не понимает — ему важно, чтобы код выглядел единообразно.

PMD — тоже смотрит на исходный .java файл, но разбирает его структуру (синтаксическое дерево).
Ищет плохие практики и code smells (код с запашком): пустые catch, System.out.println, toUpperCase() без локали, сравнение строк через ==.

SpotBugs смотрит уже на скомпилированный байт-код (.class в папке target/classes).
Именно поэтому его нельзя запускать без mvn compile!
Анализируя байт-код, он ищет реальные семантические баги: возможный NullPointerException, незакрытые ресурсы, сравнение String по ссылке (==).


mvn -B -ntp clean test два падающих
mvn -B -ntp -DskipTests clean compile checkstyle:checkstyle pmd:pmd spotbugs:spotbugs тут отчеты

в сервисе ошибки

потом все ок

Сравнить java.util.logging (JUL) с фасадом SLF4J и реализацией Logback.

JUL стандартный

mvn -B -ntp -DskipTests compile
& "C:\Users\Romashka\AppData\Local\Programs\Eclipse Adoptium\jdk-21.0.6.7-hotspot\bin\java.exe" -cp target\classes by.edu.example.taskmanager.logging.JulLoggingDemo


Проверили REST API и X-Request-Id:

На реальном сервере (Tomcat) одновременно работает пул потоков (http-nio-18080-exec-1, 
exec-2, exec-3…). Когда десятки пользователей шлют запросы одновременно, строки в 
task-manager.log перемешиваются. Без общего идентификатора невозможно понять, какая ошибка 
в ApiExceptionHandler относится к какому запросу.

MDC (Mapped Diagnostic Context)
MDC — это «словарик» (ключ → значение), который привязан к 
текущему потоку выполнения (под капотом там ThreadLocal).
Мы кладём ID один раз при входе запроса в фильтр:
MDC.put("requestId", requestId);
Дальше запрос летит в TaskController → TaskService → ApiExceptionHandler. Ни в один из этих классов не нужно передавать requestId параметром!