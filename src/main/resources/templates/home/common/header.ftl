<link rel="stylesheet" href="/home/css/swiper-3.2.7.min.css"/>
<link rel="stylesheet" href="/home/css/base.css">
<link rel="stylesheet" href="/home/css/master.css">
<link rel="stylesheet" href="/home/layui/css/layui.css" rel="stylesheet"/>
<style>
    .layui-layer-btn .layui-layer-btn0 {
        border-color: #009688;
        background-color: #009688;
        color: #fff;
    }

    .layui-layer-btn .layui-layer-btn1 {
        border-color: #4898d5;
        background-color: #2e8ded;
        color: #fff;
    }

    .layui-layer-btn .layui-layer-btn2 {
        border-color: #FFB800;
        background-color: #FFB800;
        color: #fff;
    }
</style>
<div class="header">
    <div class="w1200">
        <div class="logo">
            <a href=""><img src="/home/images/logo.png" width="378" height="82" alt=""></a>
        </div>
        <div class="nav">
            <ul class="nav-list">
                <li><a href='/home/index/index'>首页</a><span></span></li>
                <li><a href='/home/index/itemList'>项目</a><span></span></li>
                <li><a href='/home/index/privateItemList'>私教项目</a><span></span></li>
                <li><a href='/home/index/coachList'>教练</a><span></span></li>
                <li><a href='/home/index/encyclopediaList'>百科</a><span></span></li>
                <li><a href='/home/index/instrumentList'>器材</a><span></span></li>
                <#if Session["ylrc_home"]?exists>
                    <li><a href='/home/index/plan' target="_blank">计划</a><span></span></li>
                    <li><a href="/home/login/logout">退出</a><span></span></li>
                <#else>
                    <li><a id="home-login" href="javascript:void(0);" onclick="homeLogin()">登录</a><span></span></li>
                </#if>
                <#if Session["ylrc_home"]?exists>
                    <li><a href="javascript:void(0);"
                           onclick="popupsInfo()">欢迎${Session["ylrc_home"].name}</a><span></span></li>
                </#if>
            </ul>
        </div>
    </div>
</div>

<#--登录开始-->
<div class='simple_dlg_define' id="login" style='display:none'>
    <div class='pane' style='padding:16px'>
        <div class="layui-form-item">
            <label style="width: 100px" class="layui-form-label">手机号:</label>
            <div class="layui-input-block">
                <input class='layui-input loginMobile' type='text' placeholder="请输入手机号">
            </div>
        </div>
        <div class="layui-form-item">
            <label style="width: 100px" class="layui-form-label">密码:</label>
            <div class="layui-input-block">
                <input class='layui-input loginIdPassword' maxlength="50" type='password' placeholder="请输入密码">
            </div>
        </div>
        <div class="layui-form-item" style="padding:0px 45px;">
            <input type="button" value="忘记密码" class="layui-btn layui-btn-normal" style="width: 100%;"
                   onclick="openDialog()"/>
        </div>
    </div>
</div>
<#--登录结束-->

<div class='simple_dlg_define wangji' style='display:none'>
    <div class='pane' style='padding:16px'>
        <div class="layui-form-item">
            <label class="layui-form-label">手机号:</label>
            <div class="layui-input-block">
                <input class='layui-input mobileWj' type='text' placeholder="请输入手机号">
            </div>
        </div>
        <div class="layui-form-item">
            <label class="layui-form-label">身份证号:</label>
            <div class="layui-input-block">
                <input class='layui-input idNumberWj' type='text' placeholder="请输入身份证号">
            </div>
        </div>
        <div class="layui-form-item">
            <label class="layui-form-label">新密码:</label>
            <div class="layui-input-block">
                <input class='layui-input passwordWj' type='password' placeholder="请输入新密码">
            </div>
        </div>
        <div class="layui-form-item">
            <label class="layui-form-label">确认密码:</label>
            <div class="layui-input-block">
                <input class='layui-input password2Wj' type='password' placeholder="请输入确认密码">
            </div>
        </div>
    </div>
</div>


<div class='simple_dlg_define update' style='display:none'>
    <div class='pane' style='padding:16px'>
        <div class="layui-form-item">
            <label class="layui-form-label">旧密码:</label>
            <div class="layui-input-block">
                <input class='layui-input passwordUP' type='password' placeholder="请输入旧密码">
            </div>
        </div>
        <div class="layui-form-item">
            <label class="layui-form-label">新密码:</label>
            <div class="layui-input-block">
                <input class='layui-input password1UP' type='password' placeholder="请输入新密码">
            </div>
        </div>
        <div class="layui-form-item">
            <label class="layui-form-label">确认密码:</label>
            <div class="layui-input-block">
                <input class='layui-input password2UP' type='password' placeholder="请输入确认密码">
            </div>
        </div>
    </div>
</div>

<script type="text/javascript" src="/home/layui/layui.all.js"></script>
<script type="text/javascript" src="/home/layui/layui.js"></script>
<script type="text/javascript" src="/home/js/msg.js"></script>

<script>

    function popupsInfo() {
        var title;
        <#if Session["ylrc_home"]?exists>
        <#if Session["ylrc_home"].memberExpirationTime?exists>
        title = '您的高级会员' + '${Session["ylrc_home"].memberExpirationTime}' + '过期'
        </#if>
        </#if>
        if (title == undefined) {
            title = '普通会员'
        }
        layer.open({
                type: 1
                , title: title
                , offset: 'auto'
                , anim: 5
                , btnAlign: 'c'
                , btn: ['今日项目预定信息', '今日教练预约信息', '高级会员充值', '充值记录', '个人基本信息', '修改密码']
                , btn1: function () {
                    itemReserveList()
                }
                , btn2: function () {
                    staffReserveList();
                }
                , btn3: function () {
                    payVip();
                }, btn4: function () {
                    Clog();
                }
                , btn5: function () {
                    var title = '';
                    <#if Session["ylrc_home"]?exists>

                    title += '<table class="layui-table">\n' +
                        '  <colgroup>\n' +
                        '    <col width="150">\n' +
                        '    <col width="200">\n' +
                        '    <col>\n' +
                        '  </colgroup>\n' +
                        '  <tbody>\n' +
                        '    <tr>\n' +
                        '      <td>姓名</td>\n' +
                        '      <td>' + '${Session["ylrc_home"].name}' + '</td>\n' +
                        '    </tr> \n' +
                        '    <tr>\n' +
                        '      <td>生日</td>\n' +
                        '      <td>' + '${Session["ylrc_home"].birthday}' + '</td>\n' +
                        '    </tr> \n' +
                        '    <tr>\n' +
                        '      <td>身高</td>\n' +
                        '      <td>' + '${Session["ylrc_home"].stature}' + 'CM' + '</td>\n' +
                        '    </tr> \n' +
                        '    <tr>\n' +
                        '      <td>体重</td>\n' +
                        '      <td>' + '${Session["ylrc_home"].weight}' + 'KG' + '</td>\n' +
                        '    </tr> \n' +
                        '    <tr>\n' +
                        '      <td>体脂率</td>\n' +
                        '      <td>' + '${Session["ylrc_home"].bodyFat}' + '%' + '</td>\n' +
                        '    </tr> \n' +
                        '  </tbody>\n' +
                        '  <tbody>\n' +
                        '    <tr>\n' +
                        '      <td>bmi值</td>\n' +
                        '      <td>' + '${Session["ylrc_home"].bmi}' + '</td>\n' +
                        '    </tr>\n' +
                        '  </tbody>\n' +
                        '</table>'

                    </#if>
                console.log(title)
                    layer.open({
                        type: 1
                        , title: '个人基本信息'
                        , offset: 'auto'
                        , anim: 5
                        , btnAlign: 'c'
                        , content: title
                    });
                },
                btn6: function () {
                    openUpdatelog()
                }
            }
        )
        ;
    }


    function Clog() {
        var htmlTable = '';

        var payLogInfoArr = new Array();
        var payLogMoneyArr = new Array();
        var payLogPayTimeArr = new Array();

        <#if Session["pay_log"]?exists>
        <#if  Session["pay_log"]?size gt 0>
        <#list Session["pay_log"] as payLog>
        payLogInfoArr.push('${payLog.info}')
        payLogMoneyArr.push('${payLog.totalAmount}')
        payLogPayTimeArr.push('${payLog.payTime}')
        </#list>
        </#if>
        </#if>

        if (payLogInfoArr.length > 0) {
            htmlTable += '<table class="layui-table">\n' +
                '  <colgroup>\n' +
                '    <col width="150">\n' +
                '    <col width="200">\n' +
                '    <col>\n' +
                '  </colgroup>\n' +
                '  <thead>\n' +
                '    <tr>\n' +
                '      <th>充值原因</th>\n' +
                '      <th>充值金额</th>\n' +
                '      <th>充值时间</th>\n' +
                '    </tr> \n' +
                '  </thead>\n' +
                '  <tbody>\n';

            for (let i = 0; i < payLogInfoArr.length; i++) {
                htmlTable += '    <tr>\n' +
                    '      <td>' + payLogInfoArr[i] + '</td>\n' +
                    '      <td>' + payLogMoneyArr[i] + '</td>\n' +
                    '      <td>' + payLogPayTimeArr[i] + '</td>\n' +
                    '    </tr>\n'
            }
            htmlTable += '  </tbody>\n' +
                '</table>'
        } else {
            htmlTable += '没有充值记录';
        }

        layer.open({
            type: 1
            , title: '充值记录'
            , offset: 'auto'
            , area: ['500px', '350px']
            , anim: 5
            , btnAlign: 'c'
            , content: htmlTable
        });

    }

    function itemReserveList() {
        var htmlTable = '';

        var itemReserveCreateTimeArr = new Array();
        var itemReserveItemNameArr = new Array();

        <#if Session["item_reserve"]?exists>
        <#if  Session["item_reserve"]?size gt 0>
        <#list Session["item_reserve"] as itemReserve>
        itemReserveItemNameArr.push('${itemReserve.item.name}')
        itemReserveCreateTimeArr.push('${itemReserve.createTime}')
        </#list>
        </#if>
        </#if>
        if (itemReserveCreateTimeArr.length > 0) {
            htmlTable += '<table class="layui-table">\n' +
                '  <colgroup>\n' +
                '    <col width="150">\n' +
                '    <col width="200">\n' +
                '    <col>\n' +
                '  </colgroup>\n' +
                '  <thead>\n' +
                '    <tr>\n' +
                '      <th>项目名称</th>\n' +
                '      <th>今日预定时间</th>\n' +
                '    </tr> \n' +
                '  </thead>\n' +
                '  <tbody>\n';

            for (let i = 0; i < itemReserveCreateTimeArr.length; i++) {
                htmlTable += '    <tr>\n' +
                    '      <td>' + itemReserveItemNameArr[i] + '</td>\n' +
                    '      <td>' + itemReserveCreateTimeArr[i] + '</td>\n' +
                    '    </tr>\n'
            }
            htmlTable += '  </tbody>\n' +
                '</table>'
        } else {
            htmlTable += '今日暂未预定项目';
        }

        layer.open({
            type: 1
            , title: '今日项目预定信息'
            , offset: 'auto'
            , anim: 5
            , btnAlign: 'c'
            , content: htmlTable
        });
    }

    function staffReserveList() {
        var htmlTable = '';
        var staffReserveArr = new Array();
        <#if Session["staff_reserve"]?exists>
        staffReserveArr.push('${Session["staff_reserve"].staff.name}')
        staffReserveArr.push('${Session["staff_reserve"].createTime}')
        </#if>
        if (staffReserveArr.length > 0) {
            htmlTable += '<table class="layui-table">\n' +
                '  <colgroup>\n' +
                '    <col width="150">\n' +
                '    <col width="200">\n' +
                '    <col>\n' +
                '  </colgroup>\n' +
                '  <thead>\n' +
                '    <tr>\n' +
                '      <th>教练</th>\n' +
                '      <th>今日预定时间</th>\n' +
                '    </tr> \n' +
                '  </thead>\n' +
                '  <tbody>\n' +
                '    <tr>\n' +
                '      <td>' + staffReserveArr[0] + '</td>\n' +
                '      <td>' + staffReserveArr[1] + '</td>\n' +
                '    </tr>\n' +
                '  </tbody>\n' +
                '</table>'
        } else {
            htmlTable += '今日暂未预约教练';
        }
        popupsInfo()
        layer.open({
            type: 1
            , title: '今日教练预约信息'
            , offset: 'auto'
            , anim: 5
            , btnAlign: 'c'
            , content: htmlTable
        });
    }


    function payVip() {
        popupsInfo()
        <#if Session["ylrc_vip"]?exists>
        var btn1Title = '点击充值月高级会员 价格:${Session["ylrc_vip"].onThePrice}'
        var btn2Title = '点击充值季高级会员  价格:${Session["ylrc_vip"].quarterOfThePrice}'
        var btn3Title = '点击充值年高级会员  价格:${Session["ylrc_vip"].inThePrice}'
        layer.open({
            type: 1
            , title: false
            , offset: 'auto'
            , title: '充值高级会员,到期时间重新登陆后更新!'
            , anim: 5
            , area: 'auto'
            , btnAlign: 'c'
            , btn: [btn1Title, btn2Title, btn3Title, '充值高级会员后即可预约健身项目!']
            , btn1: function () {
                prepaidPhoneMembers('${Session["ylrc_vip"].onThePrice}', btn1Title, 0, 0)
            }
            , btn2: function () {
                prepaidPhoneMembers('${Session["ylrc_vip"].quarterOfThePrice}', btn2Title, 1, 0);
            }
            , btn3: function () {
                prepaidPhoneMembers('${Session["ylrc_vip"].inThePrice}', btn3Title, 2, 0);
            }
        });
        <#else >
        errorMsg("没有可充值会员")
        </#if>

    }

    function prepaidPhoneMembers(totalAmount, info, consumptionType, modeOfPaymen) {
        $.ajax({
            url: '/admin/payOrderLog/add',
            type: 'POST',
            data: {
                totalAmount: totalAmount,
                title: '充值高级会员',
                info: info,
                consumptionType: consumptionType,
                modeOfPaymen: modeOfPaymen
            },
            dataType: 'json',
            success: function (data) {
                if (data.code == 0) {
                    window.location.href = '/pay/toPay?outTradeNo=' + data.data;
                } else {
                    errorMsg(data.msg);
                }
            },
            error: function (data) {
                alert('网络错误!');
            }
        });
    }


    function homeLogin() {
        var login = $('#login').html()
        layer.open({
            type: 1,
            title: '登录',
            area: ['420px', 'auto'],
            content: login,
            btn: ['确认', '取消'],
            btn1: function (index, layero) {
                var loginIdPassword = $('.loginIdPassword', layero).val();
                var loginMobile = $('.loginMobile', layero).val();
                homeLoginAjax(loginMobile, loginIdPassword, index)
            },
            btn2: function (index, layero) {
                layer.close(index)
            }
        });
    }

    function homeLoginAjax(mobile, password) {
        //验证手机号
        if (!msg.isPhone(mobile) || msg.isEmpty(mobile)) {
            errorMsg("手机号格式错误或者为空")
            return;
        }
        //验证身份证号
        if (msg.isEmpty(password)) {
            errorMsg("密码不能为空")
            return;
        }

        $.ajax({
            type: 'POST',
            url: '/home/login/login',
            data: {
                mobile: mobile,
                password: password
            },
            dataType: 'json',
            success: function (data) {
                if (data.code == 0) {
                    layer.open({
                        title: "提示信息"
                        , btn: ['确定']
                        , content: "登录成功"
                        , yes: function (index, layero) {
                            layer.closeAll();
                        },
                    })
                    window.location.reload()
                } else {
                    layer.open({
                        title: "提示信息",
                        content: data.msg
                    })
                }
            },
            error: function (data) {
                alert('网络错误!');
            }
        })
    }

    function openDialog() {
        var dlgContent = $('.wangji').html(); // 窗口内容

        layer.open({
            type: 1,
            title: '忘记密码',
            area: ['420px', 'auto'],
            content: dlgContent,
            btn: ['修改', '取消'],

            btn1: function (index, layero) {
                var mobile = $('.mobileWj', layero).val().trim();
                var password = $('.passwordWj', layero).val().trim();
                var password2 = $('.password2Wj', layero).val().trim();
                var idNumberWj = $(".idNumberWj", layero).val().trim();
                updatePassword(mobile, idNumberWj, password, password2, index);
            },
            btn2: function (index, layero) {
                layer.close(index)
            }
        });
    }


    function openUpdatelog() {
        var dlgContent = $('.update').html(); // 窗口内容
        layer.open({
            type: 1,
            title: '修改密码',
            area: ['420px', 'auto'],
            content: dlgContent,
            btn: ['修改', '取消'],
            btn1: function (index, layero) {
                var password = $('.passwordUP', layero).val().trim();
                var password1 = $('.password1UP', layero).val().trim();
                var password2 = $('.password2UP', layero).val().trim();
                updatePasswordUp(password, password1, password2);
            },
            btn2: function (index, layero) {
                layer.close(index)
            }
        });
    }

    function updatePasswordUp(password, password1, password2) {

        if (msg.isEmpty(password)) {
            errorMsg("旧密码不能为空")
            return;
        }

        if (msg.isEmpty(password1)) {
            errorMsg("新密码不能为空")
            return;
        }

        if (password1.length <= 6) {
            errorMsg("新密码长度不能少于6位")
            return;
        }

        if (msg.isEmpty(password2)) {
            errorMsg("确认新密码不能为空")
            return;
        }

        if (password1 != password2) {
            errorMsg("两次新密码输入不一致")
            return;
        }

        $.ajax({
            type: 'POST',
            url: '/home/login/updatePasswordUp',
            data: {
                formerPassword: password,
                password: password1,
                passwordNew: password2,
            },
            dataType: 'json',
            success: function (data) {
                if (data.code == 0) {
                    layer.open({
                        title: "提示信息"
                        , btn: ['确定']
                        , content: "修改密码成功"
                        , yes: function (index, layero) {
                            layer.closeAll();
                        },
                    })
                    window.location.reload()
                } else {
                    layer.open({
                        title: "提示信息",
                        content: data.msg
                    })
                }
            },
            error: function (data) {
                alert('网络错误!');
            }
        })
    }


    function updatePassword(mobile, idNumberWj, password, password2, index) {
        if (msg.isEmpty(mobile)) {
            errorMsg("手机号不能为空")
            return;
        }

        if (!msg.isPhone(mobile)) {
            errorMsg("手机号格式不正确")
            return;
        }

        if (msg.isEmpty(idNumberWj)) {
            errorMsg("身份证号不能为空")
            return;
        }

        if (!msg.isCard(idNumberWj)) {
            errorMsg("身份证号格式不正确")
            return;
        }

        if (msg.isEmpty(password)) {
            errorMsg("密码不能为空")
            return;
        }

        if (msg.isEmpty(password)) {
            errorMsg("密码不能为空")
            return;
        }
        if (password.length <= 6) {
            errorMsg("密码长度不能少于6位")
            return;
        }

        if (msg.isEmpty(password2)) {
            errorMsg("确认密码不能为空")
            return;
        }

        if (password != password2) {
            errorMsg("两次密码输入不一致")
            return;
        }

        $.ajax({
            type: 'POST',
            url: '/home/login/updatePassword',
            data: {
                mobile: mobile,
                password: password,
                passwordNew: password2,
                idNumber: idNumberWj
            },
            dataType: 'json',
            success: function (data) {
                if (data.code == 0) {
                    layer.open({
                        title: "提示信息"
                        , btn: ['确定']
                        , content: "忘记密码成功"
                        , yes: function (index, layero) {
                            layer.closeAll();
                        },
                    })
                    window.location.reload()
                } else {
                    layer.open({
                        title: "提示信息",
                        content: data.msg
                    })
                }
            },
            error: function (data) {
                alert('网络错误!');
            }
        })
    }

</script>