public class Student {
    private int id;
    private String name;
    private String major;
    private double gpa;
    private int credits;
    public Student(String name, int id, String major){
        setName(name);
        setMajor(major);
        setId(id);
        this.gpa=0.0;
        this.credits=0; }
    public String getName(){
        return name;
    }
    public String getMajor(){
        return major;
    }
    public int getId(){
        return id;
    }
    public double getGpa(){
        return gpa;
    }
    public int getCredits(){
        return credits;
    }
    public void setName(String name){
        if (name==null||name.trim().isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name=name;
    }
    public void setMajor(String major){
        if (major==null ||major.trim().isEmpty()){
            throw new IllegalArgumentException("Major cannot be empty");
        }
        this.major=major;
    }
    public void setId(int id){
        if (id<=0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        this.id=id;
    }
    public void setCredits(int credits){
        if (credits<0) {
            throw new IllegalArgumentException("Credits cannot be negative");
        }
        this.credits=credits;
    }
    public void addCredits(int c){
        if(c<0){
            throw new IllegalArgumentException("Cannot add negative credits");
        }
        this.credits+=c;
    }
    public void setGpa(double gpa){
        if (gpa<0.0 || gpa>4.0){
            throw new IllegalArgumentException("GPA must be between 0 and 4");
        }
        this.gpa=gpa;
    }
    public boolean isHonors(){
        return gpa>=3.5;
    }
    public void updateGpa(double newGpa){
        setGpa(newGpa);}
    @Override
    public String toString(){
        return String.format("Student[name=%s,id=%d,major=%s, gpa=%.2f, credits=%d, honors=%b]",
        name, id, major, gpa, credits, isHonors());
    }
}
