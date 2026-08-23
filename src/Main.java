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

class markSheet {
    Integer pMarks;
    Integer mMarks;
    Integer cMarks;
    Integer eMarks;
    Integer hMarks;

    void setPhysicsMarks(Integer p) {
        pMarks = p;
    }

    void setMathMarks(Integer m) {
        mMarks = m;
    }

    void setChemistryMarks(Integer c) {
        cMarks = c;
    }

    void setEnglishMarks(Integer e) {
        eMarks = e;
    }

    void setHindiMarks(Integer h) {
        hMarks = h;
    }

    void getMarksDetails() {
        System.out.println("physics marks: " + pMarks);
        System.out.println("chemistry marks: " + cMarks);
        System.out.println("hindi marks: " + hMarks);
        System.out.println("english marks: " + eMarks);
        System.out.println("maths marks: " + mMarks);
    }


    // Q.03 In Question 2, provide a method to find maximum marks.

    /* Q.04 In Question 2, provide a method to find average of marks in all subjects.
     int
    */
    Integer getAverage() {
        return (pMarks + cMarks + hMarks + eMarks + mMarks) / 5;
    }

    void showAverage() {
        System.out.println("average is: " + getAverage());
    }

    /* Q.05 In question 2, provide a method to find result as pass or fail.
               Passing marks is taken as
     */
    public Integer getResult(Integer p){
     Integer passingcriteria= p;
        if (pMarks == null || pMarks < passingcriteria || mMarks == null ||
                mMarks < passingcriteria || cMarks == null || cMarks < passingcriteria
                || eMarks == null || eMarks < passingcriteria || hMarks == null || hMarks < passingcriteria) {
            return 0;
        } else {
            return 1;
        }
    }

    public void showFinalResult(Integer p) {
        Integer passingcriteria= p ;
        if (getResult(passingcriteria) ==0) {
            System.out.println("student is fail");
        } else {
            System.out.println("student is pass");
        }
    }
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
         m1.setPhysicsMarks(97);
         m1.setMathMarks(35);
         m1.setChemistryMarks(82);
         m1.setHindiMarks(92);
         m1.setEnglishMarks(76);
    //     m1.getMarksDetails();

    // for Question 04

    //     m1.showAverage();   // soln for Q.04


    //    for Question no.05;

    //    m1.showFinalResult(30);  // sol q.5

    }

//
}
