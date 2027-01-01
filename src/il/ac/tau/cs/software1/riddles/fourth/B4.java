package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class B4 implements Iterator<String> {
    private String[] strings;
    private int k;
    private int count = 0;

    public B4(String[] strs, int num) {
        strings = strs;
        k = num;
    }

    @Override
    public boolean hasNext() {
        return count < strings.length * k;
    }

    @Override
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String result = strings[count % strings.length];
        count++;
        return result;
    }

}
