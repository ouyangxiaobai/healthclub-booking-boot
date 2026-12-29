<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>健身计划</title>
    <link rel="stylesheet" href="/home/layui/css/layui.css" rel="stylesheet"/>
    <link rel="stylesheet" href="/home/css/style.css">
</head>
<body>

<header>
    <h2 class="head">健身计划</h2>

    <div class="all">
        <div class="inout">
            <input type="text" name="item" id="text" placeholder="请输入健身计划">
            <button>添加</button>
        </div>

        <div class="list">
            <ul>
                <#if plans?size gt 0>
                <#list plans as plan>
                <li>${plan.countent}<span data-id="${plan.id}" class="second">删除</span></li>
                </#list>
                </#if>
            </ul>
        </div>
    </div>
</header>


<script type="text/javascript" src="/home/js/jquery.min.js"></script>
<script type="text/javascript" src="/home/layui/layui.all.js"></script>
<script type="text/javascript" src="/home/layui/layui.js"></script>
<script src="/home/js/msg.js"></script>
<script>
    var input = document.querySelector('#text'),
        btn = document.querySelector('button'),
        ul = document.querySelector('.list ul'),
        li = document.querySelector('.list ul li');


    btn.addEventListener('click', () => {

        const val = input.value;

        if (msg.isEmpty(val)) {
            alert('请先写点东西');
        } else {
            $.ajax({
                url: '/home/plan/add',
                type: 'POST',
                data: {
                    countent: val,
                },
                dataType: 'json',
                success: function (data) {
                    if (data.code == 0) {
                        let liItems = document.createElement('li');
                        let spanTwo = document.createElement('span');
                        let stText = document.createTextNode('删除');
                        spanTwo.appendChild(stText);
                        spanTwo.setAttribute('class', 'second');
                        spanTwo.setAttribute('data-id', data.data);
                        liItems.textContent = val;
                        liItems.appendChild(spanTwo);
                        ul.prepend(liItems);
                        /* to make the input empty after you click the button */;
                        $(".second").click(function (){
                            $(this).parents('li').remove()
                        })
                    } else {
                        alert(data.msg);
                    }
                },
                error: function (data) {
                    alert('网络错误!');
                }
            });
            document.querySelector('#text').value = '';
        }
    });

   // $(".second").click(function (){
   //
   // })

    $('.list').on("click",".second",function(){
        var spanThis = $(this);
        var id = spanThis.attr("data-id");

        $.ajax({
            url: '/home/plan/delete',
            type: 'POST',
            data: {
                id: id,
            },
            dataType: 'json',
            success: function (data) {
                if (data.code == 0) {
                    spanThis.parents('li').remove()
                } else {
                    alert(data.msg);
                }
            },
            error: function (data) {
                alert('网络错误!');
            }
        });
    })
</script>

</body>
</html>
