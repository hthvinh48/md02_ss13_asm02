import java.util.HashSet;
import java.util.Set;

public class KeywordCollector {
    private final Set<String> keywords = new HashSet<>();

    public boolean addKeyword(String word) {
        if (keywords.add(word.toLowerCase())) {
            System.out.println("| [Thêm '" + word + "'] => Thành công");
            return true;
        } else {
            System.out.println("| [Thêm '" + word + "'] => Bỏ qua (Từ khóa đã tồn tại)");
            return false;
        }
    }

    public void displayKeywords() {
        System.out.println("+-----------------------------------------------+");
        System.out.println("|       TỪ ĐIỂN TỪ KHÓA DUY NHẤT HASHSET       |");
        System.out.println("+-----------------------------------------------+");

        System.out.println("| DANH SÁCH TỪ KHÓA DUY NHẤT (" + keywords.size() + " từ):");

        for (String keyword : keywords) {
            System.out.println("| - " + keyword);
        }

        System.out.println("+-----------------------------------------------+");
    }
}
