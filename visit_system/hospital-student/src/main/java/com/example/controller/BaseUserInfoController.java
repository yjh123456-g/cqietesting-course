package com.example.controller;

import com.example.common.FileUtils;
import com.example.config.AuthenticationFilter;
import com.example.dto.base.ResultBase;
import com.example.dto.basePatientDto.MyHeadUrlAndNameDto;
import com.example.dto.baseUserDto.*;
import com.example.dto.essayKnowledgeDto.KnowledgeDto;
import com.example.exception.BizAssertUtils;
import com.example.jwt.ThreadLocalTokenContextHolder;
import com.example.pojo.BaseUserInfo;
import com.example.service.BasePatientInfoService;
import com.example.service.BaseUserInfoService;
import com.example.service.EssayKnowledgePushService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.ServletOutputStream;
import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author cyl
 * @since 2023年02月01日
 */
@RestController
@RequestMapping("/baseUserInfo")
@Api(value = "UserController",tags = "用户接口文档")
@Slf4j
public class BaseUserInfoController {

    @Autowired
    private BaseUserInfoService userInfoService;
    @Autowired
    private BasePatientInfoService patientInfoService;
    @Autowired
    private EssayKnowledgePushService knowledgePushService;

    @Autowired
    FileUtils fileUtils;

    @ApiOperation("下载二维码图片")
    @PostMapping("/getQrCodeImg/{qrCodeImg}")
    public void getQrCodeImg(HttpServletResponse response, @PathVariable String qrCodeImg) throws IOException {
        response.setContentType("image/jpeg;charset=utf-8");
        response.setHeader("Content-Disposition", "inline;");
        ServletOutputStream outputStream = response.getOutputStream();
        outputStream.write(Files.readAllBytes(Paths.get(qrCodeImg)));
        outputStream.flush();
        outputStream.close();
    }

    @ApiOperation("头像图片下载")
    @GetMapping("/getHeadImage/{userId}")
    public void getImage(HttpServletResponse response, @PathVariable("userId") Integer userId) throws IOException {
        response.setContentType("image/jpeg;charset=utf-8");
        response.setHeader("Content-Disposition", "inline;");
        BaseUserInfo userByUserId = userInfoService.getUserByUserId(userId);
//        String headUrl = userByUserId.getHeadUrl();
        ServletOutputStream outputStream = response.getOutputStream();
//        outputStream.write(Files.readAllBytes(Paths.get(headUrl)));
        outputStream.flush();
        outputStream.close();
    }

    @ApiOperation("护理只是文章图片下载")
    @GetMapping("/getEssayImage/{knowledgeId}")
    public void getEssayImage(HttpServletResponse response, @PathVariable("knowledgeId") Integer knowledgeId) throws IOException {
        response.setContentType("image/jpeg;charset=utf-8");
        response.setHeader("Content-Disposition", "inline;");
        KnowledgeDto knowledgeDto = knowledgePushService.selectKnowledgeById(knowledgeId);
        String EssayUrl = knowledgeDto.getContent();
        ServletOutputStream outputStream = response.getOutputStream();
        outputStream.write(Files.readAllBytes(Paths.get(EssayUrl)));
        outputStream.flush();
        outputStream.close();
    }


    @ApiOperation("注册患者")
    @PostMapping("/enroll")
    @ApiParam(value = "注册信息对象",required = true)
    public ResultBase<ReturnLoginDto> enroll( @RequestBody @Validated EnrollDto enrollDto,HttpServletRequest request){
        String token = request.getHeader("Authorization");
//        BizAssertUtils.isFalse(AuthenticationFilter.tokenOnlineList.contains(token),"您已经登录");
        ReturnLoginDto enroll = userInfoService.enroll(enrollDto);
        return ResultBase.successData(enroll);
    }


    @ApiOperation("二维码生成接口")
    @GetMapping ("/getQrCode")
    public ResultBase<String> getQrCode(@ApiParam(value = "用户id",required = true)@RequestParam Integer userId){
        String qrCodePath = userInfoService.getQrCode(userId);
        return ResultBase.successData(qrCodePath);
    }


//    @ApiOperation("获取患者修改前信息")
//    @GetMapping("/getBaseUserInfoById")
//    public ResultBase<BasePatientInfoDto> getBaseUserInfo(@ApiParam(value = "患者id",required = true)@RequestParam Integer patientId){
//        BasePatientInfoDto baseUserInfo = userInfoService.getBaseUserInfo(patientId);
//        return ResultBase.successData(baseUserInfo);
//    }

//    @ApiOperation("患者信息修改接口")
//    @PostMapping("/updateUserInfo")
//    public ResultBase<Void> UpdateUserInfo(@ApiParam(value = "修改页面基础信息表",required = true)@RequestBody BasePatientInfoDto userInfoDto){
//        System.out.println(userInfoDto);
//        Boolean flag = patientInfoService.UpdateUserInfo(userInfoDto);
//        if(flag)
//             return ResultBase.success("修改成功");
//        return ResultBase.fail("修改失败");
//    }

//    @ApiOperation("预约链接获取")
//    @PostMapping("/getLink")
//    public ResultBase<String> getLink(@ApiParam(value = "患者id",required = true)@RequestParam Integer patientId){
//        String link = userInfoService.getLink(patientId);
//        return ResultBase.successData(link);
//    }

    @ApiOperation("登录 ：微信登录类型码：010001 手机号登录010002")
    @PostMapping("/login")
    public ResultBase<ReturnLoginDto> getSessionId(@RequestBody LoginDto loginDto){
        System.out.println("登录信息"+loginDto);
        ReturnLoginDto login = userInfoService.Login(loginDto);
        return ResultBase.successData(login);
    }

    @ApiOperation("获取头像和姓名")
    @GetMapping("/getMyInfo")
    public ResultBase<MyHeadUrlAndNameDto> getMyInfo(){
        MyHeadUrlAndNameDto myInfo = userInfoService.getMyInfo();
        return ResultBase.successData(myInfo);
    }

    @ApiOperation("修改密码")
    @PostMapping("/UpdatePassword")
    public ResultBase<Void> updatePassword(@RequestBody @Validated UpdatePasswordDto updatePasswordDto){

        return userInfoService.updatePwd(updatePasswordDto);
    }

//    @ApiOperation("")
//    @PostMapping("")


    @ApiOperation("退出接口")
    @GetMapping("/loginOut")
    public ResultBase<Void> LoginOut(ServletRequest request){
        HttpServletRequest req = (HttpServletRequest) request;
        String token = req.getHeader("Authorization");
        log.info("用户推出{}",token);
        if(AuthenticationFilter.tokenOnlineList.remove(token)){
            ThreadLocalTokenContextHolder.clearContext();
            return ResultBase.success();
        } else {
            return ResultBase.fail();
        }
    }

    @ApiOperation("获取管理员列表")
    @GetMapping("/admin/list")
    public ResultBase<List<UserBaseDto>> adminList(){
        return ResultBase.successData(userInfoService.getAdminList());
    }

    /**
     * 用户分页列表
     */
    @ApiOperation("用户分页列表")
    @PostMapping("/page")
    public ResultBase<List<UserListDto>> page(@RequestBody UserPageDto dto) {
        return userInfoService.queryByPage(dto);
    }

    /**
     * 所有列表
     */
    @ApiOperation("所有用户列表")
    @PostMapping("/list")
    public ResultBase<List<UserListDto>> list(@RequestBody UserPageDto dto) {
        return ResultBase.successData(userInfoService.queryAll(dto));
    }

    /**
     * 根据ID获取用户信息
     */
    @ApiOperation("根据ID获取用户信息")
    @GetMapping("/detail/{id}")
    public ResultBase<UserResultDto> detail(@PathVariable("id") Long id) {
        return ResultBase.successData(userInfoService.queryById(id));
    }

    /**
     * 保存用户信息
     */
    @ApiOperation("保存用户信息")
    @PostMapping("/save")
    public ResultBase<Void> save(@RequestBody UserAddOrUpdateDto dto) {
        Boolean ret = userInfoService.addOrUpdate(dto);
        if(ret)
            return ResultBase.success("保存成功！");
        else
            return ResultBase.fail("保存失败！");
    }

    /**
     * 根据id删除用户信息
     */
    @ApiOperation("根据ID删除用户信息")
    @PostMapping("/remove/{id}")
    public ResultBase<Void> remove(@PathVariable("id") Long id) {
        if(userInfoService.removeOne(id))
            return ResultBase.success("删除成功！");
        else
            return ResultBase.fail("删除失败！");
    }

    /**
     * 根据id批量删除用户信息
     */
    @ApiOperation("根据ID批量删除用户信息")
    @PostMapping("/removes")
    public ResultBase<Void> removeBatch(@RequestBody List<Long> ids) {
        if(userInfoService.removeBatch(ids))
            return ResultBase.success("批量删除成功！");
        else
            return ResultBase.fail("批量删除失败！");
    }

    /**
     * 护士下来列表
     */
    @ApiOperation("护士下来列表")
    @GetMapping("/ddlist/{type}")
    public ResultBase<List<UserDdlDto>> dropDownList(@PathVariable("type") Integer type) {
        return ResultBase.successData(userInfoService.getDropdownList(type));
    }
}

