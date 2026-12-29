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