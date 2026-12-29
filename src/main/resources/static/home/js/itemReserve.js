function itemReserve(itemId){
    $.ajax({
        url: '/home/itemReserve/add',
        type: 'POST',
        data: {
            'item.id':itemId
        },
        dataType: 'json',
        success: function (data) {
            if (data.code == 0) {
               successMsg("健身项目预定成功!重新登陆后即可查看记录哦!",{icon:1});
            } else {
                errorMsg(data.msg)
            }
        },
        error: function (data) {
            alert('网络错误!');
        }
    });
}

layui.use(['carousel', 'form'], function () {
    var carousel = layui.carousel
        , form = layui.form;

    carousel.render({
        elem: '#test2'
        , interval: 1800
        , anim: 'fade'
        , height: '700px'
        , width: '1920px'
    });

});
