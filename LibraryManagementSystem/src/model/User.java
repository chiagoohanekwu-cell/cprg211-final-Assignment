package model;

public abstract class User {
    protected int userId;
    protected String name;
    protected String email;

    public abstract void login();
    public abstract void logout();
}
