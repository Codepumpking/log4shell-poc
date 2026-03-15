package com.example.vulnerable; //이 클래스가 해당 폴더 안에 있음을 선언

//취약한 라이브러리
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

//HTTP 요청이 오면 Spring이 해당 클래스 메서드를 자동으로 호출
@RestController
public class MainController {

		// Logger 객체 생성
    private static final Logger logger = LogManager.getLogger(MainController.class);
		
		// GET 요청이 오면 메서드 실행 
    @GetMapping("/")
    public String index(@RequestHeader(value = "X-Api-Version",
                        defaultValue = "unknown") String apiVersion) {
								        //HTTP 요청의 헤더 중 X-Api-Version 값을 꺼내서 apiVersion 변수에 입력

        // 헤더 값을 검증 없이 그대로 로깅 → 취약점 트리거 지점
        // {} 문자열을 처리할 때 ${...} 표현식을 자동으로 파싱하고 실행
        logger.info("Received a request for API version: {}", apiVersion);

        return "Hello, World!";
    }
}
