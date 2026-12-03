import java.util.*;
public class Chocola_Problem {

    //================ Microsoft,Amazon,Google,FaceBook OA Questions==========//
    public static void main(String args[]){
        int n=4;
        int m=6;
        Integer costVer[]={2,1,3,1,4};
        Integer costHor[]={4,1,2};
        Arrays.sort(costVer,Collections.reverseOrder());
        Arrays.sort(costHor,Collections.reverseOrder());
        int h=0;
        int v=0;
        int hp=1;//horizontal pairs like kitne pairs bane horizontal ke
        int vp=1;
        int cost=0;
        while(v<costVer.length && h<costHor.length){
            //horizontal check
            if(costVer[v]<=costHor[h]){
                cost+=(costHor[h]*vp);//kitne vartical pieces ko cut kar raha he that is Vp
                hp++;
                h++;
            }else{
                cost+=(costVer[v]*hp);
                vp++;
                v++;//beacuse use ho gay then move forward
            }
        }
        //abhi agar vertical bache to vo hi apply karo
        while(v<costVer.length){
             cost+=(costVer[v]*hp);
                vp++;
                v++;

        }
        //abhi horizoo=ntal bache to vo hi apply karo
        while(h<costHor.length){
             cost+=(costHor[h]*vp);
                hp++;
                h++;
        }
        System.out.println(cost);
    }
    
}
