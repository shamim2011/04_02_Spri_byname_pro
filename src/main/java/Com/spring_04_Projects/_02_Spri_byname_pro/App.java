package Com.spring_04_Projects._02_Spri_byname_pro;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
    	// Instructing spring framwork to start its activity
    	ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("Byname.xml");
    	
    	Engine engobj1=(Engine)ctx.getBean("eng1");
        System.out.println( engobj1 );
        
        Engine engobj2=(Engine)ctx.getBean("eng");
        System.out.println( engobj2);
        
        Car carobj=(Car)ctx.getBean("cr");
        System.out.println( carobj);
    }
}
