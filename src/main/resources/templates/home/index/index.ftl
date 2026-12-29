<!DOCTYPE html>
<html>
<head>
    <meta content="text/html; charset=utf-8" http-equiv="Content-Type"/>
    <title>ylrc健身俱乐部</title>
    <link rel="stylesheet" href="/home/css/swiper-3.2.7.min.css"/>
    <link rel="stylesheet" href="/home/css/base.css">
    <link rel="stylesheet" href="/home/css/master.css">
    <link rel="stylesheet" href="/home/css/bannerList.css">

</head>
<body>


<#include "../common/header.ftl"/>

<div class="banner">
        <#include "../common/banner.ftl"/>
</div>

<!--course start-->
<div class="course">
    <div class="course-head">
        <h2>全新健身项目</h2>
        <p>实力导师激情塑造 不只是帮你打造完美身材</p>
    </div>
    <div class="w1200">
        <div class="content-four">
            <ul class="contentbox-four">
                <#if items?size gt 0>
                    <#list items as item>
                        <li class="con-four">
                        <#if item.headPic??>
                            <#if item.headPic?length gt 0>
                                <img src="/photo/view?filename=${item.headPic}">
                            <#else>
                                <img src="/admin/images/default-head.jpg">
                            </#if>
                        </#if>
                        <div class="txt-four">
                            <h3>${item.name}</h3>
                            <p>${item.content}</p>
                            <a href="javascript:void(0);" onclick="itemReserve(${item.id})">立即预定</a>
                        </div>
                    </#list>
                    </li>
                <#else>
                    <li class="con-four">
                        <img src="/home/images/photo/photo_03.png"/>
                        <div class="txt-four">
                            <h3>暂无健身项目</h3>
                        </div>
                    </li>
                    <li class="con-four">
                        <img src="/home/images/photo/photo_03.png"/>
                        <div class="txt-four">
                            <h3>暂无健身项目</h3>
                        </div>
                    </li>
                    <li class="con-four">
                        <img src="/home/images/photo/photo_03.png"/>
                        <div class="txt-four">
                            <h3>暂无健身项目</h3>
                        </div>
                    </li>
                </#if>


            </ul>
        </div>
    </div>
    <a href="/home/index/itemList" class="news_more1">查看更多</a>

</div>
<!--course end-->

<!--team start-->
<div id="team">
    <div class="team_head">
        <h2>行业顶级导师团队</h2>
        <p>全面的课程开设 为您的人生梦想添翼</p>
    </div>
    <div class="w1200">
        <div class="btnMode" id="slider">
            <a href="javascript:void(0);" class="prev btn"></a>
            <div class="scroll">
                <ul class="scrollContainer">
                    <#if staffs?size gt 0>
                        <#list staffs as staff>
                            <li class="panel">
                                <a href="" class="inside" target="_blank">
                                    <img width="230" height="295" src="/photo/view?filename=${staff.headPic}"/>
                                    <span>${staff.name}</span>
                                    <p>${staff.intro!""}</p>
                                </a>
                                <a href="/home/index/coachList" class="panel_more">查看更多</a>
                            </li>
                        </#list>
                    <#else >
                        <li class="panel" id="panel_1">
                            <a href="" class="inside" target="_blank">
                                <img width="230" height="295" alt="Alexander McQueen秋季"
                                     src="/home/images/photo/team.png"/>
                                <span>暂无内容</span>
                                <p>暂无内容</p>
                            </a>
                        </li>
                    </#if>

                </ul>
            </div>
            <a href="javascript:void(0);" class="next btn"></a>
        </div>
    </div>
</div>
<!--team end-->

<!--sign-up start-->
<div class="sign-up">
    <div class="w1200">
        <div class="sign-up-head">
            <h2>ylrc健身房</h2>
            <p>有健康才有一切</p>
        </div>

        <div class="ih-item circle effect5">
            <a href="#">
                <div class="img"><img src="/home/images/photo/sign1.png" alt="img"></div>
                <div class="info">
                    <div class="info-back">
                        <h3>不怕千人阻挡<br>
                            只怕自己投降
                            逆风的方向<br>更适合飞翔</h3>
                    </div>
                </div>
            </a>
        </div>
        <div class="ih-item circle effect5">
            <a href="#">
                <div class="img"><img src="/home/images/photo/sign2.png" alt="img"></div>
                <div class="info">
                    <div class="info-back">
                        <h3><br>
                            胖子没资格吃<br>
                            等你瘦了再说
                        </h3>
                    </div>
                </div>
            </a>
        </div>
        <div class="ih-item circle effect5">
            <a href="#">
                <div class="img"><img src="/home/images/photo/sign3.png" alt="img"></div>
                <div class="info">
                    <div class="info-back">
                        <h3>
                            让人迷茫的原因只有一个<br>
                            那就是本该拼搏的年纪<br>却想得太多
                            做得太少
                        </h3>
                    </div>
                </div>
            </a>
        </div>
        <div class="ih-item circle effect5">
            <a href="#">
                <div class="img"><img src="/home/images/photo/sign4.png" alt="img"></div>
                <div class="info">
                    <div class="info-back">
                        <h3>
                            塑造自己<br>
                            过程很疼<br>
                            但你最终你能收获一个更好的自己
                        </h3>
                    </div>
                </div>
            </a>
        </div>
    </div>
</div>
<!--sign-up end-->

<!--three_icon start-->
<div class="three_icon">
    <div class="w1200">
        <div class="three_icon_list">
            <span><img src="/home/images/icon/icon1.png" alt=""></span>
            <span>健身运动全面促进健康</span>
        </div>
        <div class="three_icon_list">
            <span><img src="/home/images/icon/icon2.png" alt=""></span>
            <span>健身运动改善心理状态</span>
        </div>
        <div class="three_icon_list">
            <span><img src="/home/images/icon/icon3.png" alt=""></span>
            <span>零基础包教会</span>
        </div>
    </div>
</div>
<!--three_icon end-->

<!--news start-->
<div class="news">
    <div class="news_head">
        <h2>健身相关资讯</h2>
        <p>健身知识、健身心得、行业资讯一手新鲜</p>
    </div>
    <div class="w1200 news_list">
        <#if encyclopedias?size gt 0>
            <#list encyclopedias as encyclopedia>
                <dl style="cursor: none">
                    <dt>${encyclopedia.createTime}</dt>
                    <dd>
                        <a >
                            <h2>${encyclopedia.title!""}</h2>
                            <p>${encyclopedia.title!""}
                        </a>
                    </dd>
                </dl>
            </#list>
        <#else>
            <dl>
                <dt>暂无内容</dt>

            </dl>
            <dl>
                <dt>暂无内容</dt>
            </dl>
        </#if>
    </div>
    <a href="/home/index/encyclopediaList" class="news_more">查看更多</a>
</div>

<div class="footer">
    <#include "../common/footer.ftl"/>
</div>


<script type="text/javascript" src="/home/js/jquery.min.js"></script>
<!--head js-->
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

<!--team-->
<script type="text/javascript">
    $(function () {

        /*未元素的首尾添加补白*/
        var $panels = $('#slider .scrollContainer > li');
        var $parent = $panels.parent();//或许当前li的最近一级的父元素
        var $length = $panels.length;//获取指定length值
        var $first = $panels.eq(0).clone().addClass("panel cloned").attr("id", 'panel_' + ($length + 1));//获取第一个元素并复制
        var $last = $panels.eq($length - 1).clone().addClass("cloned").attr("id", 'panel_0');
        ;//获取最后一个元素并复制
        $parent.append($first);//将li序列中的第一个添加到ul元素中的最后一个  $("#slide02").scrollLeft(0);
        $parent.prepend($last);//将li序列中的最后一个添加到ul元素中的第一个
        var totalPanels = $(".scrollContainer").children().size();//所有子元素的数字，滚动元素的个数 7
        var regWidth = $(".panel").css("width");//获取li元素的宽度
        var regImgWidth = $(".panel img").css("width");//获取其中图片的宽度
        var movingDistance = 205;//每次移动的距离
        var curWidth = 220;//当前中间li的宽度为350px
        var curHeight = 442;//当前中间li的高度未312
        var curImgWidth = 220;
        var curImgHeight = 220;
        var othersW = 200;//其他li的宽度
        var othersH = 380;//高度
        var othersImgW = 200;//其他li的宽度
        var othersImgH = 200;//高度
        var $panels = $('#slider .scrollContainer > li');//此处作用是将复制进来补白的元素重新赋值
        var $container = $('#slider .scrollContainer');
        $panels.css({'float': 'left', 'position': 'relative'});
        $("#slider").data("currentlyMoving", false);//是否正在运动中
        $container.css('width', (($panels[0] + 25) * $panels.length) + 60).css('left', '0');//计算容器的总的宽度 PS：25为margin值 offsetWidth
        var scroll = $('#slider .scroll').css('overflow', 'hidden');

        function returnToNormal(element) {//li元素返回到正常状态
            $(element).animate({width: othersW, height: othersH}).find("img").animate({
                width: othersImgW,
                height: othersImgH
            });
        };

        function growBigger(element) {//当前元素之间变大
            $(element).addClass("current").animate({
                width: curWidth,
                height: curHeight
            }).siblings().removeClass("current")
                .end().find("img").animate({width: curImgWidth, height: curImgHeight})
        }

        //direction true = right, false = left
        function change(direction) {
            //if not at the first or last panel
            if ((direction && !(curPanel < totalPanels - 2)) || (!direction && (curPanel <= 1))) {
                return false;
            }
            //if not currently moving
            if (($("#slider").data("currentlyMoving") == false)) {
                $("#slider").data("currentlyMoving", true);
                var next = direction ? curPanel + 1 : curPanel - 1;
                var leftValue = $(".scrollContainer").css("left");
                var movement = direction ? parseFloat(leftValue, 10) - movingDistance : parseFloat(leftValue, 10) + movingDistance;
                $(".scrollContainer").stop().animate({"left": movement}, function () {
                    $("#slider").data("currentlyMoving", false);
                });
                returnToNormal("#panel_" + curPanel);
                growBigger("#panel_" + next);
                curPanel = next;
                //remove all previous bound functions
                $("#panel_" + (curPanel + 1)).unbind();
                //go forward
                $("#panel_" + (curPanel + 1)).click(function () {
                    change(true);
                });
                //remove all previous bound functions
                $("#panel_" + (curPanel - 1)).unbind();
                //go back
                $("#panel_" + (curPanel - 1)).click(function () {
                    change(false);
                });
                //remove all previous bound functions
                $("#panel_" + curPanel).unbind();
            }
        }

        // Set up "Current" panel and next and prev 设置当前元素和上下
        growBigger("#panel_2");
        var curPanel = 2;
        $("#panel_" + (curPanel + 1)).click(function () {
            change(true);
            return false;
        });
        $("#panel_" + (curPanel - 1)).click(function () {
            change(false);
            return false;
        });
        //when the prev/next arrows are clicked
        $("#slider .next").click(function () {
            change(true);
        });
        $("#slider .prev").click(function () {
            change(false);
        });
        $(window).keydown(function (event) {//键盘方向键控制
            switch (event.keyCode) {
                case 13: //enter
                    $(".next").click();
                    break;
                case 37: //prev arrow
                    $(".prev").click();
                    break;
                case 39: //next arrow
                    $(".next").click();
                    break;
            }
        });

    });
</script>
<!--cert-->
<script>
    $(function () {
        function setCurrentSlide(ele, index) {
            $(".swiper1 .swiper-slide").removeClass("selected");
            ele.addClass("selected");
        }

        var swiper1 = new Swiper('.swiper1', {
            slidesPerView: 8,
            paginationClickable: true,
            spaceBetween: 10,
            freeMode: true,
            loop: false,
            onTab: function (swiper) {
                var n = swiper1.clickedIndex;
            }
        });
        // swiper1.slides.each(function(index, val) {
        //     var ele = $(this);
        //     ele.on("click", function() {
        //         setCurrentSlide(ele, index);
        //         swiper2.slideTo(index, 500, false);
        //     });
        // });
        var swiper2 = new Swiper('.swiper2', {
            direction: 'horizontal',
            loop: false,
            //			effect : 'fade',//淡入
            //effect : 'cube',//方块
            //effect : 'coverflow',//3D流
            effect: 'flip',//3D翻转
            autoHeight: true,
            onSlideChangeEnd: function (swiper) {
                var n = swiper.activeIndex;
                setCurrentSlide($(".swiper1 .swiper-slide").eq(n), n);
                swiper1.slideTo(n, 500, false);
            }
        });
    });
</script>
<script>
    $(function () {
        $(".con-four").hover(function () {
            $(this).find(".txt-four").stop().animate({"left": 0});
        }, function () {
            $(this).find(".txt-four").stop().animate({"left": -380});
        })
    });
</script>
<script charset="utf-8" src="/home/js/itemReserve.js"></script>

</body>
</html>