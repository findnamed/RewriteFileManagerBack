package com.starless.filemanagerbackend.utils;

import jakarta.servlet.http.HttpServletRequest;

public class GetRealIP {

    public static String getRealIp(HttpServletRequest request) {
        // 1. 只认最左边第一个 IP（多级代理时，客户端真实 IP 在最前）
        String ip = request.getHeader("X-Forwarded-For");
        if (ip != null && !ip.isEmpty()) {
            ip = ip.split(",")[0].trim();
            // 2. 简单校验：必须是公网或私网 IPv4/IPv6，排除 unknown、空、内网保留段
            if (isValidIp(ip)) {
                return ip;
            }
        }

        // 3. 没代理时直接取连接层地址
        ip = request.getRemoteAddr();
        return isValidIp(ip) ? ip : "0.0.0.0";
    }

    /** 只做最简单格式校验，可自行扩展 */
    private static boolean isValidIp(String ip) {
        return ip != null && !ip.isEmpty()
                && !"unknown".equalsIgnoreCase(ip)
                && ip.matches("^(?:[0-9]{1,3}\\.){3}[0-9]{1,3}$|^([0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
    }
}
