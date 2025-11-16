    public class Method { //class method is created
        private int length;  // access specifier (private) is used to restrict the access of variables of class
        private int breadth;
        public int getlength() { //getter method is created to get the value of the length
            return length;
        }
        public void setlength(int l){ //setter ethod is used to set the value of length
            this.length= l;  // this is used to identify the variable and differentiate the class attribute and parameter
        }
        public int getbreadth(){ //
            return breadth;
        }
        public void setbreadth(int b){
            this.breadth= b;
        }  
        public static void main(String[] args)
    {
        Method m= new Method();
        m.setlength(10);
        m.setbreadth(20);
        System.out.println("length is:"+ m.getlength());
        System.out.println("breadth is:"+ m.getbreadth());
        System.out.println("The area of rectangle is:" +(m.getlength()*m.getbreadth()));
    }
    }

