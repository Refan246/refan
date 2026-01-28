package refan;
import java.util.List;
import java.util.Arrays;

public class printable <T> {
private List <T> list;

public printable(T[] items) {
	this.list = Arrays.asList(items);
}

public List<T> getList() {
	return list;
}

public void printAll () {
	for (T item : list) {
		system.out.println(item);
	}
}
}
