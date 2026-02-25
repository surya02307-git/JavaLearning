package Interface;

public class USTraffic implements CentralTraffic, UniversalTraffic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CentralTraffic us = new USTraffic();
		us.redStop();
		us.greenGo();
		us.yellowready();

		USTraffic usa = new USTraffic();
		usa.walkingSymbol();

		UniversalTraffic train = new USTraffic();
		train.TrainSymbol();

	}

	public void walkingSymbol() {
		// TODO Auto-generated method stub
		System.out.println("Pls walk");

	}

	@Override
	public void greenGo() {
		// TODO Auto-generated method stub
		System.out.println("Pls go");

	}

	@Override
	public void yellowready() {
		// TODO Auto-generated method stub
		System.out.println("Pls Ready");

	}

	@Override
	public void redStop() {
		// TODO Auto-generated method stub
		System.out.println("Pls Stop");

	}

	@Override
	public void TrainSymbol() {
		// TODO Auto-generated method stub
		System.out.println("Pls watch out train");

	}

}
