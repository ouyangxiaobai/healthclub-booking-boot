package com.yuanlrc.base.constant;

import com.yuanlrc.base.bean.CodeMsg;

import java.util.Arrays;
import java.util.List;

/**
 * 系统运行时的常量
 * @author Administrator
 *
 */
public class RuntimeConstant {

	public static String RUNTIME_ERROR_VIEW = "error/runtime_error";


	//登录拦截器无需拦截的url
	public static List<String> loginExcludePathPatterns = Arrays.asList(
			"/system/login",
			"/admin/css/**",
			"/system/auth_order",
			"/admin/fonts/**",
			"/admin/js/**",
			"/admin/images/**",
			"/error",
			"/photo/view",
			"/cpacha/generate_cpacha",
			"/admin/bootstrap-datepicker/**",
			"/admin/bootstrap-select/**",
			"/admin/ueditor/**",
			"/home/**",
			"/admin/payOrderLog/add",
			"/pay/**",
			"/test/**"
	);
	//权限拦截器无需拦截的url
	public static List<String> authorityExcludePathPatterns = Arrays.asList(
			"/system/login",
			"/system/index",
			"/system/auth_order",
			"/system/no_right",
			"/admin/css/**",
			"/admin/fonts/**",
			"/admin/js/**",
			"/admin/images/**",
			"/error",
			"/cpacha/generate_cpacha",
			"/system/logout",
			"/system/update_userinfo",
			"/system/update_pwd",
			"/photo/view",
			"/admin/bootstrap-datepicker/**",
			"/admin/bootstrap-select/**",
			"/admin/ueditor/**",
			"/home/**",
			"/admin/payOrderLog/add",
			"/pay/**","/test/**"


	);

	//前台登录拦截器无需拦截的url
	public static List<String> homeLoginExcludePathPatterns = Arrays.asList(
			"/admin/**",
			"/home/css/**",
			"/home/images/**",
			"/home/js/**",
			"/home/index/**",
			"/home/layui/**",
			"/home/login/**",
			"/system/**",
			"/cpacha/generate_cpacha",
			"/photo/view",
			"/error",
			"/upload/upload_photo",
			"/home/itemReserve/add",
			"/home/coupleBack/add",
			"/home/report/add",
			"/home/staffReserve/add",
			"/pay/**",
			"/home/plan/add","/test/**"
	);

	//前台全局拦截器无需拦截的url
	public static List<String> homeGlobalExcludePathPatterns = Arrays.asList(
			"/admin/**",
			"/home/css/**",
			"/home/images/**",
			"/home/js/**",
			"/home/layui/**",
			"/system/**",
			"/cpacha/generate_cpacha",
			"/photo/view",
			"/home/itemReserve/**",
			"/pay/**",
			"/home/plan/add",
			"/test/**"
	);
}

