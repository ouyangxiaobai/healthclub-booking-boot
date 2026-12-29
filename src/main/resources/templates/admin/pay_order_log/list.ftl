<!DOCTYPE html>
<html lang="zh">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no"/>
    <title>${siteName!""}|充值管理-${title!""}</title>
    <#include "../common/header.ftl"/>
    <style>
        td {
            vertical-align: middle;
        }
    </style>
</head>

<body>
<div class="lyear-layout-web">
    <div class="lyear-layout-container">
        <!--左侧导航-->
        <aside class="lyear-layout-sidebar">

            <!-- logo -->
            <div id="logo" class="sidebar-header">
                <a href="/system/index"><img src="/admin/images/logo-sidebar.png" title="${siteName!""}"
                                             alt="${siteName!""}"/></a>
            </div>
            <div class="lyear-layout-sidebar-scroll">
                <#include "../common/left-menu.ftl"/>
            </div>

        </aside>
        <!--End 左侧导航-->

        <#include "../common/header-menu.ftl"/>

        <!--页面主要内容-->
        <main class="lyear-layout-content">

            <div class="container-fluid">

                <div class="row">
                    <div class="col-lg-12">
                        <div class="card">
                            <div class="card-toolbar clearfix">
                                <form class="pull-right search-bar" method="get" action="list" role="form">
                                    <div class="input-group">
                                        <div class="input-group-btn">
                                            <button class="btn btn-default dropdown-toggle" id="search-btn"
                                                    data-toggle="dropdown" type="button" aria-haspopup="true"
                                                    aria-expanded="false">
                                                手机号 <span class="caret"></span>
                                            </button>
                                            <ul class="dropdown-menu">
                                                <li><a tabindex="-1" href="javascript:void(0)"
                                                       data-field="title">手机号</a></li>
                                            </ul>
                                        </div>
                                        <input type="text" class="form-control" value="${mobile!""}" name="people.mobile"
                                               placeholder="请输入手机号">
                                        <span class="input-group-btn">
                      <button class="btn btn-primary" type="submit">搜索</button>
                    </span>
                                    </div>
                                </form>
                                <#include "../common/third-menu.ftl"/>
                            </div>
                            <div class="card-body">

                                <div class="table-responsive">
                                    <table class="table table-bordered">
                                        <thead>
                                        <tr>
                                            <th>充值人手机号</th>
                                            <th>订单记录号</th>
                                            <th>支付平台交易号</th>
                                            <th>支付金额</th>
                                            <th>支付状态</th>
                                            <th>支付方式</th>
                                            <th>类型</th>
                                            <th>支付时间</th>
                                        </tr>
                                        </thead>
                                        <tbody>
                                        <#if pageBean.content?size gt 0>
                                            <#list pageBean.content as payOrderLog>
                                                <tr>
                                                    <td style="vertical-align:middle;">${payOrderLog.people.mobile}</td>
                                                    <td style="vertical-align:middle;">${payOrderLog.outTradeNo}</td>
                                                    <td style="vertical-align:middle;">${payOrderLog.tradeNo!""}</td>
                                                    <td style="vertical-align:middle;">${payOrderLog.totalAmount!""}</td>
                                                    <td style="vertical-align:middle;">
                                                        <#if payOrderLog.status == 0>
                                                            <font class="text-warning">未支付</font>
                                                        <#elseif  payOrderLog.status == 1>
                                                            <font class="text-success">已支付</font>
                                                        <#elseif payOrderLog.status == 2>
                                                            <font class="text-info">已关闭</font>
                                                        <#else>
                                                            未知
                                                        </#if>
                                                    </td>
                                                    <td style="vertical-align:middle;">
                                                        <#if payOrderLog.modeOfPaymen == 0>
                                                            支付宝
                                                        <#elseif payOrderLog.modeOfPaymen == 1>
                                                            微信
                                                        <#else >
                                                            未知
                                                        </#if>
                                                    </td>

                                                    <td style="vertical-align:middle;">
                                                        <#if payOrderLog.consumptionType == 0>
                                                            月费会员
                                                        <#elseif payOrderLog.consumptionType == 1>
                                                            季费会员
                                                        <#elseif payOrderLog.consumptionType == 2>
                                                            年费会员
                                                        <#elseif payOrderLog.consumptionType == 3>
                                                           预定项目
                                                        <#else >
                                                            未知
                                                        </#if>
                                                    </td>
                                                    <td style="vertical-align:middle;">
                                                        <#if  payOrderLog.status == 1>
                                                             <font class="text-success">${payOrderLog.payTime}</font>
                                                             <#else>
                                                             无
                                                        </#if>
                                                    </td>
                                                </tr>
                                            </#list>
                                        <#else>
                                            <tr align="center">
                                                <td colspan="9">这里空空如也！</td>
                                            </tr>
                                        </#if>
                                        </tbody>
                                    </table>
                                </div>
                                <#if pageBean.total gt 0>
                                    <ul class="pagination ">
                                        <#if pageBean.currentPage == 1>
                                            <li class="disabled"><span>«</span></li>
                                        <#else>
                                            <li><a href="list?mobile=${mobile!""}&currentPage=1">«</a></li>
                                        </#if>
                                        <#list pageBean.currentShowPage as showPage>
                                            <#if pageBean.currentPage == showPage>
                                                <li class="active"><span>${showPage}</span></li>
                                            <#else>
                                                <li>
                                                    <a href="list?mobile=${mobile!""}&currentPage=${showPage}">${showPage}</a>
                                                </li>
                                            </#if>
                                        </#list>
                                        <#if pageBean.currentPage == pageBean.totalPage>
                                            <li class="disabled"><span>»</span></li>
                                        <#else>
                                            <li>
                                                <a href="list?mobile=${mobile!""}&currentPage=${pageBean.totalPage}">»</a>
                                            </li>
                                        </#if>
                                        <li><span>共${pageBean.totalPage}页,${pageBean.total}条数据</span></li>
                                    </ul>
                                </#if>
                            </div>
                        </div>
                    </div>

                </div>

            </div>

        </main>
        <!--End 页面主要内容-->
    </div>
</div>
<#include "../common/footer.ftl"/>
<script type="text/javascript" src="/admin/js/perfect-scrollbar.min.js"></script>
<script type="text/javascript" src="/admin/js/main.min.js"></script>
<script type="text/javascript">
    $(document).ready(function () {

    });

    }
</script>
</body>
</html>