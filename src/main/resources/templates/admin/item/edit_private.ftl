<!DOCTYPE html>
<html lang="zh">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no"/>
    <title>${siteName!""}|健身项目管理-编辑私教项目</title>
    <#include "../common/header.ftl"/>
    <link rel="stylesheet" href="/admin/bootstrap-select/dist/css/bootstrap-select.min.css">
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
                            <div class="card-header"><h4>编辑私教项目</h4></div>
                            <div class="card-body">
                                <form action="add" id="user-add-form" method="post" class="row">
                                    <input type="hidden" name="id" value="${item.id}">
                                    <input type="hidden" name="staff.id" value="${item.staff.id}">


                                    <div class="form-group col-md-12">
                                        <label>图片上传</label>
                                        <div class="form-controls">
                                            <ul class="list-inline clearfix lyear-uploads-pic">
                                                <li class="col-xs-4 col-sm-3 col-md-2">
                                                    <figure>
                                                        <#if item.headPic?length gt 0>
                                                            <img src="/photo/view?filename=${item.headPic}" id="show-picture-img">
                                                        <#else>
                                                            <img src="/admin/images/default-head.jpg" id="show-picture-img" alt="默认图片">
                                                        </#if>
                                                    </figure>
                                                </li>
                                                <input type="hidden" name="headPic" id="headPic" value="${item.headPic}">
                                                <input type="file" id="select-file" style="display:none;" onchange="upload('show-picture-img','headPic')">
                                                <li class="col-xs-4 col-sm-3 col-md-2">
                                                    <a class="pic-add" id="add-pic-btn" href="javascript:void(0)" title="点击上传"></a>
                                                </li>
                                            </ul>
                                        </div>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">名称</span>
                                        <input type="text" placeholder="请输入名称" maxlength="20" tips="请填写名称"
                                               class="form-control required" id="name" name="name" value="${item.name}"/>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">内容</span>
                                        <input type="text" class="form-control required" id="content" name="content"
                                               maxlength="136" value="${item.content}" placeholder="请输入内容" tips="请填写内容"/>
                                    </div>

                                    <div class="input-group m-b-10">
                                        <span class="input-group-addon">金额(元)</span>
                                        <input type="text" maxlength="8"
                                               onkeyup="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'')}else{this.value=this.value.replace(/\D/g,'')}"
                                               onafterpaste="if(this.value.length==1){this.value=this.value.replace(/[^1-9]/g,'0')}else{this.value=this.value.replace(/\D/g,'')}"
                                               class="form-control required" id="money" name="money" value="${item.money}"
                                               placeholder="请输入金额" tips="请填写金额"/>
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
<script type="text/javascript" src="/admin/bootstrap-select/js/bootstrap-select.js"></script>
<script type="text/javascript" src="/admin/bootstrap-select/js/i18n/defaults-zh_CN.js"></script>
<script type="text/javascript" src="/admin/js/main.min.js"></script>
<script type="text/javascript">

    $(document).ready(function () {

        //提交按钮监听事件
        $("#add-form-submit-btn").click(function () {
            if (!checkForm("user-add-form")) {
                return;
            }
            if ($("#money").val() <=0){
                showErrorMsg("金额必须大于0!");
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
                        showSuccessMsg('私教项目编辑成功!', function () {
                            window.location.href = 'listPrivate';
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