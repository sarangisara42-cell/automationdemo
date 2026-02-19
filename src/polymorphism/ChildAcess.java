package polymorphism;
import Abtraction.AcessModifier;
public class ChildAcess extends AcessModifier{

	public static void main(String[] args) {
		ChildAcess obj=new ChildAcess();
obj.protectedMethod();
obj.publicMethod();

	}

}
