package com.example.interviewspringboot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	private final Resource indexHtml;

	public HelloController(@Value("classpath:static/index.html") Resource indexHtml) {
		this.indexHtml = indexHtml;
	}

	@GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
	public Resource hello() {
		return indexHtml;
	}

}
