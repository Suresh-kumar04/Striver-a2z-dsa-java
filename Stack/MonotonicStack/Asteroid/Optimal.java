package Stack.MonotonicStack.Asteroid;

import java.util.Arrays;

public class Optimal {
      public int[] asteroidCollision(int[] asteroids) {
      int[] st = new int[asteroids.length];
      int top=0;
      for(int a : asteroids){
        if(a > 0){
            st[top++] = a;
        }else{
            while(top >0 && st[top-1] > 0 && st[top-1] < -a){
                top--;
            }
                        //curr is neg , st top is also neg so they nvr collide so add it
            if(top == 0 || st[top-1] <0 ) st[top++] = a; 
            else if(-a == st[top-1]) top--;
        }
      }
    return Arrays.copyOf(st , top); 
    }
}
