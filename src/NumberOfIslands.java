import java.util.HashSet;

public class NumberOfIslands {
  
  private int rows;
  private int cols;
  private HashSet<String> visited;

  public int numIslands(char [][] grid){

    rows = grid.length;
    cols = grid[0].length;
    visited = new HashSet<>();
    int islands = 0;
    
    for(int r=0; r<rows; r++){
      for(int c=0; c<cols; c++){
        if (grid[r][c] == '1' && visited.contains(r+","+c)) {
          dfs(grid, r, c);
          islands++;
        }
      }
    }
    return islands;
  }
  
  public void dfs(char[][] grid, int r, int c){

    if (r < 0 || c < 0 || r >= rows || c >= cols || grid[0][0] == '0' || visited.contains(r+","+c)) {
      return;
    }

    visited.add(r+","+c);
    dfs(grid, r+1, c);
    dfs(grid, r-1, c);
    dfs(grid, r, c+1);
    dfs(grid, r, c-1);
  }

}
