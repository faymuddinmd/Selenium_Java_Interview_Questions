package NormalPrograms;

public class SortArrayWithLogic {

	public static void main(String[] args) 
	{
        int a[]={1,4,8,9,3,2,0};
        for(int i=0;i<a.length;i++)
        for(int j=i+1;j<a.length;j++)
        {
            if(a[i]>a[j])
            {
                int temp = a[i];
                a[i]=a[j];
                a[j]=temp;
            }
        }
        
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+",");
        }
        
for(int i=0, j=a.length-1;i<j;i++,j--)
{
    
        int temp = a[i];
        a[i]=a[j];
        a[j]=temp;
    
}
System.out.println();
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+",");
        }
    }
}
