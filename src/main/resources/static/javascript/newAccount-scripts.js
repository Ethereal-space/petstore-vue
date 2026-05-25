$(document).ready(function() {
    // 存储常用选择器
    const $usernamemsg = $('#usernamemsg');
    const $passwordmsg = $('#passwordmsg');
    const $levels = $('.levels');
    const $repeatedmsg = $('#repeatedmsg');
    const $repeatedText = $('#repeatedText');
    const $repeatedPassword = $('#repeatedPassword');
    const $userid = $('#userid');
    const $password = $('#password');
    const $msg = $('#msg');

    // 隐藏初始消息
    $usernamemsg.hide();
    $passwordmsg.hide();
    $levels.hide();
    $('.levels *').hide();
    $repeatedmsg.hide();

    // 处理重复密码的验证
    $repeatedPassword.on('blur', function() {
        const inputPassword = $password.val();
        const repeatedPassword = $repeatedPassword.val();

        if (inputPassword !== '') {
            if (repeatedPassword === '') {
                $repeatedmsg.show();
                $repeatedText.show().text("please repeat the password!");
            } else if (repeatedPassword !== inputPassword) {
                $repeatedmsg.show();
                $repeatedText.show().text("different!");
            } else {
                $repeatedmsg.hide();
                $repeatedText.hide();
            }
        } else {
            $repeatedmsg.hide();
            $repeatedText.hide();
        }
    });

    // 处理用户名的验证
    $userid.on('blur', function() {
        const username = $userid.val(); // 用变量存储用户输入的用户名
        if (username === '') {
            $msg.hide();
            $usernamemsg.hide();
            return;
        }

        // 调用 validateUsername 函数并处理 Promise
        validateUsername(username).then(function(result) {
            if (result !== UsernameValidationResult.VALID) {
                $msg.text(result).show();
                $usernamemsg.show();
            } else {
                $msg.text('').hide();
                $usernamemsg.hide();
            }
        });
    });

    // 处理密码的验证
    $password.on('blur', function() {
        $levels.find('*').hide(); // 隐藏所有安全级别提示
        const passwordValue = $password.val();

        if (passwordValue === '') {
            $passwordmsg.hide();
            $levels.hide();
            return;
        }

        const type = safetyLevel(passwordValue);
        if (type === -2) {
            $('.invalidText').text('Password contains invalid characters!').show();
            $('.invalidInfo').show();
        } else if (type === -1) {
            $('.invalidText').text('Password should contain a digit!').show();
            $('.invalidInfo').show();
        } else if (type === 0) {
            $('.invalidText').text("Password shouldn't only contain digits!").show();
            $('.invalidInfo').show();
        } else {
            // 显示对应的安全级别信息
            if (type === 1) {
                $('.lowInfo').show();
            } else if (type === 2) {
                $('.mediumInfo').show();
            } else if (type === 3) {
                $('.highInfo').show();
            }
        }

        $passwordmsg.show();
        $levels.show();
    });
});

// 用户名验证常量
const UsernameValidationResult = {
    VALID: 0,
    INVALID_LENGTH: 'The length should be between 3 and 20!',
    INVALID_CHARACTERS: 'Username contains invalid characters!',
    INVALID_START: "You shouldn't begin with a digit!",
    INCALID_REPEATED: 'The username already exists!'
};

// 检查用户名是否有效
function validateUsername(username) {
    const minLength = 3;   // 最小长度
    const maxLength = 20;  // 最大长度
    const validChars = /^[a-zA-Z0-9_-]+$/; // 允许的字符范围

    // 检查长度
    if (username.length < minLength || username.length > maxLength) {
        return Promise.resolve(UsernameValidationResult.INVALID_LENGTH); // 无效长度
    }

    // 检查字符集
    if (!validChars.test(username)) {
        return Promise.resolve(UsernameValidationResult.INVALID_CHARACTERS); // 包含无效字符
    }

    // 检查开头字符（希望不允许以数字开头）
    if (/^[0-9]/.test(username[0])) {
        return Promise.resolve(UsernameValidationResult.INVALID_START); // 不能以数字开始
    }

    // 发起 AJAX 请求检查用户名是否存在
    return $.ajax({
        type: 'GET',
        url: 'http://localhost:8080/csu_javaweb_group_assignment/usernameExist?newname=' + username,
        dataType: 'json' // 确保我们期望 JSON 格式的响应
    }).then(function(data) {
        // 根据 AJAX 请求返回结果决定返回值
        if (data.success) {
            return Promise.resolve(UsernameValidationResult.INCALID_REPEATED); // 用户名已存在
        }
        return Promise.resolve(UsernameValidationResult.VALID); // 用户名有效
    }).catch(function(err) {
        console.error(err);
        return Promise.resolve(UsernameValidationResult.INVALID_CHARACTERS); // 处理错误的时候可以返回一个提示
    });
}
/**
 * -2   有非法字符串
 * -1   不含有数字
 * 0    不能只含有数字
 * 1    安全系数低
 * 2    安全系数中
 * 3    安全系数高
 */
function safetyLevel(password) {
    let level = 0;
    const allowed = /^[!@#\$0-9a-zA-Z]+$/;  // 允许的字符范围
    const special = /[!@#$]/;              // 特殊字符
    const digit = /[0-9]/;                 // 数字
    const lower = /[a-z]/;                 // 小写字母
    const upper = /[A-Z]/;                 // 大写字母

    // 1. 检查是否有非法字符
    if (!allowed.test(password)) {
        return -2; // 返回 -2，表示有非法字符串
    }

    // 2. 检查是否含有数字
    if (!digit.test(password)) {
        return -1; // 返回 -1，表示不含有数字
    }

    // 3. 检查是否只含有数字
    if (/^\d+$/.test(password)) {
        return 0; // 返回 0，表示不能只含有数字
    }

    // 4. 计算安全等级
    if (special.test(password)) {
        level++; // 有特殊字符
    }
    if (lower.test(password)) {
        level++; // 有小写字母
    }
    if (upper.test(password)) {
        level++; // 有大写字母
    }

    return level; // 返回安全等级
}