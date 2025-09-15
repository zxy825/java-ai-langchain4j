package cn.cdlg.ai.controller;

import cn.cdlg.ai.assistant.Assistant;
import cn.cdlg.ai.assistant.MemoryChatAssistant;
import cn.cdlg.ai.assistant.SeparateChatAssistant;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.community.model.dashscope.WanxImageModel;
import dev.langchain4j.data.image.Image;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class LLMTest {

    /**
     * LangChain4j提供的代理服务器，该代理服务器会将演示密钥替换成真实密钥， 再将请求转
     * 发给OpenAI API
     * .baseUrl("http://langchain4j.dev/demo/openai/v1") 设置模型api地址
     * .apiKey 设置模型apiKey
     * .modelName("gpt-4o-mini") 设置模型名称
     */
//    @Test
//    public void testGPTDemo(){
//        //1.连接
//        OpenAiChatModel model = OpenAiChatModel.builder()
//                .baseUrl("http://langchain4j.dev/demo/openai/v1")
//                .apiKey("demo").modelName("gpt-4o-mini").build();
//        //2.提问
//        String answer = model.chat("你是谁？");  //向模型提问
//        //3.回答
//        System.out.println(answer);
//    }

//    @Autowired
//    private OpenAiChatModel openAiChatModel;
//
//    @Test
//    public void testSpringBoot() {
//        //向模型提问
//        String answer = openAiChatModel.chat("你好");
//        //输出结果
//        System.out.println(answer);
//    }

//    @Autowired
//    private OllamaChatModel ollamaChatModel;
//
//    @Test
//    public void testOllama() {
//        //向模型提问
//        String answer = ollamaChatModel.chat("你好");
//        //输出结果
//        System.out.println(answer);
//    }

    /**
     * 通义千问大模型
     */
//    @Autowired
//    private QwenChatModel qwenChatModel;
//
//    @Test
//    public void testQwen() {
//        //向模型提问
//        String answer = qwenChatModel.chat("你是谁？");
//        //输出结果
//        System.out.println(answer);
//    }


//    @Test
//    public void testWanx(){
//        WanxImageModel wanxImageModel = WanxImageModel.builder()
//                .modelName("wanx2.1-t2i-plus")
//                .apiKey("sk-d95584cf28b14fd4b730ca975e703fff")
//                .build();
//        Response<Image> response = wanxImageModel.generate("奇幻森林精灵：在一片弥漫着轻柔薄雾的"+
//                "古老森林深处，阳光透过茂密枝叶洒下金色光斑。一位身材娇小、长着透明薄翼的精灵少女站在一朵硕大的蘑菇上。她"+
//                "有着海藻般的绿色长发，发间点缀着蓝色的小花，皮肤泛着珍珠般的微光。身上穿着由翠绿树叶和白色藤蔓编织而成的"+
//                "连衣裙，手中捧着一颗散发着柔和光芒的水晶球，周围环绕着五彩斑斓的蝴蝶，脚下是铺满苔藓的地面，蘑菇和蕨类植"+
//                "物丛生，营造出神秘而梦幻的氛围。");
//        System.out.println(response.content().url());
//    }

//    @Autowired
//    private QwenChatModel qwenChatModel;
//
//    @Test
//    public void testChat() {
//        //创建AIService
//        Assistant assistant = AiServices.create(Assistant.class, qwenChatModel);
//        //调用service的接口
//        String answer = assistant.chat("你是谁？");
//        System.out.println(answer);
//    }

    @Autowired
    private Assistant assistant;

//    @Test
//    public void testAssistant() {
//        String answer = assistant.chat("Hello");
//        System.out.println(answer);
//    }

    @Test
    public void testChatMemory() {
        String answer = assistant.chat("我是环环");
        System.out.println(assistant.chat(answer));

        String answer2 = assistant.chat("我是谁");
        System.out.println(answer2);

    }


    @Autowired
    private MemoryChatAssistant memoryChatAssistant;

    @Test
    public void testChatMemory4() {
        String answer1 = memoryChatAssistant.chat("我是依依");
        System.out.println(answer1);
        String answer2 = memoryChatAssistant.chat("我是谁");
        System.out.println(answer2);
    }

    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Test
    public void testChatMemory5() {
        String answer1 = separateChatAssistant.chat(1,"我是环环");
        System.out.println(answer1);
        String answer2 = separateChatAssistant.chat(1,"我是谁");
        System.out.println(answer2);

        String answer4 = separateChatAssistant.chat(2,"我是张三");
        System.out.println(answer4);

        String answer3 = separateChatAssistant.chat(2,"我是谁");
        System.out.println(answer3);
    }


}
