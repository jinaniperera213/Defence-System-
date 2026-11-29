import javax.swing.*;
import java.awt.*;
class Tank extends SuperDefence{
	Tank(){
		super("Tank Defence");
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

		JPanel panel = new JPanel();
		JButton shootButton = new JButton("Shoot");
		JButton missileButton = new JButton("Missile Operartion");
		JButton RedarButton = new JButton("Redar Operartion");
		JButton rotateButton = new JButton("Rotate Shooting");
		
		panel.add(shootButton);
		panel.add(missileButton);
		panel.add(RedarButton);
		panel.add(rotateButton);
		add(panel,BorderLayout.SOUTH);
		setLocation(10,550);
		shootButton.addActionListener(e -> shoot());
		
		setVisible(true);
		
		}
		
	public void shoot(){
		if(useAmmunition()){
			sendUpdate(Strength.STRONG,"Land","Tank Shooting");
			
			}
		}
	}

