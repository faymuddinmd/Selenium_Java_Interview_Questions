package Polymorphism;

public class Box_constructor {
	
	double width, height, depth;
	
	Box_constructor()
	{
		width = height = depth=0;
	}
	
	Box_constructor(double w, double h, double d)
	{
	    width = w;
	    height = h;
	    depth = d;		
	}
	
	Box_constructor(double len)
	{
		width = height = depth = len;
	}
	
	double volume()
	{
		return(width*height*depth);
	}

}
