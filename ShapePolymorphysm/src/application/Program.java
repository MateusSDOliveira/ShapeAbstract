package application;
import java.util.*;

import Entities.Rectangle;
import Entities.Circle;
import Entities.Shape;
import Entities.enums.Color;
public class Program {

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		
		List<Shape> list = new ArrayList<>();
		
		System.out.print("Enter the number of shapes: ");
		int n = keyboard.nextInt();
			for(int i=0; i<n;i++) {
				System.out.println("Shape #"+(i+1)+" data: ");
				System.out.print("Rectangle or Circle (r/c)");
				char ch = keyboard.next().charAt(0);
				System.out.print("color (BLACK/BLUE/RED): ");
				Color color = Color.valueOf(keyboard.next());
				if(ch == 'r') {
					 System.out.print("Width:");
					 double width=keyboard.nextDouble();
					 System.out.print("Heigth:");
					 double heigth=keyboard.nextDouble();
					 list.add(new Rectangle(color, width, heigth));
				 }
				else if(ch == 'c') {
					System.out.print("Enter radius: ");
					double radius=keyboard.nextDouble();
					list.add(new Circle(color, radius));
				}
				else {
					System.out.println("Invalid Option!\n Try Again!");
				}
				

			}
			System.out.println();
			System.out.println("Shape Areas: ");
			for(Shape shape: list) {
				System.out.println(String.format("%.2f", shape.area()));
			}
		
		keyboard.close();
	}

}
