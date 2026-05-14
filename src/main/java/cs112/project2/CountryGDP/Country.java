package cs112.project2.CountryGDP;

public class Country implements Comparable<Country> {

	private String Country;
	private int GDP;
	private int Rank;
	private double Growth;
	private long GDPFullValue;
	private long GDPPerCapita;

	public Country(String Country, int GDP, int Rank, double Growth, long GDPFullValue, long GDPPerCapita) {
		this.Country = Country;
		this.GDP = GDP;
		this.Rank = Rank;
		this.Growth = Growth;
		this.GDPFullValue = GDPFullValue;
		this.GDPPerCapita = GDPPerCapita;
	}

	public String getcountry() {
		return Country;
	}
	public int getGDP() {
		return GDP;
	}
	public int getRank() {
		return Rank;
	}
	public double getGrowth() {
		return Growth;
	}
	public long GDPFullValue() {
		return GDPFullValue;
	}
	public long GDPPerCapita() {
		return GDPPerCapita;
	}

	@Override
	public int compareTo(Country other) {
		return Integer.compare(this.Rank, other.Rank);
	}

	@Override
	public String toString() {
		return Country + " | Rank: " + Rank + " | GDP: " + GDP + " | Growth: " + Growth + "%";
	}
}