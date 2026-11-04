package main;

import static utils.Utils.*;

import ngrams.NGramMap;
import org.slf4j.LoggerFactory;

import browser.NgordnetServer;

public class Main {
    static {
        // 中文：将文本颜色改为白色。
        LoggerFactory.getLogger(Main.class).info("\033[1;38mChanging text color to white");
    }
    /* Do not delete or modify the code above! */
    // 中文：不要删除或修改上面的代码！

    public static void main(String[] args) {
        NgordnetServer hns = new NgordnetServer();

        NGramMap ngm = new NGramMap(
                "data/ngrams/top_14377_words.csv",
                "data/ngrams/total_counts.csv"
        );


        hns.startUp();
        hns.register("history", new HistoryHandler(ngm));
        hns.register("historytext", new HistoryTextHandler(ngm));

        // 中文：服务器启动完成！请访问 http://localhost:4567/ngordnet_2a.html。
        System.out.println("Finished server startup! Visit http://localhost:4567/ngordnet_2a.html");
    }
}
