package pack;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//importing custom class
import pack.ModernButton;

public class HomeFrame extends JFrame implements ActionListener{
	
	
//	JButton startButtn = new JButton("->");
	
//	adding button 
	ModernButton startBtn = new ModernButton("Let's Go", 120, 40);

    public HomeFrame() {
        // Frame settings
        this.setTitle("Mood Tunes-Be always in the Mood");
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.getContentPane().setBackground(new Color(24, 24, 32)); // Dark background for contrast
        

        // Glass panel with gradient
        
//        We’re overriding the paintComponent() of a JPanel to customize the drawing.
        JPanel glassPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                
//                Create a new drawing context.
                Graphics2D g2d = (Graphics2D) g.create();

                // Gradient for glass effect (blue to pink)
//                This is what adds the gradient effect with transparency (alpha = 100).
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(255, 105, 180, 100),  // Pink with transparency
                        getWidth(), getHeight(), new Color(135, 206, 235, 100)  // Sky blue with transparency
                );
//                Applies the gradient as paint.
                g2d.setPaint(gp);
//                Fills a rounded rectangle with the gradient. This is the "glass" look.
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2d.dispose();
            }
        };

        glassPanel.setBounds(100, 90, 600, 400);
        glassPanel.setOpaque(false);
        glassPanel.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 80), 10, true));
        glassPanel.setLayout(null);  

        // Welcome label
        JLabel label = new JLabel("Welcome to Mood Tunes");
        label.setBounds(100, 120, 500, 30);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 34));
        glassPanel.add(label);
        
        //tagline label;
        JLabel tagline = new JLabel("Set your own mood");
        tagline.setBounds(230,160,400,20);
        tagline.setForeground(Color.magenta);
        tagline.setFont(new Font("Dialog",Font.ITALIC,18));
        
        //start button 
        startBtn.setBounds(250,300,120,40);
        startBtn.addActionListener(this);
        
        
        glassPanel.add(startBtn);
        glassPanel.add(tagline);

        this.add(glassPanel);
        
        this.setVisible(true);
    }

   

    
    	//adding action listener 
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource() == startBtn) {
			//System.out.println("button clicked");
			this.dispose();
			new MusicListPage();
			
		}
		
	}
}
