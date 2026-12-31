package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class B4 implements Iterator<String> {
	private final String[] str;
	private final int k;
	private int index = 0;

	public B4(String[] str, int k) {
		this.str = str;
		this.k = k;
	}

	@Override
	public boolean hasNext() {
		return index <str.length*k;
	}

	@Override
	public String next() {
		if (!hasNext()) {
			throw new NoSuchElementException();
		}
		String result= str[index%str.length];
		index++;
		return result;
	}
}