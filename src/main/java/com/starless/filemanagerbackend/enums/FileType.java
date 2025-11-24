package com.starless.filemanagerbackend.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum FileType {


    OTHER("0", "other"), //其他
    IMAGE("1", "image"), //图片
    VIDEO("2", "video"),//视频
    AUDIO("3", "audio"),//音频
    DOCUMENT("4", "document");//文档
//    ARCHIVE("5", "压缩包");

    //存到数据库的值
    @EnumValue
    private String key;
    //前端显示的值
    @JsonValue
    private String value;




    FileType(String key, String value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public String toString() {
        return this.value;
    }

    //以值查键
    public static String getKeyByValue(String value) {
        for (FileType type : FileType.values()) {
            if (type.getValue().equalsIgnoreCase(value)) {
                return type.getKey();
            }
        }
        return null; // 或抛异常
    }

}
