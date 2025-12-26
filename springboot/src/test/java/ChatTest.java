import com.xiem.fastEasyApplication;
import com.xiem.iorc.domain.Report;
import com.xiem.iorc.service.IChatService;
import dev.langchain4j.service.Result;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = fastEasyApplication.class)
public class ChatTest {

    @Autowired
    private IChatService chatService;

    @Test
    void chat() {
        String msg = chatService.chat("我想在java和Python之间选择java");
        System.out.println(msg);
        String newMsg = chatService.chat("我之前在java和Python中选择了哪个");
        System.out.println(newMsg);
    }

    @Test
    void getReport() {
        Report report = chatService.getReport("我是一个学习编程的学生, 我叫小明, 我想知道花菜编程网有什么");
        System.out.println(report);
    }

    @Test
    void toRag() {
        String chat = chatService.chat("该系统管理员有什么功能?");
        System.out.println(chat);
    }

    @Test
    void getChatRag() {
        Result<String> res = chatService.getChatRag("该系统管理员有什么功能?");
        System.out.println("RAG检索到的文档" + res.sources());
        System.out.println("AI的回答" + res.content());
    }


}