package Bai5;

public class Main {

    public static void main(String[] args) {

        SuperAdmin superadmin = new SuperAdmin();

        superadmin.logActivity("Delete user account");
    }
}
interface UserActions {

    default void logActivity(String activity) {
        System.out.println("User action: " + activity);
    }
}
interface AdminActions {
    default void logActivity(String activity) {
        System.out.println("Admin action: " + activity);
    }
}
class SuperAdmin implements UserActions, AdminActions {
    @Override
    public void logActivity(String activity) {
        AdminActions.super.logActivity(activity);
    }
}