<!doctype html>
<html>
<head>
    <meta charset="utf-8">
    <title>百科</title>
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

<!--news start-->
<div class="ny_news">
    <div class="news_head">
        <h2>健身相关百科</h2>
        <p>健身知识、健身心得、行业资讯一手新鲜</p>
    </div>
    <div class="w1200 news_list">
        <#if encyclopedias?size gt 0>
            <#list encyclopedias as encyclopedia>
                <dl style="cursor: default">
                    <dt>${encyclopedia.createTime}</dt>
                    <dd>
                        <a>
                            <h2>${encyclopedia.title}</h2>
                            <p>${encyclopedia.content}</p>
                        </a>
                    </dd>
                </dl>
            </#list>
        <#else >
            <dl>
                <dt>暂无内容</dt>
                <dd>
                    <a>
                        <h2>暂无内容</h2>
                        <p>暂无内容</p>
                    </a>
                </dd>
            </dl>
            <dl>
                <dt>暂无内容</dt>
                <dd>
                    <a>
                        <h2>暂无内容</h2>
                        <p>暂无内容</p>
                    </a>
                </dd>
            </dl>
            <dl>
                <dt>暂无内容</dt>
                <dd>
                    <a>
                        <h2>暂无内容</h2>
                        <p>暂无内容</p>
                    </a>
                </dd>
            </dl>
            <dl>
                <dt>暂无内容</dt>
                <dd>
                    <a>
                        <h2>暂无内容</h2>
                        <p>暂无内容</p>
                    </a>
                </dd>
            </dl>
            <dl>
                <dt>暂无内容</dt>
                <dd>
                    <a>
                        <h2>暂无内容</h2>
                        <p>暂无内容</p>
                    </a>
                </dd>
            </dl>
            <dl>
                <dt>暂无内容</dt>
                <dd>
                    <a>
                        <h2>暂无内容</h2>
                        <p>暂无内容</p>
                    </a>
                </dd>
            </dl>
            <dl>
                <dt>暂无内容</dt>
                <dd>
                    <a>
                        <h2>暂无内容</h2>
                        <p>暂无内容</p>
                    </a>
                </dd>
            </dl>
        </#if>


    </div>
</div>

<div class="clearfix"></div>
<!--news end-->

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
<script type="text/javascript" src="/home/js/swiper-3.4.0.jquery.min.js"></script>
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


<script charset="utf-8" src="/home/js/itemReserve.js"></script>
<script>
    $(function () {
        $(".con-four").hover(function () {
            $(this).find(".txt-four").stop().animate({"left": 0});
        }, function () {
            $(this).find(".txt-four").stop().animate({"left": -380});
        })
    });
</script>
</body>
</html>