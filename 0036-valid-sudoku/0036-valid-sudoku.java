class Solution {
    public boolean isValidSudoku(char[][] board) {

        Set<Character> availble = new HashSet<>();

        for(int i=0; i<9;i++){
            for(int j=0; j<9; j++){
                if(board[i][j]!='.' ){
                    if(availble.contains(board[i][j])) return false;
                    availble.add(board[i][j]);
                }
                 

            }
            availble.clear();
        }
        for(int j=0; j<9;j++){
            for(int i=0; i<9; i++){
                if(board[i][j]!='.' ){
                    if(availble.contains(board[i][j])) return false;
                    availble.add(board[i][j]);
                }
            }
            availble.clear();
        }
        for(int row=0; row<9; row=row+3){
            for (int coloumn=0; coloumn<9; coloumn+=3){
                for(int i=row; i<row+3; i++){
                    for(int j=coloumn; j<coloumn+3; j++){
                        if(board[i][j]!='.' ){
                            if(availble.contains(board[i][j])) return false;
                            availble.add(board[i][j]);
                        }
                    }
                    
                }
                availble.clear();
            }
        }
        
        return true;
        
    }
}