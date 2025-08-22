package Com.spring_04_Projects._02_Spri_byname_pro;


public class Car {
	Engine eng1;  // To display *(eng)* of the Autowire byName

	public Car() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Car(Engine eng1) {
		super();
		this.eng1 = eng1;
	}

	public Engine getEng1() {
		return eng1;
	}

	public void setEng1(Engine eng1) {
		this.eng1 = eng1;
	}

	@Override
	public String toString() {
		return "Car [eng1=" + eng1 + "]";
	}

	
	
	
}
