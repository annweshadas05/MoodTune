package pack;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class NavBarPanel extends JPanel{

	public NavBarPanel() {
		// TODO Auto-generated constructor stub
//		this.setBounds(0,0,800,100);
		this.setBounds(0, 0, 800, 50);
        this.setOpaque(false);
//        this.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 80),0, true));
        this.setLayout(null);
        
//        adding back button to the navbar
        RoundButton button = new RoundButton("<");
//        button.setPreferredSize(new Dimension(20, 20));
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setBounds(15,3,45,45);
        
        this.add(button);
		
		
		
	}
	
	@Override
	protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
//        Create a new drawing context.
        Graphics2D g2d = (Graphics2D) g.create();

        // Gradient for glass effect (blue to pink)
//        This is what adds the gradient effect with transparency (alpha = 100).
        GradientPaint gp = new GradientPaint(
                0, 0, new Color(255, 105, 180, 100),  // Pink with transparency
                getWidth(), getHeight(), new Color(135, 206, 235, 100)  // Sky blue with transparency
        );
//        Applies the gradient as paint.
        g2d.setPaint(gp);
//        Fills a rounded rectangle with the gradient. This is the "glass" look.
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 0, 0);
        g2d.dispose();
    }

}
