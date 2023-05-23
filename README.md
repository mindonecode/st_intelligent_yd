# 영동 지능화 사업 환경 설정 방법

### gradle
gradle을 통해 라이브러리 설치 및 설정

* spring 설정
  스프링 기본 설정입니다.(2.7.1버전 사용)
    ```groovy
      providedRuntime 'org.springframework.boot:spring-boot-starter-tomcat'
      implementation 'org.springframework.boot:spring-boot-starter-aop'
    ```
* lombok 설정

  annotaion으로 의존성 주입을 하기 위한 lombok설정입니다.

    ```groovy
      implementation 'org.projectlombok:lombok:1.18.24'
      annotationProcessor 'org.projectlombok:lombok:1.18.24'
    ```
* configuration 설정

  configuration에서 cors설정, async설정, swagger 설정

    ```groovy
      implementation 'org.springframework.boot:spring-boot-starter-websocket'
    ```
* jwt 토큰 설정

    ```groovy
      implementation 'io.jsonwebtoken:jjwt-api:0.11.5'
      runtimeOnly 'io.jsonwebtoken:jjwt-gson:0.11.5'
      runtimeOnly 'io.jsonwebtoken:jjwt-impl:0.11.5'
    ```
* DB 설정

  DB드라이버 및 mybatis를 설정 또는 log4j를 DB의 로그를 바로 입력하기 위한 dependency

  spring starter에서 사용하는 mybatis는 2.2.2가 최신이었으므로 spring boot를 2.x로 사용해야함.

    ```groovy
      implementation 'org.postgresql:postgresql:42.5.0'
      implementation 'org.mybatis.spring.boot:mybatis-spring-boot-starter:2.2.2'
      implementation 'org.bgee.log4jdbc-log4j2:log4jdbc-log4j2-jdbc4:1.16'
    ```

* 엑셀 데이터 설정

  엑셀 데이터 읽기 쓰기를 위한 설정

    ```groovy
      implementation 'org.apache.poi:poi:5.2.2'
      implementation 'org.apache.poi:poi-ooxml:5.2.2'
    ```

### application.properties

* UTF-8 인코딩 설정.

    ```properties
      spring.http.encoding.charset=UTF-8
      spring.http.encoding.enabled=true
      spring.http.encoding.force=true
    ```

* DB 설정

    ```properties
      spring.datasource.driver-class-name=net.sf.log4jdbc.sql.jdbcapi.DriverSpy
      spring.datasource.url=jdbc:log4jdbc:postgresql://192.168.1.50/st_intelligent_std?currentSchema=st_intelligent_schema
      spring.datasource.username=st_intelligent
      spring.datasource.password=mindone
    ```

* mybatis 설정
  * dev에 설정된 db type 사용. 

    ```properties
        mybatis.mapper-locations=classpath:sqlmapper/${Globals.dbType}/**/**/*.xml
        mybatis.config-location=classpath:sqlmapper/config/config.xml
    ```

* multipart 설정

    ```properties
      spring.servlet.multipart.max-file-size=1024MB
      spring.servlet.multipart.max-request-size=1024MB
    ```

* log configuration 설정

    ```properties
      logging.config=classpath:logging/logback-${spring.profiles.include}.xml
    ```


* include 설정

    ```properties
      spring.profiles.include=dev
    ```

  * include된 application-dev.properties 설정
    * port 설정

      ```properties
          server.port=2010
      ```
    * 로그 파일 패스 및 파일 명

      ```properties
          log.path=logs
          log.filename=application
          log.config.path=${log.path}
      ```
    * config에서 사용되는 파일의 변수

      ```properties
          log.config.filename=${log.filename}
          error.log.config.filename=${log.filename}_err
      ```
    * 로그가 기록될 정보

      ```properties
          logging.level.root=debug
          logging.level.org.springframework=debug
          logging.level.org.springframework.web=debug
      ```

### log 설정
#### resources/logging/logback-dev.xml 파일

* 15초마다 설정 파일의 변경을 확인 하여 변경시 갱신

    ```xml
      <configuration scan="true" scanPeriod="15 seconds">
    ```
* spring configuration
  * property 정보
    ```xml
        <property resource="application.properties"/> 
    ```

  * include 된 property 정보 
    ```xml
          <property resource="application-dev.properties"/>
    ```
  * 저장될 log file 정보
    ```xml
          <!-- log file path -->
          <property name="LOG_PATH" value="${log.config.path}"/>
          <!-- log file name -->
          <property name="LOG_FILE_NAME" value="${log.config.filename}"/>
          <!-- err log file name -->
          <property name="ERR_LOG_FILE_NAME" value="${error.log.config.filename}"/>
    ```
  * log 저장되는 구조

    ```xml
          <property name="LOG_PATTERN" value="%-5level %d{yy-MM-dd HH:mm:ss} [%thread] [%logger{0}-%M:%line] - %msg%n "/>
    ```
  * jdbc 옵션

    ```xml
          <!-- log4jdbc 옵션 설정 -->
          <logger name="jdbc" level="OFF"/>
          <!-- connection open close 로깅 여부 -->
          <logger name="jdbc.connection" level="ERROR" />
          <!-- SQL문만 로깅할지 여부 -->
          <logger name="jdbc.sqlonly" level="OFF" />
          <!-- 쿼리문 수행에 걸린 시간 로깅 -->
          <logger name="jdbc.sqltiming" level="INFO" />
          <!-- ResultSet외 모든 JDBC 호출 정보를 로깅할지 여부 -->
          <logger name="jdbc.audit" level="OFF" />
          <!-- ResultSet 포함 모든 JDBC 호출 정보를 로깅 -->
          <logger name="jdbc.resultset" level="OFF" />
          <!-- ResultSet 포함 모든 JDBC 호출 정보를 테이블 형태로 로깅 -->
          <logger name="jdbc.resultsettable" level="OFF" />
    ```
  * spring 옵션

    ```xml
          <logger name="org.springframework" level="INFO" />
    ```
  * console 표현될 정보 

    ```xml
          <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
              <encoder class="ch.qos.logback.classic.encoder.PatternLayoutEncoder">
                  <charset>UTF-8</charset>
                  <pattern>${LOG_PATTERN}</pattern>
              </encoder>
          </appender>
  * log file에 들어갈 정보 및 파일의 저장구조 설정

    ```xml
          <appender name="FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
              <!-- 파일경로 설정 -->
              <file>${LOG_PATH}/${LOG_FILE_NAME}.log</file>
              <!-- 출력패턴 설정-->
              <encoder class="ch.qos.logback.classic.encoder.PatternLayoutEncoder">
                  <charset>UTF-8</charset>
                  <pattern>${LOG_PATTERN}</pattern>
              </encoder>
              <!-- Rolling 정책 (파일 관리설정) -->
              <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
                  <!-- .gz,.zip 등을 넣으면 자동 일자별 로그파일 압축 -->
                  <fileNamePattern>${LOG_PATH}/${LOG_FILE_NAME}.%d{yyyy-MM-dd}_%i.log</fileNamePattern>
                  <!--    파일 크기 지정할떄 사용 -->
                  <timeBasedFileNamingAndTriggeringPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP">
                      <!-- 파일당 최고 용량 kb, mb, gb -->
                      <maxFileSize>10MB</maxFileSize>
                  </timeBasedFileNamingAndTriggeringPolicy>
                  <!-- 일자별 로그파일 최대 보관주기(~일), 해당 설정일 이상된 파일은 자동으로 제거-->
                  <maxHistory>30</maxHistory>
                  <!--<MinIndex>1</MinIndex> <MaxIndex>10</MaxIndex>-->
              </rollingPolicy>
          </appender>

  * log error file에 들어갈 정보 및 파일의 저장구조 설정

    ```xml
            <appender name="ERR_FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
                <filter class="ch.qos.logback.classic.filter.LevelFilter">
                    <!-- 에러로그를 설정하고 로그의 레벨이 맞으면 onMatch, 아니라면 onMismatch  -->
                    <level>error</level>
                    <onMatch>ACCEPT</onMatch>
                    <onMismatch>DENY</onMismatch>
                </filter>
                <file>${LOG_PATH}/${ERR_LOG_FILE_NAME}.log</file>
                <encoder class="ch.qos.logback.classic.encoder.PatternLayoutEncoder">
                    <charset>UTF-8</charset>
                    <pattern>${LOG_PATTERN}</pattern>
                </encoder>
                <!-- Rolling 정책 -->
                <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">

                    <fileNamePattern>${LOG_PATH}/${ERR_LOG_FILE_NAME}.%d{yyyy-MM-dd}_%i.log</fileNamePattern>
                    <timeBasedFileNamingAndTriggeringPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP">

                        <maxFileSize>10MB</maxFileSize>
                    </timeBasedFileNamingAndTriggeringPolicy>

                    <maxHistory>30</maxHistory>
                </rollingPolicy>
            </appender>
  * log가 기본 패키지 

    ```xml
            <logger name="kr.co.mindone.intelligent" additivity="true">
                <appender-ref ref="FILE"/>
                <appender-ref ref="CONSOLE"/>
                <appender-ref ref="ERR_FILE"/>
            </logger>
  * 모든 정보 기록 

    ```xml
            <root>
                <appender-ref ref="FILE"/>
                <appender-ref ref="CONSOLE"/>
                <appender-ref ref="ERR_FILE"/>
            </root>

          </springProfile>


### swagger

```java
//패키지 위치 확인
package kr.co.mindone.intelligent.swagger;

import io.jsonwebtoken.Header;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.ApiKey;
import springfox.documentation.service.AuthorizationScope;
import springfox.documentation.service.SecurityReference;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spi.service.contexts.SecurityContext;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableSwagger2
public class SwaggerConfig {
	private static final String API_NAME = "st_intelligent API";
	private static final String API_VERSION = "0.0.1";
	private static final String API_DESCRIPTION = "하수도 지능화 API 명세서";
//기본 스웨거 설정
	@Bean
	public Docket api(){
		return new Docket(DocumentationType.SWAGGER_2)
				.select()
				.apis(RequestHandlerSelectors.basePackage("kr.co.mindone.intelligent"))
				.paths(PathSelectors.any())
				.build()
				.securityContexts(Arrays.asList(securityContext()))
				.securitySchemes(Arrays.asList(apiKey()))
				.apiInfo(apiInfo());
	}
	
//API가 표현될 정보들만 입력
	private ApiInfo apiInfo() {
		return new ApiInfoBuilder()
				.title(API_NAME)
				.description(API_DESCRIPTION)
				.version(API_VERSION)
				.build();
	}
	
//jwt를 입력할 수 있는 구조 설정
	private ApiKey apiKey() {
		return new ApiKey(Header.JWT_TYPE, HttpHeaders.AUTHORIZATION, "header");
	}

//기본 보안 상태 설정
	private SecurityContext securityContext() {
		return SecurityContext.builder().securityReferences(defaultAuth()).build();
	}

//req 요청시 토큰 모든 곳에 적용.
	private List<SecurityReference> defaultAuth() {
		AuthorizationScope authorizationScope = new AuthorizationScope("global", "accessEverything");
		AuthorizationScope[] authorizationScopes = new AuthorizationScope[1];
		authorizationScopes[0] = authorizationScope;
		return Arrays.asList(new SecurityReference(Header.JWT_TYPE, authorizationScopes));
	}

}

```

### configuration 정보

```java
package kr.co.mindone.intelligent.common.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Slf4j
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("*")
                .exposedHeaders(HttpHeaders.AUTHORIZATION)
                .maxAge(60*60)
                .allowedMethods(
                        HttpMethod.GET.name(),
                        HttpMethod.POST.name(),
                        HttpMethod.DELETE.name(),
                        HttpMethod.PUT.name(),
                        HttpMethod.PATCH.name()
                );
    }
}


```


## PostGis설치 방법

* postgis 다운 및 설치 먼저 실행

* psql posgres 접속 후 확장 플러그인 생성

```psql
create extension postgis
```

* 확장 플러그인 스키마 변경
```sql
ALTER EXTENSION postgis SET SCHEMA {schema};
```
* 변경 후 서비스 재시작.