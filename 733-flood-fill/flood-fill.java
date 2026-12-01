class Solution {
    static int dx[]={-1,1,0,0};
    static int dy[]={0,0,-1,1};
    static void dfs(int[][] image,int i,int j,int oldcolor,int color){
        image[i][j]=color;
        for(int k=0;k<4;k++){
            int ni=i+dx[k];
            int nj=j+dy[k];
            if(ni>=0 && nj>=0 && ni<image.length && nj<image[0].length && image[ni][nj]==oldcolor){
                dfs(image,ni,nj,oldcolor,color);
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oldcolor=image[sr][sc];
        if(oldcolor==color) return image;
        dfs(image,sr,sc,oldcolor,color);
        return image;
    }
}