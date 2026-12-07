import java.util.Arrays;
public class af{
public static void main(String[]arg){
int [][] arr=new int [3][3];
arr[0][0]=10;
arr[0][1]=10;
arr[0][2]=10;
arr[1][0]=10;
arr[1][1]=10;
arr[1][2]=10;
arr[2][0]=10;
arr[2][1]=10;
arr[2][2]=10;
for (int i=0;i<arr.length;i++){
for (int j=0;j<arr[i].length;j++){
System.out.println(arr[i][j]+" ");
}
System.out.println();
}
}
}