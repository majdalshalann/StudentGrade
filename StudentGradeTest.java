package studentgrade;

import org.junit.Test;
import static org.junit.Assert.*;
public class StudentGradeTest{
    @Test
    public void testGetGrade95(){
        // testing high score
        System.out.println("Testing grade for 95");
        int mark= 95;
        String expResult= "A";
        String result = studentGrade.getGrade(mark);
        assertEquals(expResult,result);
        
    }

 @Test
    public void testGetGrade85(){
        // testing mid score
        System.out.println("Testing grade for 85");
        int mark= 85;
        String expResult= "B";
        String result = studentGrade.getGrade(mark);
        assertEquals(expResult,result);
        
    }

 @Test
    public void testGetGrade75(){
        // testing low score (fail)
        System.out.println("Testing grade for 75");
        int mark= 75;
        String expResult= "F";
        String result = studentGrade.getGrade(mark);
        assertEquals(expResult,result);
        
    }
}