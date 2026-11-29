import javax.swing.*;
import java.awt.*;
class Submarine extends SuperDefence{
	private int energy = 100;
	private int oxygen = 100;
	
	private JLabel energyLabel;
    private JLabel oxygenLabel;
    
	private JSlider energySlider;
	private JSlider oxygenSlider;
	
	Submarine(){
		super("Sumbarine Defence");
		
		energySlider = new JSlider(JSlider.VERTICAL,0,100,100);
		energySlider.setMajorTickSpacing(20);
        energySlider.setMinorTickSpacing(10);
        energySlider.setPaintTicks(true);
        energySlider.setPaintLabels(true);
        
        energyLabel = new JLabel("Energy: 100");
        
         energySlider.addChangeListener(e -> {
            energy = energySlider.getValue();
            energyLabel.setText("Energy: " + energy);
        });

        
        oxygenSlider = new JSlider(JSlider.VERTICAL,0,100,100);
		oxygenSlider.setMajorTickSpacing(20);
        oxygenSlider.setMinorTickSpacing(10);
        oxygenSlider.setPaintTicks(true);
        oxygenSlider.setPaintLabels(true);
        
        oxygenLabel = new JLabel("Oxygen:100");
		
        oxygenSlider.addChangeListener(e -> {
            oxygen = oxygenSlider.getValue();
            oxygenLabel.setText("Oxygen: " + oxygen);
        });

        JPanel sliderPanel = new JPanel(new GridLayout(1, 2, 10, 5));
        
        JPanel energyPanel = new JPanel(new BorderLayout());
        energyPanel.add(energyLabel, BorderLayout.NORTH);
        energyPanel.add(energySlider, BorderLayout.CENTER);
        
        JPanel oxygenPanel = new JPanel(new BorderLayout());
        oxygenPanel.add(oxygenLabel, BorderLayout.NORTH);
        oxygenPanel.add(oxygenSlider, BorderLayout.CENTER);
        
		sliderPanel.add(energyPanel);
        sliderPanel.add(oxygenPanel);
        sliderPanel.setPreferredSize(new Dimension(150, 350));
		add(sliderPanel, BorderLayout.EAST);
		
		JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));
		JButton shootButton = new JButton("Shoot");
		JButton sonarButton = new JButton("Sonar Operartion");
		JButton tomahawkButton = new JButton("Tomahawak Missile");
		JButton missileButton = new JButton("Trident-2Missile");
		
		panel.add(shootButton);
		panel.add(missileButton);
		panel.add(sonarButton);
		panel.add(tomahawkButton);
		
		add(panel,BorderLayout.SOUTH);
		setLocation(650,60);
		setSize(700, 450);
	    shootButton.addActionListener(e -> shoot());
		sonarButton.addActionListener(e -> useSonar());
		tomahawkButton.addActionListener(e -> tomahakMissile());
		missileButton.addActionListener(e -> launchMissile());
		setVisible(true);
		}
		
	public void shoot(){
		if(useAmmunition()){
			energy -= 10;
			updateValues();
			sendUpdate(Strength.HIGH,"Sea","Submarine Underwater Shooting");
			
			}
		}
		
	public void launchMissile(){
		if(useAmmunition()){
			energy -=20;
			updateValues();
			sendUpdate(Strength.STRONG,"Sea","Submarine Missile Launched");
			}
		}
	public void  useSonar(){
		oxygen -= 5;
		updateValues();
		sendUpdate(Strength.MEDIUM,"Sea","Submarine Sonar Activated");
		}
	public void tomahakMissile(){
		
		}	
	private void updateValues(){
		energySlider.setValue(energy);
        oxygenSlider.setValue(oxygen);
		energyLabel.setText("Energy: "+ energy);
		oxygenLabel.setText("Oxygen: "+ oxygen);
				
		}			
	}

