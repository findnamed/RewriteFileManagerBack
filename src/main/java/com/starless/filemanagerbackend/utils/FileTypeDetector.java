package com.starless.filemanagerbackend.utils;

import org.springframework.stereotype.Component;

import java.io.IOException;

//判断文件类型
public class FileTypeDetector {

    public static String getFileType(String fileName) throws IOException {
        String extension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        if (extension.equals("jpg") || extension.equals("jpeg") || extension.equals("png") || extension.equals("gif")) {
            return "1";
        } else if (extension.equals("mp4") || extension.equals("avi") || extension.equals("mov") || extension.equals("wmv")) {
            return "2";
        } else if (extension.equals("mp3") || extension.equals("wav") || extension.equals("flac") || extension.equals("aac")) {
            return "3";
        }
//        else if(extension.equals("zip") || extension.equals("rar") || extension.equals("7z") || extension.equals("tar") || extension.equals("gz")){
//            return "5";
//        }
        else if (extension.equals("dpsx") || extension.equals("etx") || extension.equals("wpsx") || extension.equals("wdb") || extension.equals("dpt") || extension.equals("ett") || extension.equals("wpt") || extension.equals("et") || extension.equals("dps") || extension.equals("doc") || extension.equals("docx") || extension.equals("wps") || extension.equals("txt") || extension.equals("docx") || extension.equals("xls") || extension.equals("xlsx") || extension.equals("ppt") || extension.equals("pptx") || extension.equals("pdf")) {
            return "4";
        } else {
            return "0";
        }
    }
}
