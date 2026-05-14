package cs112.project2.CountryGDP;

public class CountryList {

	private MyLinkedList<Country> list;

	public CountryList() {
		list = new MyLinkedList<>();
	}

	public void add(Country c) {
		for(int i = 0; i < list.getSize(); i++) {
			if(list.get(i).getcountry().equalsIgnoreCase(c.getcountry())) {
				return;
			}
		}
		list.add(c);
	}

	public Country searchByName(String name) {
		for(int i = 0; i < list.getSize(); i++) {
			if(list.get(i).getcountry().equalsIgnoreCase(name)) {
				return list.get(i);
			}
		}
		return null;
	}

	public Country searchByRank(int rank) {
		for(int i = 0; i < list.getSize(); i++) {
			if(list.get(i).getRank() == rank) {
				return list.get(i);
			}
		}
		return null;
	}

	public void deleteByName(String name) {
		MyLinkedListIterator<Country> it = list.iterator();
		while(it.hasNext()) {
			Country c = it.next();
			if(c.getcountry().equalsIgnoreCase(name)) {
				it.remove();
				return;
			}
		}
	}

	public void deleteByRank(int rank) {
		MyLinkedListIterator<Country> it = list.iterator();
		while(it.hasNext()) {
			Country c = it.next();
			if(c.getRank() == rank) {
				it.remove();
				return;
			}
		}
	}

	public void sortGDPAscending() {
		list.mergeSort((a, b) -> Integer.compare(a.getGDP(), b.getGDP()));
	}

	public void sortGDPDescending() {
		list.mergeSort((a, b) -> Integer.compare(b.getGDP(), a.getGDP()));
	}

	public String display() {
		if(list.getSize() == 0) {
			return "No countries in list.";
		}
		String result = "";
		for(int i = 0; i < list.getSize(); i++) {
			result += list.get(i).toString() + "\n";
		}
		return result;
	}

	public String analysis() {
		if(list.getSize() == 0) {
			return "No countries in list.";
		}
		Country highest = list.get(0);
		Country lowest = list.get(0);
		for(int i = 1; i < list.getSize(); i++) {
			if(list.get(i).getGDP() > highest.getGDP()) {
				highest = list.get(i);
			}
			if(list.get(i).getGDP() < lowest.getGDP()) {
				lowest = list.get(i);
			}
		}
		return "Highest GDP: " + highest.getcountry() + " (" + highest.getGDP() + "B)" +
			   " | Lowest GDP: " + lowest.getcountry() + " (" + lowest.getGDP() + "B)";
	}

	public MyLinkedList<Country> getList() {
		return list;
	}

	public void setList(MyLinkedList<Country> list) {
		this.list = list;
	}
}