
class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n=mat.length;
        int m=mat[0].length;
        int[][] dis=new int[n][m];
        int[] dx={-1,1,0,0};
        int[] dy={0,0,-1,1};
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<n;i++) {
            Arrays.fill(dis[i],-1);
            for(int j=0;j<m;j++) {
                if(mat[i][j]==0) {
                    q.add(new int[]{i,j});
                    dis[i][j]=0;
                }
            }
        }
        while(!q.isEmpty()) {
            int[] u=q.poll();
            int x=u[0];
            int y=u[1];
            for(int i=0;i<4;i++) {
                int nx=x+dx[i];
                int ny=y+dy[i];
                if(nx>=0 && ny>=0 && nx<n && ny<m && dis[nx][ny]==-1) {
                    dis[nx][ny]=dis[x][y]+1;
                    q.add(new int[]{nx,ny});
                }
            }
        }
        return dis;
    }
}
