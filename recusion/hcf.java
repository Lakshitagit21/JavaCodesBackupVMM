

package recusion;



public class hcf {
    public static void main(String[] args) {
        int a=12;
        int b=21;
        int dt=Math.max(a, b);
        int dv=Math.min(a, b);
        hcfT(dt,dv);
        int ans=hcfH(dt,dv);
        System.out.println(ans);
    }
    static void hcfT(int dt,int dv){
        int r=dt%dv;
        if(r==0){
            System.out.println(dv);
        }
        else{
            dt=dv;
            dv=r;
            hcfT(dt,dv);
        }
    }
    static int hcfH(int dt,int dv){
         int r=dt%dv;
        if(r==0){
            return dv;
        }
        else{
            dt=dv;
            dv=r;
            return hcfH(dt,dv);
        }
    }
    
}
