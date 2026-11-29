interface Observable{
	public void addObserver(Observer observer);
	
	public void removeObsevers(Observer observer);
	
	public void notifyObsevers(Strength strength, String area, String message);
	}
