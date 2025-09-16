package com.example.work3;

import com.example.work3.entity.Manager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;
import cn.hutool.core.bean.BeanUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;


@SpringBootTest
class Work3ApplicationTests {
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Test
    void testString() {
        // 1.String实现网页访问量
        stringRedisTemplate.opsForValue().set("sunxiandong:visitcount:web1", "0");
        // 访问量增加
        for (int i = 0; i < 10; i++) {
            stringRedisTemplate.opsForValue().increment("sunxiandong:visitcount:web1");
        }
        // 获取访问量
        String cnt = stringRedisTemplate.opsForValue().get("sunxiandong:visitcount:web1");
        System.out.println("web1的访问量为：" + cnt);
    }

    @Test
    void testHash() {
        Manager manager = new Manager(1, "123456", "sun",
                "666", "bank", "1");

        // 使用 Hutool 将对象转为 Map
        Map<String, Object> managerMap = BeanUtil.beanToMap(manager);

        // 由于 StringRedisTemplate 需要 Map<String, String>，需确保所有值为 String
        Map<String, String> stringMap = new HashMap<>();
        managerMap.forEach((key, value) -> stringMap.put(key, String.valueOf(value)));

        // 存入 Redis
        stringRedisTemplate.opsForHash().putAll("sunxiandong:manager:1", stringMap);

        // 读取
        Map<Object, Object> map = stringRedisTemplate.opsForHash().entries("sunxiandong:manager:1");
        System.out.println(map);
    }

    @Test
    void testList() {

        String key = "sunxiandong:msglist";
        // 存入消息流
        stringRedisTemplate.opsForList().leftPush(key, "hello");
        stringRedisTemplate.opsForList().leftPush(key, "world");
        stringRedisTemplate.opsForList().leftPush(key, "!");

        // 读取消息
        List<String> msgList = stringRedisTemplate.opsForList().range(key, 0, 5);
        System.out.println(msgList);
    }

    @Test
    void testSet() {
        String key = "sunxiandong:like:user1";
        String key2 = "sunxiandong:like:user2";
        // 记录user1的关注情况
        stringRedisTemplate.opsForSet().add(key, "sun");
        stringRedisTemplate.opsForSet().add(key, "zhao");
        stringRedisTemplate.opsForSet().add(key, "li");
        stringRedisTemplate.opsForSet().add(key, "zhang");

        // 查看点赞列表
        Set<String> members = stringRedisTemplate.opsForSet().members(key);
        System.out.println("用户1的点赞列表" + members);

        // 取消关注
        stringRedisTemplate.opsForSet().remove(key, "sun");

        // 查看用户1点赞列表
        members = stringRedisTemplate.opsForSet().members(key);
        System.out.println("用户1的点赞列表" + members);

        // 记录user2的关注情况
        stringRedisTemplate.opsForSet().add(key2, "li");
        stringRedisTemplate.opsForSet().add(key2, "zhang");

        // 查看用户2点赞列表
        members = stringRedisTemplate.opsForSet().members(key2);
        System.out.println("用户2的点赞列表" + members);

        // 查看user1和user2的共同关注
        Set<String> intersect = stringRedisTemplate.opsForSet().intersect(key, key2);
        System.out.println("共同关注列表：" + intersect);
    }

    @Test
    void testZSet() {
        String key = "sunxiandong:score";

        // 录入成绩
        stringRedisTemplate.opsForZSet().add(key, "sun", 100);
        stringRedisTemplate.opsForZSet().add(key, "liu", 90);
        stringRedisTemplate.opsForZSet().add(key, "zhang", 70);
        stringRedisTemplate.opsForZSet().add(key, "zhao", 20);

        // 获取sun的排名
        System.out.println("sun的排名：" + stringRedisTemplate.opsForZSet().reverseRank(key, "sun"));

        // 获取sun的分数
        System.out.println("sun的分数：" + stringRedisTemplate.opsForZSet().score(key, "sun"));

        // 获取排行榜
        Set<String> range = stringRedisTemplate.opsForZSet().reverseRange(key, 0, 5);
        System.out.println("排行榜：" + range);


    }

}
