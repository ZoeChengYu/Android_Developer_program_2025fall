// interface
interface CPR {
    public void doCPR();
}

interface Drive {
    public void doDrive();
}

// Doctor 類別，會 CPR
class Doctor implements CPR {
    public void show() {
        System.out.println("I am a doctor!");
    }

    @Override
    public void doCPR() {
        System.out.println("I am a doctor!");
        System.out.println("Of course, I can do CPR!");
    }
}

// Driver 類別，會開車
class Driver implements Drive {
    public void show() {
        System.out.println("I am a driver!");
    }

    @Override
    public void doDrive() {
        System.out.println("I am a driver!");
        System.out.println("Of course, I can drive!");
    }
}

// 同時是 Doctor 也是 Driver
class DoctorDriver implements CPR, Drive {
    public void show() {
        System.out.println("I am a doctor AND a driver!");
    }

    @Override
    public void doCPR() {
        System.out.println("I am a doctor AND a driver!");
        System.out.println("Yes, I can do CPR!");
    }

    @Override
    public void doDrive() {
        System.out.println("I am a doctor AND a driver!");
        System.out.println("Yes, I can drive!");
    }
}

// 測試程式
public class Main {
    public static void main(String[] args) {
        Doctor d1 = new Doctor();
        d1.show();
        d1.doCPR();

        Driver d2 = new Driver();
        d2.show();
        d2.doDrive();

        DoctorDriver dd = new DoctorDriver();
        dd.show();
        dd.doCPR();
        dd.doDrive();
    }
}
