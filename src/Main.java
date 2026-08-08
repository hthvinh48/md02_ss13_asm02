public class Main {
    public static void main(String[] args) {
        KeywordCollector collector = new KeywordCollector();
        collector.addKeyword("java");
        collector.addKeyword("sql");
        collector.addKeyword("java");
        collector.addKeyword("spring");
        collector.addKeyword("sql");
        collector.addKeyword("docker");

        collector.displayKeywords();
    }
}
