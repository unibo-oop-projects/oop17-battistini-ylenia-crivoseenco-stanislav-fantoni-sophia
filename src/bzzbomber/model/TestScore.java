package bzzbomber.model;

import java.util.LinkedList;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;

public class TestScore {

	private Score s;
	private TopTenScore list;
	final String fileName = "testReadWrite.txt";

	@Test
	public void testException(){
		System.out.println("Try to create Score with wrong argument");
		try {
			s = new Score("", 100);
			Assert.assertTrue("The name is empty!", false);
		} catch (final Exception e) {
			System.out.println("First failed, OK!");
		}
		try {
			s = new Score("Luca", -5);
			Assert.assertTrue("The score is negative!", false);
		} catch (final Exception e) {
			System.out.println("Second failed, OK!");
		}
	}
	
	@Test
	public void testAdd() {
	s=new Score("Marco", 200);
	list.addScore(new Score("Luca", 100));
	list.addScore(new Score("Giovanni", 50));
	list.addScore(s);
	final List<Pair<String, Integer>> list2 = new LinkedList<>();
	list2.add(new Pair<>("Giovanni", 50));
	list2.add(new Pair<>("Luca", 100));
	list2.add(new Pair<>("Marco", 200));
	System.out.println(list);
	System.out.println(list2);
	Assert.assertTrue("The list of Scor must be equal to list created by me!", list.equals(list2));
	}
	
	@Test
	public void testRemove() {
		this.list.resetClassific();
		Assert.assertEquals(null, list);
	}
	
	
	
}
