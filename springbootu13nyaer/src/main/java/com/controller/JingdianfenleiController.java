package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.JingdianfenleiEntity;
import com.entity.view.JingdianfenleiView;

import com.service.JingdianfenleiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 景点分类
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-11 22:12:46
 */
@RestController
@RequestMapping("/jingdianfenlei")
public class JingdianfenleiController {
    @Autowired
    private JingdianfenleiService jingdianfenleiService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JingdianfenleiEntity jingdianfenlei,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JingdianfenleiEntity> ew = new EntityWrapper<JingdianfenleiEntity>();


        //查询结果
		PageUtils page = jingdianfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jingdianfenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JingdianfenleiEntity jingdianfenlei, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JingdianfenleiEntity> ew = new EntityWrapper<JingdianfenleiEntity>();

        //查询结果
		PageUtils page = jingdianfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jingdianfenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JingdianfenleiEntity jingdianfenlei){
       	EntityWrapper<JingdianfenleiEntity> ew = new EntityWrapper<JingdianfenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jingdianfenlei, "jingdianfenlei")); 
        return R.ok().put("data", jingdianfenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JingdianfenleiEntity jingdianfenlei){
        EntityWrapper< JingdianfenleiEntity> ew = new EntityWrapper< JingdianfenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jingdianfenlei, "jingdianfenlei")); 
		JingdianfenleiView jingdianfenleiView =  jingdianfenleiService.selectView(ew);
		return R.ok("查询景点分类成功").put("data", jingdianfenleiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JingdianfenleiEntity jingdianfenlei = jingdianfenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jingdianfenlei,deSens);
        return R.ok().put("data", jingdianfenlei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JingdianfenleiEntity jingdianfenlei = jingdianfenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jingdianfenlei,deSens);
        return R.ok().put("data", jingdianfenlei);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增景点分类") 
    public R save(@RequestBody JingdianfenleiEntity jingdianfenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jingdianfenlei);
        jingdianfenleiService.insert(jingdianfenlei);
        return R.ok().put("data",jingdianfenlei.getId());
    }
    
    /**
     * 前台保存
     */
    @SysLog("新增景点分类")
    @RequestMapping("/add")
    public R add(@RequestBody JingdianfenleiEntity jingdianfenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jingdianfenlei);
        jingdianfenleiService.insert(jingdianfenlei);
        return R.ok().put("data",jingdianfenlei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改景点分类")
    public R update(@RequestBody JingdianfenleiEntity jingdianfenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jingdianfenlei);
        //全部更新
        jingdianfenleiService.updateById(jingdianfenlei);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除景点分类")
    public R delete(@RequestBody Long[] ids){
        jingdianfenleiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
