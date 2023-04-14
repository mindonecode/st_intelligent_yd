# 영동 지능화 사업 환경 설정 방법

### gradle
gradle을 통해 라이브러리 설치 및 설정

* spring 설정
  스프링 기본 설정입니다.(2.7.1버전 사용)

      providedRuntime 'org.springframework.boot:spring-boot-starter-tomcat'
      implementation 'org.springframework.boot:spring-boot-starter-aop'
* lombok 설정

  annotaion으로 의존성 주입을 하기 위한 lombok설정입니다.

      implementation 'org.projectlombok:lombok:1.18.24'
      annotationProcessor 'org.projectlombok:lombok:1.18.24'
* configuration 설정

  configuration에서 cors설정, async설정, swagger 설정

      implementation 'org.springframework.boot:spring-boot-starter-websocket'
* jwt 토큰 설정

      implementation 'io.jsonwebtoken:jjwt-api:0.11.5'
      runtimeOnly 'io.jsonwebtoken:jjwt-gson:0.11.5'
      runtimeOnly 'io.jsonwebtoken:jjwt-impl:0.11.5'
* DB 설정

  DB드라이버 및 mybatis를 설정 또는 log4j를 DB의 로그를 바로 입력하기 위한 dependency

  spring starter에서 사용하는 mybatis는 2.2.2가 최신이었으므로 spring boot를 2.x로 사용해야함.
 
      implementation 'org.postgresql:postgresql:42.5.0'
      implementation 'org.mybatis.spring.boot:mybatis-spring-boot-starter:2.2.2'
      implementation 'org.bgee.log4jdbc-log4j2:log4jdbc-log4j2-jdbc4:1.16'

* 엑셀 데이터 설정

  엑셀 데이터 읽기 쓰기를 위한 설정
 
      implementation 'org.apache.poi:poi:5.2.2'
      implementation 'org.apache.poi:poi-ooxml:5.2.2'

### swagger
These additional references should also help you:

* [Gradle Build Scans – insights for your project's build](https://scans.gradle.com#gradle)

