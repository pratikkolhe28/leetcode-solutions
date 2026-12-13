class Solution {
    public String interpret(String command) {
        StringBuilder sb = new StringBuilder();

        if(command.charAt(0) != ')' && command.charAt(0) != '(') {
            sb.append(command.charAt(0));
        }

        for(int i = 1; i < command.length(); i++) {
            if(command.charAt(i) == ')' && command.charAt(i-1) == '(') {
                sb.append('o');
            } else {
                if(command.charAt(i) != ')' && command.charAt(i) != '(') {
                    sb.append(command.charAt(i));
                }
            }
        }

        return sb.toString();
    }
}