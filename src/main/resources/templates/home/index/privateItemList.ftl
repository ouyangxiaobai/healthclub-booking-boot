<!doctype html>
<html>
<head>
    <meta charset="utf-8">
    <title>项目</title>
    <link rel="stylesheet" href="/home/css/swiper-3.2.7.min.css"/>
    <link rel="stylesheet" href="/home/css/base.css">
    <link rel="stylesheet" href="/home/css/master.css">
    <link rel="stylesheet" href="/home/css/bannerList.css">
</head>
<body>
<#include "../common/header.ftl"/>

<div class="banner">
    <#--    <#include "../common/banner.ftl"/>-->
    <div class="layui-carousel" id="test2" style="margin-top: 15px;">
        <div carousel-item="">
            <#if activitys?size gt 0>
                <#list activitys as activity>
                    <#if activity.banner??>
                        <#if activity.banner?length gt 0>
                            <img src="/photo/view?filename=${activity.banner}">
                        <#else>
                            <img src="/home/images/banner/banner1.jpg" alt="">
                        </#if>
                    </#if>
                </#list>
            <#else >
                <img src="/home/images/banner/banner1.jpg" alt="">
            </#if>

        </div>
    </div>
</div>

<div class="ny_course">
    <div class="w1200">
        <div class="ny_course_head">
            <h2>全新健身项目</h2>
            <p>实力导师激情塑造 不只是帮你打造完美身材</p>
        </div>
        <div class="ny_course_all">
            <#if items?size gt 0 >
                <#list items as item>
                <dl>
                    <dt><a href="">
                            <#if item.headPic??>
                                <#if item.headPic?length gt 0>
                                    <img  src="/photo/view?filename=${item.headPic}" width="600" height="550" alt="">
                                <#else>
                                    <img src="/admin/images/default-head.jpg" width="600" height="550">
                                </#if>
                            </#if>
                        </a></dt>
                    <dd>
                        <h2>${item.name}</h2>
                        <p>
                         ${item.content}
                        </p>
                        <a href="javascript:void(0);" onclick="privateItemReserve(${item.id},${item.money})" class="ny_course_all_baoming">立即预定(价格:${item.money})</a>
                    </dd>
                </dl>
               </#list>
            <#else>
                <dl>
                    <dt><img src="/home/images/photo/course_img.jpg" width="600" height="550" alt=""></dt>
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
    <#include "../common/footer.ftl"/>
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
<script src="/home/js/itemReserve.js"></script>
<script>
    function privateItemReserve(itemId,itemMoney) {

        <#if Session["ylrc_home"]?exists>
        $.ajax({
            url: '/admin/payOrderLog/add',
            type: 'POST',
            data: {
                itemId:itemId,
                title: '预定私教项目',
                info:'预定私教项目',
                consumptionType:3,
                totalAmount:itemMoney,
                modeOfPaymen:0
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
        <#else >
        errorMsg("请登录后预定");
        </#if>
    }
</script>

</body>
</html>