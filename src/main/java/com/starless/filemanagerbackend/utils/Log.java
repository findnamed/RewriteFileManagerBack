package com.starless.filemanagerbackend.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//集成Log

public final class Log  {

    public static final Logger INFO = LoggerFactory.getLogger("info.logger");
    public static final Logger ERROR = LoggerFactory.getLogger("error.logger");
    public static final Logger USER = LoggerFactory.getLogger("user.custom");
    public static final Logger WARN = LoggerFactory.getLogger("warn.logger");

    /* ---------- 包装 ---------- */
    public static void INFO(String msg, Object... args) {
        INFO.info(msg, args);
    }
    public static void ERROR(String msg, Object... args) {
        ERROR.error(msg, args);
    }
    public static void USER(String msg, Object... args) {
        USER.info(msg, args);
    }
    public static void WARN(String msg, Object... args) {
        WARN.warn(msg, args);
    }

    private Log() {
        // 禁止实例化
    }
}
