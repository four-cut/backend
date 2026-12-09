package com.fourcut.photo.site;

import java.net.URI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 도메인 루트. 플레이스토어의 "개발자 웹사이트"가 이 주소라서, 사람이 들어오면
 * 앱 소개·고객 지원 페이지(GitHub Pages)로 보낸다.
 *
 * 같은 이유로 /app-ads.txt 도 이 도메인 루트에 있어야 한다(AdMob 이 앱 소유를
 * 확인할 때 개발자 웹사이트의 호스트 루트만 본다). 파일은 static/app-ads.txt.
 */
@RestController
public class SiteController {

	static final URI HOME = URI.create("https://four-cut.github.io/frontend/");

	@GetMapping("/")
	public ResponseEntity<Void> home() {
		return ResponseEntity.status(HttpStatus.FOUND).location(HOME).build();
	}
}
