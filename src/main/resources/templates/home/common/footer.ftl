<div class="w1200">
    <div class="footer_left">
        <div class="footer_left_ewm">
            <#if gymInfo?size gt 0>
            <#list gymInfo as gymInfo>

            <span>健身房图片：</span>
            <#if gymInfo.headPic??>
                <#if gymInfo.headPic?length gt 0>
                    <span><img src="/photo/view?filename=${gymInfo.headPic}"></span>
                <#else>
                    <span><img src="/admin/images/default-head.jpg"></span>
                </#if>
            </#if>
            <span>健身房名称：${gymInfo.name}</span>
            <span></span>
            <span>健身房电话：${gymInfo.mobile}</span>
            <span></span>
            <span>健身房地址：${gymInfo.address}</span>
            <span></span>
            </#list>
            </#if>
        </div>
        <a style="color: #fff" href="/system/login">前往后台</a>
    </div>
    <div class="footer_right">
        <h2 class="text-right">留言<li><a href='/home/index/coupleBackList' target="_blank">查看留言</a><span></span></li></h2>
        <form class="myform" name="myform">
            <div class="form-control">
                <label for="txttel">您的电话：</label>
                <input type="tel" id="mobile" maxlength="11" name="mobile" placeholder="请输入您的电话">
            </div>
            <div class="form-control">
                <label for="txtcontent">请您留言：</label>
                <textarea id="countent" name="countent" cols="30" rows="10" placeholder="请输入您的留言"></textarea>
            </div>
            <div class="form-control">
                <label>&nbsp;</label>
                <button type="button" id="coupleBackBtn" onclick="coupleBack()" name="button">
                    提交留言
                </button>
            </div>
        </form>
    </div>
    <div class="clearfix"></div>
</div>
<script type="text/javascript" src="/home/js/swiper-3.4.0.jquery.min.js"></script>
<script type="text/javascript" src="/home/js/msg.js"></script>
<script>
    function coupleBack() {
        let mobile = $('#mobile').val();
        if (!msg.isPoneAvailable(mobile) || msg.isEmpty(mobile)) {
            errorMsg("手机号格式不正确或者为空!")
            return
        }

        let countent = $('#countent').val();
        if (msg.isEmpty(countent)) {
            errorMsg("内容不能为空!")
            return;
        }

        $.ajax({
            url: '/home/coupleBack/add',
            type: 'POST',
            data: {
                countent: countent,
                mobile: mobile
            },
            dataType: 'json',
            success: function (data) {
                if (data.code == 0) {
                    successMsg("留言成功!")
                    $('#mobile').val("");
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
