class Solution {
    public int titleToNumber(String columnTitle) {
        StringBuilder ans = new StringBuilder();
        int columnNumber = 0;

      for(int i = 0 ; i < columnTitle.length() ; i++){
        char ch = columnTitle.charAt(i);

        int value = ch - 'A' + 1;
        columnNumber = columnNumber * 26 + value;
      }

      return columnNumber;
    }
}