/* Q.1 Define a class Circle with member variable radius. Provide
             methods like, setRadius, getRadius, getArea,
             getCircumferene. Use wrapper classes instead of primitives.
 */
class circle{
    Double radius;
    void setRadius(Double r){
        radius= r;  // in cm
    }
    Double getRadius(){
       return radius;
    }
    Double getArea(){
        return 3.14*radius*radius;
    }
    Double getCircumference(){
        return 2*3.14*radius;

    }
    void getCircleDetails(){
        System.out.println("Area is "+getArea());
        System.out.println("radius is "+getRadius()+"cm");
        System.out.println("circumference is "+getCircumference());
    }

}
/* Q.2 Define a class MarkSheet with properties to hold marks of
            five subjects (like,physics, mathematics, chemistry, English
            and Hindi). Provide setters and getters.Use Wrapper
            classes instead of primitives.
 */

class markSheet{
    Integer pMarks,mMarks,cMarks,eMarks,hMarks;
    void setPhysicsMarks(Integer p){
        pMarks= p;
    }
    void setMathMarks(Integer m){
         mMarks= m;
    }
    void setChemistryMarks(Integer c){
        cMarks= c;
    }
    void setEnglishMarks(Integer e){
        eMarks= e;
    }
    void setHindiMarks(Integer h){
        hMarks= h;
    }
    void getMarksDetails(){
        System.out.println("physics marks: "+pMarks);
        System.out.println("chemistry marks: "+cMarks);
        System.out.println("hindi marks: "+hMarks);
        System.out.println("english marks: "+eMarks);
        System.out.println("maths marks: "+mMarks);
    }

// Q.03 In Question 2, provide a method to find maximum marks.



}

public class Main {
    public static void main(String []args){
        circle c;
        c=new circle();
        c.setRadius(7.5);
    //    c.getCircleDetails();   // soln for Q.1

    //for Question 02
         markSheet m1;
         m1=new markSheet();
         m1.setPhysicsMarks(76);
         m1.setMathMarks(28);
         m1.setChemistryMarks(82);
         m1.setHindiMarks(92);
         m1.setEnglishMarks(76);
         m1.getMarksDetails();

    //for Question 03

    }
}
