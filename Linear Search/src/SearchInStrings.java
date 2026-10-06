import javax.naming.directory.SearchResult;

public class SearchInStrings {
    static void main(String[] args) {
        String str = "Nehal";
        char target = 'a';
        boolean result = SearchResult(str,target);
        System.out.println(result);
    }
    static boolean SearchResult(String str,char target){
        if(str.length() == 0){
            return false;
        }
        for(int i = 0; i < str.length(); i++)
            if (str.charAt(i) == target) {
                return true;
            }
        return false;
    }
}
