<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>留言</title>
</head>
<link rel="stylesheet" href="/home/css/commentstyle.css">
<link rel="stylesheet" href="/home/css/comment.css">

<body>


<div class="commentAll">
    <!--回复区域 begin-->
    <div class="comment-show">
        <#if coupleBacks?size gt 0>
            <#list coupleBacks as coupleBack>
                <div class="comment-show-con clearfix">
                    <div class="comment-show-con-list pull-left clearfix">
                        <div class="pl-text clearfix">
                            <span class="my-pl-con">${coupleBack.countent}</span>
                        </div>
                        <div class="date-dz">
                            <span class="date-dz-left pull-left comment-time">${coupleBack.createTime}</span>
                            <div class="date-dz-right pull-right comment-pl-block">
                               回复: <a  class="comment-size-name">${coupleBack.reply!""}</a>
                            </div>
                        </div>
                        <div class="hf-list-con">
                        </div>
                    </div>
                </div>
            </#list>
        </#if>
    </div>
    <!--回复区域 end-->
</div>
</body>
</html>