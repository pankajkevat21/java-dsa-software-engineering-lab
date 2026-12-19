package algorithms.geometry;

import java.io.*;
import java.util.*;

public class SegmentLoopAreaComparison {
    static final double EPS = 1e-8;
    static class P { double x, y; P(double x, double y) { this.x=x; this.y=y; } }
    static class S { P a,b; S(P a,P b){this.a=a;this.b=b;} }
    static ArrayList<P> points = new ArrayList<>();
    static ArrayList<ArrayList<Integer>> g = new ArrayList<>();
    static int[] state, parent;
    static ArrayList<Integer> cycle;

    static double cross(P a,P b,P c){ return (b.x-a.x)*(c.y-a.y)-(b.y-a.y)*(c.x-a.x); }
    static boolean between(double v,double a,double b){ return v >= Math.min(a,b)-EPS && v <= Math.max(a,b)+EPS; }
    static boolean on(P p,S s){ return Math.abs(cross(s.a,s.b,p))<EPS && between(p.x,s.a.x,s.b.x) && between(p.y,s.a.y,s.b.y); }
    static double round2(double v){ return Math.round(v * 100.0) / 100.0; }
    static P intersection(S u,S v){
        double den=(u.b.x-u.a.x)*(v.b.y-v.a.y)-(u.b.y-u.a.y)*(v.b.x-v.a.x);
        if(Math.abs(den)<EPS) return null;
        double t=((v.a.x-u.a.x)*(v.b.y-v.a.y)-(v.a.y-u.a.y)*(v.b.x-v.a.x))/den;
        double x=round2(u.a.x+t*(u.b.x-u.a.x));
        double y=round2(u.a.y+t*(u.b.y-u.a.y));
        P p=new P(x,y); return on(p,u)&&on(p,v)?p:null;
    }
    static int id(P p){
        for(int i=0;i<points.size();i++) if(Math.hypot(points.get(i).x-p.x,points.get(i).y-p.y)<1e-7) return i;
        points.add(p); g.add(new ArrayList<>()); return points.size()-1;
    }
    static void addEdge(int a,int b){ if(a!=b&&!g.get(a).contains(b)){g.get(a).add(b);g.get(b).add(a);} }
    static boolean dfs(int v,int par){
        state[v]=1;
        for(int w:g.get(v)){
            if(w==par) continue;
            if(state[w]==0){ parent[w]=v; if(dfs(w,v)) return true; }
            else if(state[w]==1){
                cycle=new ArrayList<>(); cycle.add(w); int x=v;
                while(x!=w){cycle.add(x);x=parent[x];}
                Collections.reverse(cycle); return true;
            }
        }
        state[v]=2; return false;
    }
    static double dist(P a,P b){return Math.hypot(a.x-b.x,a.y-b.y);}
    public static void main(String[] args) throws Exception {
        FastScanner fs=new FastScanner(System.in); int n=fs.nextInt(); if(n<0)return;
        S[] seg=new S[n];
        for(int i=0;i<n;i++) seg[i]=new S(new P(fs.nextDouble(),fs.nextDouble()),new P(fs.nextDouble(),fs.nextDouble()));
        @SuppressWarnings("unchecked") ArrayList<P>[] cuts=new ArrayList[n];
        for(int i=0;i<n;i++){cuts[i]=new ArrayList<>();cuts[i].add(seg[i].a);cuts[i].add(seg[i].b);}
        for(int i=0;i<n;i++) for(int j=i+1;j<n;j++){
            P p=intersection(seg[i],seg[j]);
            if(p!=null){cuts[i].add(p);cuts[j].add(p);}
            else if (Math.abs(cross(seg[i].a,seg[i].b,seg[j].a)) < EPS &&
                     Math.abs(cross(seg[i].a,seg[i].b,seg[j].b)) < EPS) {
                // For collinear overlap, every endpoint is a cut point on
                // both sticks. This also handles endpoint-only contact.
                if (on(seg[j].a,seg[i])) cuts[i].add(seg[j].a);
                if (on(seg[j].b,seg[i])) cuts[i].add(seg[j].b);
                if (on(seg[i].a,seg[j])) cuts[j].add(seg[i].a);
                if (on(seg[i].b,seg[j])) cuts[j].add(seg[i].b);
            }
        }
        for(int i=0;i<n;i++){
            final S ss=seg[i];
            cuts[i].sort(Comparator.comparingDouble(p -> Math.abs(ss.b.x-ss.a.x)>Math.abs(ss.b.y-ss.a.y)?p.x:p.y));
            for(int k=1;k<cuts[i].size();k++){int a=id(cuts[i].get(k-1)),b=id(cuts[i].get(k));addEdge(a,b);}
        }
        state=new int[points.size()]; parent=new int[points.size()]; Arrays.fill(parent,-1);
        for(int i=0;i<points.size()&&cycle==null;i++) if(state[i]==0) dfs(i,-1);
        if(cycle==null){System.out.println("Abandoned");return;}
        double area=0, used=0;
        for(int i=0;i<cycle.size();i++){
            P a=points.get(cycle.get(i)), b=points.get(cycle.get((i+1)%cycle.size()));
            area += a.x*b.y-a.y*b.x; used += dist(a,b);
        }
        area=Math.abs(area)/2;
        double total=0; for(S s:seg) total+=dist(s.a,s.b);
        double leftover=Math.max(0,total-used);
        // Among closed figures with perimeter P, the circle has maximum area:
        // A = pi * (P / (2*pi))^2 = P^2 / (4*pi).
        double computer=leftover*leftover/(4.0*Math.PI);
        System.out.println(area+EPS >= computer ? "Kalyan" : "Computer");
    }
    static class FastScanner { BufferedReader br; StringTokenizer st; FastScanner(InputStream in){br=new BufferedReader(new InputStreamReader(in));}
        String next() throws IOException {while(st==null||!st.hasMoreTokens()){String l=br.readLine();if(l==null)return null;st=new StringTokenizer(l);}return st.nextToken();}
        int nextInt() throws IOException{return Integer.parseInt(next());} double nextDouble() throws IOException{return Double.parseDouble(next());}
    }
}
