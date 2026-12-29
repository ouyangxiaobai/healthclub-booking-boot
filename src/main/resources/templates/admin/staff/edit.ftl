<!DOCTYPE html>
<html lang="zh">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no"/>
    <title>${siteName!""}|职工管理-编辑职工</title>
    <#include "../common/header.ftl"/>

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
                            <div class="card-header"><h4>编辑职员</h4></div>
                            <div class="card-body">
                                <form action="add" id="user-add-form" method="post" class="row">
                                    <input type="hidden" name="id" value="${staff.id}">
                                    <input type="hidden" name="user.id" id="userId" value="${staff.user.id}">
                                    <div class="form-group col-md-12">
                                        <label>头像上传</label>
                                        <div class="form-controls">
                                            <ul class="list-inline clearfix lyear-uploads-pic">
                                                <li class="col-xs-4 col-sm-3 col-md-2">
                                                    <figure>
                                                        <#if staff.headPic?length gt 0>
                                                            <img src="/photo/view?filename=${staff.headPic}"
                                                                 id="show-picture-img">
                                                        <#else>
                                                            <img src="/admin/images/default-head.jpg"
                                                                 id="show-picture-img" alt="默认头像">
                                                        </#if>
                                                    </figure>
                                                </li>
                                                <input type="hidden" class="required"   tips="请上传头像" name="headPic" id="headPic"
                                                       value="${staff.headPic}">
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
                                               value="${staff.name}" placeholder="请输入姓名" tips="请填写姓名"
                                               maxlength="20"
                                        />
                                    </div>
                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">手机号</span>
                                        <input type="text" class="form-control" id="mobile" name="mobile"
                                               placeholder="请输入手机号" tips="请填写手机号"    maxlength="11"
                                               value="${staff.mobile}"/>
                                    </div>
                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">登录密码</span>
                                        <input type="password" class="form-control required" id="password"
                                               maxlength="30" name="password" value="${staff.user.password}" placeholder="请输入登录密码" tips="请填写登录密码"/>
                                    </div>
                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">工资(月薪)(元)</span>
                                        <input type="text" class="form-control required" id="salary" name="salary"
                                               value="${staff.salary}"
                                               onkeyup="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'')}else{this.value=this.value.replace(/\D/g,'')}"
                                               onafterpaste="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'0')}else{this.value=this.value.replace(/\D/g,'')}"
                                               maxlength="8" placeholder="请输入工资" tips="请填写工资"/>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">简介</span>
                                        <input type="text" class="form-control required" id="intro" name="intro" value="${staff.intro}"
                                               placeholder="请输入简介" tips="请填写简介" maxlength="45"
                                        />
                                    </div>

                                    <div class="input-group"
                                         style="margin-top:15px;margin-bottom:15px;padding-left:25px;">
                                        性别：
                                        <label class="lyear-radio radio-inline radio-primary" style="margin-left:30px;">
                                            <input type="radio" name="sex"
                                                   value="1" <#if staff.sex == 1> checked </#if> >
                                            <span>男</span>
                                            <label class="lyear-radio radio-inline radio-primary">
                                                <input type="radio" name="sex"
                                                       value="2" <#if staff.sex == 2> checked </#if>>
                                                <span>女</span>
                                                <label class="lyear-radio radio-inline radio-primary">
                                                    <input type="radio" name="sex"
                                                           value="0" <#if staff.sex == 0> checked </#if>>
                                                    <span>未知</span>
                                                </label>
                                    </div>
                                    <div class="input-group"
                                         style="margin-top:15px;margin-bottom:15px;padding-left:25px;">
                                        状态：
                                        <label class="lyear-radio radio-inline radio-primary" style="margin-left:30px;">
                                            <input type="radio" name="type"
                                                   value="1" <#if staff.type == 1> checked </#if>>
                                            <span>教练</span>
                                            <label class="lyear-radio radio-inline radio-primary">
                                                <input type="radio" name="type"
                                                       value="0" <#if staff.type == 0> checked </#if>>
                                                <span>工作人员</span>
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
<script type="text/javascript" src="/admin/js/perfect-scrollbar.min.js"></script>
<script type="text/javascript" src="/admin/js/main.min.js"></script>
<script type="text/javascript">
    $(document).ready(function () {


        //提交按钮监听事件
        $("#add-form-submit-btn").click(function () {
            if (!checkForm("user-add-form")) {
                return;
            }
            var data = $("#user-add-form").serialize();
            $.ajax({
                url: 'edit',
                type: 'POST',
                data: data,
                dataType: 'json',
                success: function (data) {
                    if (data.code == 0) {
                        showSuccessMsg('职工编辑成功!', function () {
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