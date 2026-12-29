<!doctype html>
<html>
<head>
    <meta charset="utf-8">
    <title>器材</title>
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
            <h2>齐全的健身器材 为您的锻炼如虎添翼</h2>

        </div>
        <div class="ny_jiaolian_all">
            <#if instruments?size gt 0>
                <#list instruments as instrument>
                    <dl>
                        <dt><a>
                                <#if instrument.headPic??>
                                    <#if instrument.headPic?length gt 0>
                                        <img src="/photo/view?filename=${instrument.headPic}" width="440" height="440" alt="">
                                    <#else>
                                        <img src="/home/images/photo/course_img.jpg" width="440" height="440" alt="">
                                    </#if>
                                </#if>
                            </a>
                        </dt>
                        <dd>
                            <h2>${instrument.name!""}</h2>
                            <p>
                                ${instrument.intro!""}
                            </p>
                            <p>
                                ${instrument.useF!""}
                            </p>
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

</body>
</html>