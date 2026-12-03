package Stack.MonotonicStack.Asteroid;

import java.util.ArrayDeque;
import java.util.Deque;

public class Better {
    /*
    
    We are given an array asteroids of integers representing asteroids in a row. The indices of the asteroid in the array represent their relative position in space.

For each asteroid, the absolute value represents its size, and the sign represents its direction (positive meaning right, negative meaning left). Each asteroid moves at the same speed.

Find out the state of the asteroids after all collisions. If two asteroids meet, the smaller one will explode. If both are the same size, both will explode. Two asteroids moving in the same direction will never meet.
    
    */
   public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> dq = new ArrayDeque<>();
        for(int asteroid : asteroids){
            while(!dq.isEmpty() && asteroid < 0 && dq.peek() > 0 && dq.peek() < -asteroid){
                dq.pop();
            }
                                         //curr is neg , st top is also neg so they nvr collide so add it
            if(dq.isEmpty() || asteroid >0 || dq.peek() < 0 ){
                dq.push(asteroid);
            }else if(dq.peek() == -asteroid){
                dq.pop();
            }
        }
        int[] res = new int[dq.size()];
        for(int i=res.length-1;i>=0;i--){
            res[i] = dq.pop();
        }
        return res;
        
    }
}
