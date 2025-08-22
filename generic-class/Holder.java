
public class Holder {

    private Object data;

    public Holder(Object data) {    //data-->local variable-->stack
        this.data = data;           //instantiated -->heap-->this keyword tells that the variable need to be searched in heap memory
    }
// 1.memory allocation
// 2.default value iniitialization
// 3.reference generator
// 4.constructor called
// 5.reference given to constructor

// we dont need this method for static variable
// object with many references need this method to avoid memory leak
    public Object getData() {
        return data;           //return this.data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return data.toString();
    }

}
