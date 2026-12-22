import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.example.common.SystemConstants;
import com.example.md5.PasswordUtil;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * @author WuJianQiang
 * @date : 2024/5/11
 */
public class Test {
    public static void main(String[] args) throws UnsupportedEncodingException {
//        System.out.println(PasswordUtil.generate("123456", SystemConstants.PASSWORD_KEY));
        Date date = DateUtil.date();
//        DateTime dateTime = DateUtil.beginOfWeek(date);
//        System.out.println(dateTime);
//        System.out.println(DateUtil.dayOfWeek(date));
//        DateTime dateTime2 = new DateTime("2024-05-12 12:34:23", DatePattern.NORM_DATETIME_FORMAT);
//        System.out.println(dateTime2.getFirstDayOfWeek());
//        System.out.println(dateTime2.dayOfWeekEnum());
//        System.out.println(DateUtil.beginOfWeek(date));
//        System.out.println(DateUtil.endOfWeek(date));
//
//        System.out.println(DateUtil.beginOfDay(date));
//        System.out.println(DateUtil.endOfDay(date));
        System.out.println(date);
        Date ndate = DateUtil.offsetDay(date, -1);
        System.out.println(DateUtil.beginOfDay(ndate));
        System.out.println(DateUtil.endOfDay(ndate));

        Date endDate = DateUtil.endOfDay(DateUtil.parseDate("2024-05-21 23:59:59"));
        LocalDateTime ldt2 = LocalDateTimeUtil.of(endDate);
        LocalDateTime ldt = LocalDateTime.now();
        Duration du = Duration.between(ldt, ldt2);
        System.out.println("间隔\n"+du.toDays()+"天"+du.toHours()+"小时"+du.toMinutes()+"分钟" +
                du.toMillis()+"毫秒"+du.toNanos()+"纳秒");

        String json = "{\"hospitalId\":1,\"nurseName\":\"张三\",\"nurseUserId\":95}";
        System.out.println(URLEncoder.encode(json, "utf-8"));
//        LocalDate ldt = LocalDateTimeUtil.of(dateTime2).toLocalDate();
//        System.out.println(LocalDateTimeUtil.dayOfWeek(ldt));
    }

}
