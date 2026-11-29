import javax.swing.*;
class Starter{
	public static void main(String [] arags){
		SwingUtilities.invokeLater(() -> {
			Helicopter helicopter = new Helicopter();
			Tank tank = new Tank();
			Submarine submarine = new Submarine();
			
			MainController controller = new MainController(helicopter,tank, submarine);
			
			helicopter.addObserver(controller);
			tank.addObserver(controller);
			submarine.addObserver(controller);
			
			});
		}
	}
 
