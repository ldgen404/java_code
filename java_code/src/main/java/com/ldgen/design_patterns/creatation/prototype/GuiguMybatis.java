package com.ldgen.design_patterns.creatation.prototype;

import java.util.HashMap;
import java.util.Map;

//原型模式是一种创建型设计模式，用于在不通过 new 关键字创建对象的情况下，通过克隆已有对象来创建新的对象。

public class GuiguMybatis {

    //缓存User。序列化和反序列化-深克隆 这是一个缓存池，用来存储从数据库查到的“原型对象”。
    private Map<String, User> userCache = new HashMap<String, User>();

    /**
     * 从数据库里查询数据源
     * @param username
     * @return
     * @throws Exception
     */
   public User getUser(String username) throws Exception {
        User user = null;

        //缓存中没有对象
        if (!userCache.containsKey(username)) {
            //查询数据库
            user = getgetUserFromDb(username);
        }else{
            //从胡拿出中直接拿，脏缓存问题
            //原型已经拿到，但不能直接给（本人）
             user = userCache.get(username);
            System.out.println("从缓存中拿到的是："+user);
             user = (User)user.clone();
        }
        return  null;
    }

    private User getgetUserFromDb(String username) throws Exception {
        System.out.println("从数据库查到:" + username);
        User user = new User();
        user.setUsername(username);
        user.setAge(18);
        //给缓存中放一个clone
        userCache.put(username, (User) user.clone());
        return user;
    }


}
