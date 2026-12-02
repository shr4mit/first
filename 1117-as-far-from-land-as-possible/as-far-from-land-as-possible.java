
class Solution {
    public int maxDistance(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][] dis=new int[n][m];
        int[] dx={-1,1,0,0};
        int[] dy={0,0,-1,1};
        Queue<int[]> q=new LinkedList<>();
        int land=0;
        int water=0;
        for(int i=0;i<n;i++) {
            Arrays.fill(dis[i],-1);
            for(int j=0;j<m;j++) {
                if(grid[i][j]==1) {
                    q.add(new int[]{i,j});
                    dis[i][j]=0;
                    land++;
                }
                else {
                    water++;
                }
            }
        }

        if(land==0 || water==0) {
            return -1;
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

        int ans=0;

        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                ans=Math.max(ans,dis[i][j]);
            }
        }

        return ans;
    }
}
