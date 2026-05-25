$(document).ready(function() {
    $('#verificationCodeImg').click(function() {
        // Append a timestamp to the URL to prevent caching
        var timestamp = new Date().getTime();
        $(this).attr('src', 'verificationCode?timestamp=' + timestamp);
    });
});
