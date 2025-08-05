package com.haifachagwey.junitdemo;
//
import jdk.jfr.Enabled;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.*;

public class ConditionlTest {

    @Test
    @Disabled("Don't run until JIRA #123 is resolved")
    void basicTest(){
        // execute methods and perform asserts
    }

    @Test
    @EnabledOnOs(OS.WINDOWS)
    void testForWindowsOnly(){
        // execute methods and perform asserts
    }

    @Test
    @EnabledOnOs({OS.MAC, OS.WINDOWS})
    void testForMacAndWindowsOnly(){
        // execute methods and perform asserts
    }

    @Test
    @EnabledOnOs(OS.LINUX)
    void testForLinuxOnly(){
        // execute methods and perform asserts
    }
    @Test
    @EnabledOnJre(JRE.JAVA_17)
    void testOnlyFORJava17(){
        // execute methods and perform asserts
    }
    @Test
    @EnabledOnJre(JRE.JAVA_13)
    void testOnlyFORJava13(){
        // execute methods and perform asserts
    }

    @Test
    @EnabledForJreRange(min = JRE.JAVA_13, max = JRE.JAVA_17)
    void testOnlyForJavaRange(){

    }

    @Test
    @EnabledForJreRange(min = JRE.JAVA_11)
    void testOnlyForJavaRangeMin(){

    }

    @Test
    @EnabledIfEnvironmentVariable(named = "LUV2CODE_ENV", matches = "DEV")
    void testOnlyForDevEnvironment(){

    }

    @Test
    @EnabledIfSystemProperty(named="LUV2CODE_SYS_PROP", matches="CI_CD_DEPLOY")
    void testOnlyForSystemProperty(){

    }

}
