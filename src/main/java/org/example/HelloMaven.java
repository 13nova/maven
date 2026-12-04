package org.example;

import org.apache.commons.lang3.StringUtils;

public class HelloMaven {
    public static void main(String[] args) {
        System.out.println("HELLO MAVEN!");

        boolean isBlank = StringUtils.isBlank(" ");
        System.out.println("StringUtils.isBlank(\" \") = " +isBlank);
    }

}
