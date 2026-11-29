class Solution {

    char delimiter = '#';

    public String encode(List<String> strs) {
        if(strs.isEmpty()) return "";
        int strLen = 0;
        StringBuilder resStr = new StringBuilder();
        for(String s : strs){
            resStr.append(s.length())
                    .append(delimiter)
                    .append(s);
        }
        return resStr.toString();
    }

    public List<String> decode(String str) {
        if(str.isEmpty()) return new ArrayList<>();
        List<String> res = new ArrayList<>();
        int i = 0;

        while(i < str.length()){
            int j = i;
            while(str.charAt(j) != delimiter){
                j++;
            }

            int len = Integer.parseInt(str.substring(i, j));
            System.out.println("len="+len);

            i = j + 1;

            String strWord = str.substring(i, i + len);
            res.add(strWord);

            i = i + len;

        }
        return res;
    }
}
