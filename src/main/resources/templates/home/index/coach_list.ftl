<!doctype html>
<html>
<head>
    <meta charset="utf-8">
    <title>教练</title>
    <link rel="stylesheet" href="/home/css/swiper-3.2.7.min.css"/>
    <link rel="stylesheet" href="/home/css/base.css">
    <link rel="stylesheet" href="/home/css/master.css">
    <link rel="stylesheet" href="/home/css/bannerList.css">
</head>
<body>

<#include "../common/header.ftl"/>


<div class="banner">
    <ul class="">
        <li><a href=""><img src="/home/images/banner/jiaolian_banner.jpg" alt=""></a></li>
    </ul>
    <div class="left-btn"></div>
    <div class="right-btn"></div>
    <div class="img-btn-list"></div>
</div>

<div class="ny_jiaolian">
    <div class="w1200">
        <div class="ny_jiaolian_head">
            <h2>行业顶级导师团队</h2>
            <p>全面的课程开设 为您的人生梦想添翼</p>
            <ul>
                <li><p>齐全的健身器材 为您的锻炼如虎添翼</p></li>
            </ul>
        </div>
        <div class="ny_jiaolian_all">
            <#if coachs?size gt 0>
                <#list coachs as coach>
                    <dl>
                        <dt><a ><img src="/photo/view?filename=${coach.headPic}" width="440" height="440" alt=""></a>
                        </dt>
                        <dd>
                            <h2>${coach.name}</h2>
                            <p>
                                ${coach.intro}
                            </p>
                            <a href="javascript:void(0);" onclick="staffReserve(${coach.id})"
                               class="ny_jiaolian_all_baoming">立即预约</a>
                        </dd>
                    </dl>
                </#list>
            <#else >
                <dl>
                    <dt><img src="/home/images/photo/course_img.jpg" width="440" height="440" alt=""></dt>
                    <dd>
                        <h2>暂无内容</h2>
                        <p>
                            暂无内容
                        </p>
                    </dd>
                </dl>
            </#if>
        </div>
    </div>
</div>


<div class="footer">
    <div class="w1200">
        <div class="footer_left">
            <div class="footer_left_ewm">
                <span>微信公众号：</span>
                <span><img src="/home/images/ylrc.png" alt=""></span>
            </div>
        </div>
        <div class="footer_right">
            <h2 class="text-right">举报</h2>
            <form class="myform" name="myform">
                <div class="form-control">
                    <label for="txttel">举报人员：</label>
                    <select id="staffSelect" style="min-width: 450px;min-height: 30px;border-radius: 8px">
                        <option value="">---请选择人员---</option>
                        <#if staffs?size gt 0>
                            <#list staffs as staff>
                                <option value="${staff.id}">名字:${staff.name}|||工号:${staff.workNumber}</option>
                            </#list>
                        </#if>
                    </select>
                </div>
                <div style="margin-top: 10px" class="form-control">
                    <label for="txtcontent">内容：</label>
                    <textarea id="countent" name="countent" cols="30" rows="10" placeholder="请输入您的举报内容"></textarea>
                </div>

                <div class="form-control">
                    <label>&nbsp;</label>
                    <button type="button" id="coupleBackBtn" onclick="report()" name="button">
                        举报
                    </button>
                </div>
            </form>
        </div>
        <div class="clearfix"></div>
    </div>
</div>


<!--head js-->
<script type="text/javascript" src="/home/js/jquery.min.js"></script>
<script type="text/javascript">
    $(function () {
        $('.nav li').hover(function () {
            $('span', this).stop().css('height', '2px');
            $('span', this).animate({
                left: '0',
                width: '100%',
                right: '0'
            }, 200);
        }, function () {
            $('span', this).stop().animate({
                left: '50%',
                width: '0'
            }, 200);
        });
    });
</script>
<!--banner-->
<script src="/home/js/bannerList.js"></script>
<script>
    bannerListFn(
        $(".banner"),
        $(".img-btn-list"),
        $(".left-btn"),
        $(".right-btn"),
        2000,
        true
    );
</script>

<script>
    function staffReserve(staffId) {
        $.ajax({
            url: '/home/staffReserve/add',
            type: 'POST',
            data: {
                'staff.id': staffId
            },
            dataType: 'json',
            success: function (data) {
                if (data.code == 0) {
                    successMsg("教练预约成功!重新登陆后即可查看记录哦!")
                } else {
                    errorMsg(data.msg)
                }
            },
            error: function (data) {
                alert('网络错误!');
            }
        });
    }

    function report() {
        let staffId = $('#staffSelect').val();

        console.log(staffId)
        if (msg.isEmpty(staffId)) {
            errorMsg("请选择教练")
            return;
        }

        let countent = $('#countent').val();
        if (msg.isEmpty(countent)) {
            errorMsg("内容不能为空!")
            return;
        }

        $.ajax({
            url: '/home/report/add',
            type: 'POST',
            data: {
                countent: countent,
                'staff.id': staffId
            },
            dataType: 'json',
            success: function (data) {
                if (data.code == 0) {
                    successMsg("举报成功!")
                    $('#staffSelect').val("");
                    $('#countent').val("");
                } else {
                    errorMsg(data.msg)
                }
            },
            error: function (data) {
                alert('网络错误!');
            }
        });
    }
</script>
</body>
</html>