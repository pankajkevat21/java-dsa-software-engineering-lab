package algorithms.grids;

import java.util.*;

public class FallingSlidesSimulation {
    static class Slide {
        int x1, y1, x2, y2;
        Slide(int a, int b, int c, int d) { x1=a; y1=b; x2=c; y2=d; }
        boolean contains(int x, int y) {
            return x >= Math.min(x1,x2) && x <= Math.max(x1,x2)
                && y >= Math.min(y1,y2) && y <= Math.max(y1,y2)
                && Math.abs(x-x1) == Math.abs(y-y1);
        }
        int[] nextDown(int x, int y) {
            int nx = x + ((y2-y1)==(x2-x1) ? -1 : 1), ny = y - 1;
            return contains(nx,ny) ? new int[]{nx,ny} : null;
        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n=in.nextInt(); Slide[] s=new Slide[n];
        for(int i=0;i<n;i++) s[i]=new Slide(in.nextInt(),in.nextInt(),in.nextInt(),in.nextInt());
        int x=in.nextInt(), y=in.nextInt(); long e=in.nextLong();
        boolean atPoint=true;
        while(y>0) {
            if(!atPoint) {
                int hit=-1;
                for(Slide q:s) {
                    if(x<Math.min(q.x1,q.x2)||x>Math.max(q.x1,q.x2)) continue;
                    int yy=q.y1+(q.y2-q.y1)*(x-q.x1)/(q.x2-q.x1);
                    if(yy<y && yy>hit) hit=yy;
                }
                if(hit<0){ y=0; break;
                }
                y=hit; atPoint=true;
            }
            ArrayList<int[]> moves=new ArrayList<>();
            int on=0;
            for(Slide q:s) if(q.contains(x,y)) {
                on++;
                int[] z=q.nextDown(x,y); if(z!=null) moves.add(z);
            }
            if(moves.isEmpty()){ atPoint=false; continue; }
            if(on>1) {
                long cost=(long)x*y;
                if(e<cost) break;
                e-=cost;
            }
            if(e==0) break;
            int[] z=moves.get(0); x=z[0]; y=z[1]; e--; atPoint=true;
        }
        System.out.println(x+" "+y);
    }
}
