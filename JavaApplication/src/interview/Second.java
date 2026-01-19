package interview;

import java.util.ArrayList;
import java.util.List;

public class Second {

	public static void main(String[] args) {
		//List<Integer> list=List.of(0,1,0,3,12);
		List<Integer> list=new ArrayList<>();
		List<Integer> newlist=new ArrayList<>();
		list.add(0);
		list.add(1);
		list.add(0);
		list.add(3);
		list.add(12);
		for(Integer s:list) {
			if(s!=0) {
				newlist.add(s);
			}
		}
		
		System.out.println(newlist);
	}

}
