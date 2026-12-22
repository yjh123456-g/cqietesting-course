import com.example.service.BaseNurseInfoService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * @author WuJianQiang
 * @date : 2024/5/26
 */
@SpringBootTest(classes = com.example.ostomyApplication.class)
@RunWith(SpringRunner.class)
public class CreateNurseQRcode {
    @Resource
    private BaseNurseInfoService baseNurseInfoService;

    @Test
    public void createQR(){
        baseNurseInfoService.getQrCode(95);
    }
}
