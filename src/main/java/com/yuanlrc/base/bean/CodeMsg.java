package com.yuanlrc.base.bean;
/**
 * 错误码统一处理类，所有的错误码统一定义在这里
 * @author Administrator
 *
 */
public class CodeMsg {

	private int code;//错误码
	
	private String msg;//错误信息
	
	/**
	 * 构造函数私有化即单例模式
	 * @param code
	 * @param msg
	 */
	private CodeMsg(int code,String msg){
		this.code = code;
		this.msg = msg;
	}
	
	public int getCode() {
		return code;
	}



	public void setCode(int code) {
		this.code = code;
	}



	public String getMsg() {
		return msg;
	}



	public void setMsg(String msg) {
		this.msg = msg;
	}
	
	//通用错误码定义
	//处理成功消息码
	public static CodeMsg SUCCESS = new CodeMsg(0, "success");
	//非法数据错误码
	public static CodeMsg DATA_ERROR = new CodeMsg(-1, "非法数据！");
	public static CodeMsg CPACHA_EMPTY = new CodeMsg(-2, "验证码不能为空！");
	public static CodeMsg VALIDATE_ENTITY_ERROR = new CodeMsg(-3, "");
	public static CodeMsg SESSION_EXPIRED = new CodeMsg(-4, "会话已失效，请刷新页面重试！");
	public static CodeMsg CPACHA_ERROR = new CodeMsg(-5, "验证码错误！");
	public static CodeMsg USER_SESSION_EXPIRED = new CodeMsg(-6, "还未登录或会话失效，请重新登录！");
	public static CodeMsg UPLOAD_PHOTO_SUFFIX_ERROR = new CodeMsg(-7, "图片格式不正确！");
	public static CodeMsg UPLOAD_PHOTO_ERROR = new CodeMsg(-8, "图片上传错误！");
	public static CodeMsg ORDER_SN_ERROR = new CodeMsg(-12, "订单编号错误！");
	public static CodeMsg PHONE_ERROR = new CodeMsg(-13, "手机号错误！");
	public static CodeMsg ORDER_AUTH_ERROR = new CodeMsg(-14, "\u8ba2\u5355\u9a8c\u8bc1\u5931\u8d25\uff0c\u8ba2\u5355\u7f16\u53f7\u6216\u624b\u673a\u53f7\u8f93\u5165\u6709\u8bef\u6216\u8005\u53ef\u80fd\u4f60\u8d2d\u4e70\u7684\u662f\u76d7\u7248\uff0c\u8bf7\u8054\u7cfb\u3010\u733f\u6765\u5165\u6b64\u3011\u5ba2\u670d\uff01");
	
	//后台管理类错误码
	//用户管理类错误
	public static CodeMsg ADMIN_USERNAME_EMPTY = new CodeMsg(-2000, "用户名不能为空！");
	public static CodeMsg ADMIN_PASSWORD_EMPTY = new CodeMsg(-2001, "密码不能为空！");
	public static CodeMsg ADMIN_NO_RIGHT = new CodeMsg(-2002, "您所属的角色没有该权限！");
	
	//登录类错误码
	public static CodeMsg ADMIN_USERNAME_NO_EXIST = new CodeMsg(-3000, "该用户名不存在！");
	public static CodeMsg ADMIN_PASSWORD_ERROR = new CodeMsg(-3001, "密码错误！");
	public static CodeMsg ADMIN_USER_UNABLE = new CodeMsg(-3002, "该用户已被冻结，请联系管理员！");
	public static CodeMsg ADMIN_USER_ROLE_UNABLE = new CodeMsg(-3003, "该用户所属角色状态不可用，请联系管理员！");
	public static CodeMsg ADMIN_USER_ROLE_AUTHORITES_EMPTY = new CodeMsg(-3004, "该用户所属角色无可用权限，请联系管理员！");
	
	//后台菜单管理类错误码
	public static CodeMsg ADMIN_MENU_ADD_ERROR = new CodeMsg(-4000, "菜单添加失败，请联系管理员！");
	public static CodeMsg ADMIN_MENU_EDIT_ERROR = new CodeMsg(-4001, "菜单编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_MENU_ID_EMPTY = new CodeMsg(-4002, "菜单ID不能为空！");
	public static CodeMsg ADMIN_MENU_ID_ERROR = new CodeMsg(-4003, "菜单ID错误！");
	public static CodeMsg ADMIN_MENU_DELETE_ERROR = new CodeMsg(-4004, "该菜单下有子菜单，不允许删除！");
	//后台角色管理类错误码
	public static CodeMsg ADMIN_ROLE_ADD_ERROR = new CodeMsg(-5000, "角色添加失败，请联系管理员！");
	public static CodeMsg ADMIN_ROLE_NO_EXIST = new CodeMsg(-5001, "该角色不存在！");
	public static CodeMsg ADMIN_ROLE_EDIT_ERROR = new CodeMsg(-5002, "角色编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_ROLE_DELETE_ERROR = new CodeMsg(-5003, "该角色下存在用户信息，不可删除！");
	//后台用户管理类错误码
	public static CodeMsg ADMIN_USER_ROLE_EMPTY = new CodeMsg(-6000, "请选择用户所属角色！");
	public static CodeMsg ADMIN_USERNAME_EXIST = new CodeMsg(-6001, "该用户名已存在，请换一个试试！");
	public static CodeMsg ADMIN_USE_ADD_ERROR = new CodeMsg(-6002, "用户添加失败，请联系管理员！");
	public static CodeMsg ADMIN_USE_NO_EXIST = new CodeMsg(-6003, "用户不存在！");
	public static CodeMsg ADMIN_USE_EDIT_ERROR = new CodeMsg(-6004, "用户编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_USE_DELETE_ERROR = new CodeMsg(-6005, "该用户存在关联数据，不允许删除！");
	
	//后台用户修改密码类错误码
	public static CodeMsg ADMIN_USER_UPDATE_PWD_ERROR = new CodeMsg(-7000, "旧密码错误！");
	public static CodeMsg ADMIN_USER_UPDATE_PWD_EMPTY = new CodeMsg(-7001, "新密码不能为空！");
	public static CodeMsg ADMIN_USER_UPDATE_PWD_LENGTH = new CodeMsg(-7001, "新密码长度不能小于4！");

	//后台用户修改密码类错误码
	public static CodeMsg ADMIN_DATABASE_BACKUP_NO_EXIST = new CodeMsg(-8000, "备份记录不存在！");

	//后台职工管理类错误码
	public static CodeMsg ADMIN_STAFF_ADD_ERROR = new CodeMsg(-9000, "职工添加失败，请联系管理员！");
	public static CodeMsg ADMIN_STAFF_EDIT_ERROR = new CodeMsg(-9001, "职工编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_STAFF_DELETE_ERROR = new CodeMsg(-9002, "该职工存在关联数据，不允许删除！");
	public static CodeMsg ADMIN_MOBILE_EXIST = new CodeMsg(-9003, "该手机号已存在，请换一个试试！");
	public static CodeMsg ADMIN_STAFF_ROLE_ERROR = new CodeMsg(-9004, "请先添加职工对应的角色!");

	//后台健身人群管理类错误码
	public static CodeMsg ADMIN_PEOPLE_ADD_ERROR = new CodeMsg(-10000, "健身会员添加失败，请联系管理员！");
	public static CodeMsg ADMIN_PEOPLE_EDIT_ERROR = new CodeMsg(-10001, "健身会员编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_PEOPLE_DELETE_ERROR = new CodeMsg(-10002, "该健身会员存在关联数据，不允许删除！");

	//高级会员管理类错误码
	public static CodeMsg ADMIN_VIP_ADD_ERROR = new CodeMsg(-11000, "高级会员添加失败，请联系管理员！");
	public static CodeMsg ADMIN_VIP_EDIT_ERROR = new CodeMsg(-11001, "高级会员编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_VIP_DELETE_ERROR = new CodeMsg(-11002, "该高级会员下有关联数据，不允许删除！");
	public static CodeMsg ADMIN_VIP_ADD1_ERROR = new CodeMsg(-11003, "高级会员只能添加一个");

	//会员特权管理类错误码
	public static CodeMsg ADMIN_VIP_PRIVILEGE_ADD_ERROR = new CodeMsg(-12000, "会员特权添加失败，请联系管理员！");
	public static CodeMsg ADMIN_VIP_PRIVILEGE_EDIT_ERROR = new CodeMsg(-12001, "会员特权添加失败，请联系管理员！");
	public static CodeMsg ADMIN_VIP_PRIVILEGE_DELETE_ERROR = new CodeMsg(-12002, "该会员特权下有关联数据，不允许删除！");
	public static CodeMsg ADMIN_NAME_EXIST = new CodeMsg(-12003, "该名称已存在，请换一个试试！");

	//健身项目管理类错误码
	public static CodeMsg ADMIN_ITEM_ADD_ERROR = new CodeMsg(-13000, "健身项目添加失败，请联系管理员！");
	public static CodeMsg ADMIN_ITEM_EDIT_ERROR = new CodeMsg(-13001, "健身项目编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_ITEM_DELETE_ERROR = new CodeMsg(-13002, "该健身项目下有关联数据，不允许删除！");
	public static CodeMsg ADMIN_ITEM_NAME_ISE_ERROR = new CodeMsg(-13000, "项目添加失败，项目名称不能重复!");


	//健身百科管理类错误码
	public static CodeMsg ADMIN_ENCYCLOPEDIA_ADD_ERROR = new CodeMsg(-14000, "健身百科添加失败，请联系管理员！");
	public static CodeMsg ADMIN_ENCYCLOPEDIA_EDIT_ERROR = new CodeMsg(-14001, "健身百科编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_ENCYCLOPEDIA_DELETE_ERROR = new CodeMsg(-14002, "该健身百科下有关联数据，不允许删除！");

	//健身器材管理类错误码
	public static CodeMsg ADMIN_INSTRUMENT_ADD_ERROR = new CodeMsg(-15000, "健身器材添加失败，请联系管理员！");
	public static CodeMsg ADMIN_INSTRUMENT_EDIT_ERROR = new CodeMsg(-15001, "健身器材编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_INSTRUMENT_DELETE_ERROR = new CodeMsg(-15002, "该健身器材下有关联数据，不允许删除！");
	public static CodeMsg ADMIN_INSTRUMENT_NAME_ISE_ERROR = new CodeMsg(-15000, "健身器材添加失败，健身器材名称不能重复");


	//前台登录管理类错误码
	public static CodeMsg HOME_LOGIN_MOBILE_IDNUMBER_ERROR = new CodeMsg(-16000, "手机号不正确");
	public static CodeMsg HOME_LOGIN_PASSWORD_ERROR = new CodeMsg(-16000, "密码不能为空");
	public static CodeMsg HOME_LOGIN_NO_EXIST = new CodeMsg(-16001,"该手机号用户暂未成为普通会员!如有健身想法请联系相关工作人员!");
	public static CodeMsg HOME_LOGIN_IDNUMBER_NO_EXIST = new CodeMsg(-16002,"身份证号输入错误");
	public static CodeMsg HOME_LOGIN_PASSOWRD1_NO_EXIST = new CodeMsg(-16002,"密码输入错误");
	public static CodeMsg HOME_UPDATE_PASSOWRD1_NO_EXIST = new CodeMsg(-16002,"忘记密码失败!请联系管理员!");
	public static CodeMsg HOME_LOGIN_PASSWORD_EQ_ERROR = new CodeMsg(-16000, "两次密码输入不一致!");
	public static CodeMsg HOME_LOGIN_PASSWORD_EQ1_ERROR = new CodeMsg(-16000, "旧密码错误!");
	public static CodeMsg HOME_UPDATE_PASSOWRD11_NO_EXIST = new CodeMsg(-16002,"修改密码失败!请联系管理员!");


	//健身项目预定管理类错误码
	public static CodeMsg HOME_HOMEPEOPLE_NULL_ERROR = new CodeMsg(-17000, "请登录后再预定健身项目哦!");
	public static CodeMsg HOME_ITEMRESERVE_ADD_ERROR = new CodeMsg(-17001, "健身项目预定失败，请联系管理员！");
	public static CodeMsg HOME_ITEM_PEOPLE_EXIST = new CodeMsg(-17002, "您今天已预定该健身项目,请勿重复预定!");

	//留言管理类错误码
	public static CodeMsg ADMIN_COUPLEBACK_ADD_ERROR = new CodeMsg(-18000, "留言失败，请联系管理员！");
	public static CodeMsg ADMIN_COUPLEBACK_EDIT_ERROR = new CodeMsg(-5002, "回复失败，请联系管理员！");
	public static CodeMsg ADMIN_COUPLEBACK_EDIT11_ERROR = new CodeMsg(-5002, "回复不能为空！");


	//教练预定管理类错误码
	public static CodeMsg HOME_HOMEPEOPLE_NULL_ERROR_TWO = new CodeMsg(-19000, "请登录后再预约教练哦!");
	public static CodeMsg HOME_ITEM_PEOPLE_EXIST_TWO = new CodeMsg(-19001, "您今天已预约过教练,请勿重复预约!");
	public static CodeMsg HOME_STAFFRESERVE_ADD_ERROR = new CodeMsg(-19002, "教练预约失败，请联系管理员！");
	public static CodeMsg HOME_HOMEPEOPLE_EXPIRATIONTIME_NULL_ERROR = new CodeMsg(-19003, "请成为高级会员再预约教练哦!在欢迎您处充值!");
	public static CodeMsg HOME_HOMEPEOPLE_EXPIRATIONTIME_PAST_DUE_ERROR = new CodeMsg(-19004, "高级会员已过期!请充值!");

	//举报管理类错误码
	public static CodeMsg ADMIN_REPORT_ADD_ERROR = new CodeMsg(-20000, "举报失败，请联系管理员！");
	public static CodeMsg HOME_HOMEPEOPLE_NULL_ERROR_THREE = new CodeMsg(-20001, "请登录后再进行举报哦!");

	//支付记录管理类错误码
	public static CodeMsg PAYORDERLOG_ADD_ERROR = new CodeMsg(-21000, "支付订单记录添加失败，请联系管理员！");

	//活动管理类错误码
	public static CodeMsg ADMIN_ACTIVITY_ADD_ERROR = new CodeMsg(-22000, "活动添加失败，请联系管理员！");
	public static CodeMsg ADMIN_ACTIVITY_EDIT_ERROR = new CodeMsg(-22001, "活动编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_ACTIVITY_DELETE_ERROR = new CodeMsg(-22002, "该活动存在关联数据，不允许删除！");

	//健身房信息管理类错误码
	public static CodeMsg ADMIN_GYMINFO_ADD_ERROR = new CodeMsg(-23000, "健身房信息添加失败，请联系管理员！");
	public static CodeMsg ADMIN_GYMINFO_EDIT_ERROR = new CodeMsg(-23001, "健身房信息编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_GYMINFO_DELETE_ERROR = new CodeMsg(-23002, "该健身房信息下有关联数据，不允许删除！");
	public static CodeMsg ADMIN_GYMINFO_ADD1_ERROR = new CodeMsg(-23003, "健身房信息添加失败，只可添加一条！");

	//计划记录管理类错误码
	public static CodeMsg PLAN_ADD_ERROR = new CodeMsg(-24000, "健身计划添加失败，请联系管理员！");
	public static CodeMsg PLAN_DELETE_ERROR = new CodeMsg(-6005, "该健身计划存在关联数据，不允许删除！");


}
