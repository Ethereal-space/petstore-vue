$(document).ready(function() {
    // Hover 事件，修改背景色和显示内容
    $('#Content').hover(
        function() {
            // 鼠标悬停时
            $(this).css('transform', 'scale(1.05)'); /* 放大尺寸 */
            $('a').fadeIn(); // 显示链接
        },
        function() {
            // 鼠标离开时
            $(this).css('transform', 'scale(1)'); /* 恢复原尺寸 */
            $('a').fadeOut(); // 隐藏链接
        }
    );
});
