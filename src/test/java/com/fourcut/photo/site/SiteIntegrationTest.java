package com.fourcut.photo.site;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class SiteIntegrationTest {

	@Autowired
	private MockMvc mockMvc;

	// AdMob 크롤러는 로그인하지 않는다. 막히면 앱 인증이 안 되고 광고가 제한된다.
	@Test
	void app_ads_txt는_로그인_없이_텍스트로_열린다() throws Exception {
		mockMvc.perform(get("/app-ads.txt"))
			.andExpect(status().isOk())
			.andExpect(content().contentTypeCompatibleWith("text/plain"))
			.andExpect(content().string(containsString("google.com, pub-1119181476061378, DIRECT, f08c47fec0942fa0")));
	}

	@Test
	void 루트로_들어오면_앱_소개_페이지로_보낸다() throws Exception {
		mockMvc.perform(get("/"))
			.andExpect(status().isFound())
			.andExpect(header().string("Location", "https://four-cut.github.io/frontend/"));
	}

	// 루트만 연 것이지 다른 경로까지 열린 게 아니다.
	@Test
	void 다른_경로는_여전히_인증이_필요하다() throws Exception {
		mockMvc.perform(get("/api/members/me"))
			.andExpect(status().isUnauthorized());
	}
}
