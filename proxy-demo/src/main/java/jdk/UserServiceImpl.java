package jdk;

public class UserServiceImpl implements UserService{
    @Override
    public void addUser(String name) {
        System.out.println("添加用户: "+name);
    }

    @Override
    public String getUser(Integer id) {
        System.out.println("查询用户:  "+id);
        return "用户:"+id;
    }
}
