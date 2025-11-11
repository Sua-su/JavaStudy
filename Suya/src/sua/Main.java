
package sua;
public class Main {
    public static void main(String[] args) {
        Dictionary dic = new Dictionary();
		dic.insert("word" , "meaning");
        dic.insert("apple", "사과");
        dic.select("banana", "바나나");
        dic.select("apple");
        dic.delete("banana");
        dic.select("banana");
        dic.selectAll();
    }
}
	