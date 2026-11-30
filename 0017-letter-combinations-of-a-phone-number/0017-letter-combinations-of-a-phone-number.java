class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result=new ArrayList<>();
        if(digits.isEmpty()){
            return result;
        }
        String[] keys={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        backtrack(digits,0,new StringBuilder(),keys,result);
        return result;
    }
    private void backtrack(String digits,int index,StringBuilder current,String[] keys,List<String> result){
        if(index==digits.length()){
            result.add(current.toString());
                return;
            }
            int digit=digits.charAt(index)-'0';
            String letters=keys[digit];
            for(int i=0;i<letters.length();i++){
                current.append(letters.charAt(i));
                backtrack(digits,index+1,current,keys,result);
                current.deleteCharAt(current.length()-1);
            }
        }
    }
