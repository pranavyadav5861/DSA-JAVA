package String;

public class Shortest {
    public static float Shortestpath(String path){
        int x=0;
        int y=0;
        for(int i=0;i<path.length();i++){
            char dir=path.charAt(i);
            // south
            if(dir=='S'){
                y--;
            }
            // North
            else if(dir=='N'){
                y++;
            }
            // west
            else if(dir=='W'){
                x--;
            }
            // East
            else{
                x++;
            }
        }
        int y2=y*y;
        int x2=x*x;
        return (float)Math.sqrt(x2+y2);

    }
    public static void main(String[] args) {
        String path="NE";
        System.out.println(Shortestpath(path));

    }
    
}
