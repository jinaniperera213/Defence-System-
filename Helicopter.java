import javax.swing.*;
import java.awt.*;
class Helicopter extends SuperDefence{
	Helicopter(){
		super("Helicopter Defence");
		
		strengthSlider = new JSlider(JSlider.VERTICAL,0,100,0);
		strengthSlider.setMajorTickSpacing(20);
        strengthSlider.setMinorTickSpacing(10);
        strengthSlider.setPaintTicks(true);
        strengthSlider.setPaintLabels(true);
        
        strengthSlider.addChangeListener(e -> {
			int value = strengthSlider.getValue();

            if (value <= 33) {
                strength = Strength.LOW;
            }
            else if (value <= 66) {
                strength = Strength.STRONG;
            }
            else {
                strength = Strength.HIGH;
            }

            strengthLabel.setText(strength.toString());
        });

		add(strengthSlider, BorderLayout.EAST);

		JPanel buttonPanel = new JPanel();
		JButton shootButton = new JButton("Shoot");
		JButton missileButton = new JButton("Missile Operartion");
		JButton laserButton = new JButton("Laser Operartion");
		JSpinner spinner = new JSpinner(new SpinnerNumberModel(1,1,10,1));
		
		buttonPanel.add(shootButton);
		buttonPanel.add(missileButton);
		buttonPanel.add(laserButton);
		buttonPanel.add(new JLabel("Missile Count"));
		buttonPanel.add(spinner);
		setLocation(10,60);
		add(buttonPanel,BorderLayout.SOUTH);
		
		shootButton.addActionListener(e -> shoot());
		missileButton.addActionListener(e -> launchMissile());
		laserButton.addActionListener(e -> useLaser());
		
		setVisible(true);
		}
		
	public void shoot(){
		if(useAmmunition()){
			sendUpdate(Strength.HIGH,"Air","Helicopter Shooting");
			}
		}
		
	public void launchMissile(){
		if(useAmmunition()){
			sendUpdate(Strength.STRONG,"Air","Helicopter Missile Launched");
			}
		}
		
	public void useLaser(){
		sendUpdate(Strength.HIGH,"Air","Helicopter Laser Activated");
		}			
	
	}
