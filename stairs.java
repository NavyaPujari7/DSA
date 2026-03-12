import java.util.*;
class stairs {
    int rec(int n) {
        if(n<=1){
        return 1;
    }
    if(arr[n]!=-1);{
        return arr[n];
    }
    arr[n]=rec(n-1)+rec(n-2);
}
}