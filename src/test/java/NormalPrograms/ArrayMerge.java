package NormalPrograms;

public class ArrayMerge {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		int b[]= {6,7,8,9,0};
		int merge[]=new int [a.length+b.length];
		int index=0;
		for(int num : a)
		{
			merge[index++]=num;
		}
		for(int num: b)
		{
			merge[index++]=num;
		}
		for(int i=0;i<merge.length;i++)
		{
			System.out.print(merge[i]+"\t");
		}
		

	}

}
