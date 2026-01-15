package h3;

import java.util.Arrays;

public class H3_main {

	public static void main(String[] args) {
		
		int[] a = {7,9,3,1,4,8,2};
		int[] sortiert = mergeSort(a);
		
		System.out.println("Original: " + Arrays.toString(a));
		System.out.println("Sortiert: " + Arrays.toString(sortiert));
	}
	
	public static int[] mergeSort(int[] a) {
		
		if (a.length <=1) {
			return a;
		}
		 int mitte = a.length/2;
		 
		 int [] links = Arrays.copyOfRange(a, 0, mitte);
		 int [] rechts = Arrays.copyOfRange(a, mitte, a.length);
		 
		 links = mergeSort(links);
		 rechts = mergeSort(rechts);
		 
		return merge(links,rechts);
	}
	
	private static int[] merge (int[] l, int[] r) {
		int[] result = new int[l.length + r.length];
		
		int i = 0, j=0, k= 0;
		
		while(i< l.length && j<r.length) {
			if (l[i] <= r[j]) {
				result[k++]= l[i++];
			} else {
				result[k++]= r[j++];
			}
		}
		
		while(i<l.length)result[k++]=l[i++];
		while (j<r.length)result[k++] = r[j++];
		
		return result;
		
	}
	
	
}
