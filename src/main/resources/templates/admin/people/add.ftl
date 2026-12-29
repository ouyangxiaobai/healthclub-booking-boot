<!DOCTYPE html>
<html lang="zh">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no"/>
    <title>${siteName!""}|健身会员管理-添加健身会员</title>
    <#include "../common/header.ftl"/>
    <link rel="stylesheet" href="/admin/bootstrap-datepicker/bootstrap-datepicker3.min.css">

    <!--时间选择插件-->
    <link rel="stylesheet" href="/admin/js/bootstrap-datetimepicker/bootstrap-datetimepicker.min.css">
    <!--日期选择插件-->
    <link rel="stylesheet" href="/admin/js/bootstrap-datepicker/bootstrap-datepicker3.min.css">
    <link href="/admin/css/style.min.css" rel="stylesheet">
    <style>
        .datepicker table tr td.active.active{
            color: #ffffff;
            background-color: #33cabb;
            border-color: #33cabb;
        }
        .datepicker table tr td.active.active:hover{
            color: #ffffff;
            background-color: #31c2b3;
            border-color: #31c2b3;
        }
    </style>
</head>

<body>
<div class="lyear-layout-web">
    <div class="lyear-layout-container">
        <!--左侧导航-->
        <aside class="lyear-layout-sidebar">

            <!-- logo -->
            <div id="logo" class="sidebar-header">
                <a href="/system/index"><img src="/admin/images/logo-sidebar.png" title="${siteName!""}"
                                             alt="${siteName!""}"/></a>
            </div>
            <div class="lyear-layout-sidebar-scroll">
                <#include "../common/left-menu.ftl"/>
            </div>

        </aside>
        <!--End 左侧导航-->

        <#include "../common/header-menu.ftl"/>

        <!--页面主要内容-->
        <main class="lyear-layout-content">

            <div class="container-fluid">

                <div class="row">
                    <div class="col-lg-12">
                        <div class="card">
                            <div class="card-header"><h4>添加健身会员</h4></div>
                            <div class="card-body">
                                <form action="add" id="user-add-form" method="post" class="row">

                                    <div class="form-group col-md-12">
                                        <label>申请单上传</label>
                                        <div class="form-controls">
                                            <ul class="list-inline clearfix lyear-uploads-pic">
                                                <li class="col-xs-4 col-sm-3 col-md-2">
                                                    <figure>
                                                        <img src="/admin/images/default-head.jpg" id="show-picture-img"
                                                             alt="默认申请单">
                                                    </figure>
                                                </li>
                                                <input type="hidden" name="headPic" id="headPic">
                                                <input type="file" id="select-file" style="display:none;"
                                                       onchange="upload('show-picture-img','headPic')">
                                                <li class="col-xs-4 col-sm-3 col-md-2">
                                                    <a class="pic-add" id="add-pic-btn" href="javascript:void(0)"
                                                       title="点击上传"></a>
                                                </li>
                                            </ul>
                                        </div>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">姓名</span>
                                        <input type="text" class="form-control required" id="name" name="name"
                                               value="" maxlength="20" placeholder="请输入姓名" tips="请填写姓名"/>
                                    </div>
                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">身份证号</span>
                                        <input type="text" class="form-control required" id="idNumber"
                                               onkeyup="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'')}else{this.value=this.value.replace(/\D/g,'')}"
                                               onafterpaste="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'0')}else{this.value=this.value.replace(/\D/g,'')}"
                                           maxlength="18"    name="idNumber" value="" placeholder="请输入身份证号" tips="请填写身份证号"/>
                                    </div>
                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">生日</span>
                                        <input class="form-control js-datepicker required"
                                               type="text" id="birthday"
                                               name="birthday"
                                               placeholder="yyyy-mm-dd"  tips="请选择生日"
                                               value="" data-date-format="yyyy-mm-dd"
                                               autocomplete="off"/>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">手机号</span>
                                        <input type="text" class="form-control required" id="mobile"
                                             maxlength="11"  placeholder="请输入手机号" tips="请填写手机号" name="mobile" value=""/>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">地址</span>
                                        <input type="text" maxlength="80"
                                               class="form-control required" id="address"
                                               placeholder="请输入地址" tips="请填写地址"
                                               name="address" value=""/>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">年龄</span>
                                        <input type="text" maxlength="3"
                                               onkeyup="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'')}else{this.value=this.value.replace(/\D/g,'')}"
                                               onafterpaste="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'0')}else{this.value=this.value.replace(/\D/g,'')}"
                                               class="form-control required" id="age" name="age" value=""
                                               placeholder="请输入年龄" tips="请填写年龄"/>
                                    </div>


                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">腰围(CM)</span>
                                        <input type="text" maxlength="3"
                                               onkeyup="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'')}else{this.value=this.value.replace(/\D/g,'')}"
                                               onafterpaste="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'0')}else{this.value=this.value.replace(/\D/g,'')}"
                                               class="form-control required" id="waistline" name="waistline" value=""
                                               placeholder="请输入腰围" tips="请填写腰围"/>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">身高(CM)</span>
                                        <input type="text" maxlength="3"
                                               onkeyup="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'')}else{this.value=this.value.replace(/\D/g,'')}"
                                               onafterpaste="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'0')}else{this.value=this.value.replace(/\D/g,'')}"
                                               class="form-control required" id="stature" name="stature" value=""
                                               placeholder="请输入身高" tips="请填写身高"/>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">体重(KG)</span>
                                        <input type="text" maxlength="3"
                                               onkeyup="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'')}else{this.value=this.value.replace(/\D/g,'')}"
                                               onafterpaste="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'0')}else{this.value=this.value.replace(/\D/g,'')}"
                                               class="form-control required" id="weight" name="weight" value=""
                                               placeholder="请输入体重" tips="请填写体重"/>
                                    </div>

                                    <div class="input-group"
                                         style="margin-top:15px;margin-bottom:15px;padding-left:25px;">
                                        性别：
                                        <label class="lyear-radio radio-inline radio-primary" style="margin-left:30px;">
                                            <input type="radio" name="sex" value="1" checked="">
                                            <span>男</span>
                                        </label>
                                        <label class="lyear-radio radio-inline radio-primary">
                                            <input type="radio" name="sex" value="2">
                                            <span>女</span>
                                        </label>
                                        <label class="lyear-radio radio-inline radio-primary">
                                            <input type="radio" name="sex" value="0">
                                            <span>未知</span>
                                        </label>
                                    </div>
                                    <div class="form-group col-md-12">
                                        <button type="button" class="btn btn-primary ajax-post"
                                                id="add-form-submit-btn">确 定
                                        </button>
                                        <button type="button" class="btn btn-default"
                                                onclick="javascript:history.back(-1);return false;">返 回
                                        </button>
                                    </div>
                                </form>

                            </div>
                        </div>
                    </div>

                </div>

            </div>

        </main>
        <!--End 页面主要内容-->
    </div>
</div>

<#include "../common/footer.ftl"/>

<script src="/admin/bootstrap-datepicker/bootstrap-datepicker.min.js"></script>
<script src="/admin/bootstrap-datepicker/locales/bootstrap-datepicker.zh-CN.min.js"></script>

<!--时间选择插件-->
<script src="/admin/js/bootstrap-datetimepicker/moment.min.js"></script>
<script src="/admin/js/bootstrap-datetimepicker/bootstrap-datetimepicker.min.js"></script>
<script src="/admin/js/bootstrap-datetimepicker/locale/zh-cn.js"></script>
<script type="text/javascript" src="/admin/js/perfect-scrollbar.min.js"></script>
<script type="text/javascript" src="/admin/js/main.min.js"></script>
<script type="text/javascript" src="/home/js/msg.js"></script>

<script type="text/javascript">
    function inputDouble(obj) {
        obj.value = obj.value.replace(/[^\d.]/g, ""); //清除"数字"和"."以外的字符
        obj.value = obj.value.replace(/^\./g, ""); //验证第一个字符是数字
        obj.value = obj.value.replace(/\.{2,}/g, "."); //只保留第一个, 清除多余的
        obj.value = obj.value.replace(".", "$#$").replace(/\./g, "").replace("$#$", ".");
        obj.value = obj.value.replace(/^(\-)*(\d+)\.(\d\d).*$/, '$1$2.$3'); //只能输入两个小数
    }
    $(document).ready(function () {


        //提交按钮监听事件
        $("#add-form-submit-btn").click(function () {
            if (!checkForm("user-add-form")) {
                return;
            }
            //验证手机号
            if (!msg.isPhone($("#mobile").val())) {
                showErrorMsg("手机号格式错误")
                return;
            }

            var regIdNo = /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/;
            if(!regIdNo.test($('#idNumber').val())){
                showErrorMsg('身份证号格式不正确');
                return false;
            }
            var data = $("#user-add-form").serialize();
            $.ajax({
                url: 'add',
                type: 'POST',
                data: data,
                dataType: 'json',
                success: function (data) {
                    if (data.code == 0) {
                        showSuccessMsg('健身会员添加成功!', function () {
                            window.location.href = 'list';
                        })
                    } else {
                        showErrorMsg(data.msg);
                    }
                },
                error: function (data) {
                    alert('网络错误!');
                }
            });
        });
        //监听上传图片按钮
        $("#add-pic-btn").click(function () {
            $("#select-file").click();
        });
    });

</script>
</body>
</html>