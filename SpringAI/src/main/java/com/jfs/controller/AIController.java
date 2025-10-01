package com.jfs.controller;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class AIController {
	
	@Autowired
	ChatModel chatModel;
	
	@PostMapping("/flmgpt")
	public String talkToAI(@RequestParam(name="prompt") String prompt,Model model) {
		String resp = chatModel.call(prompt);
		model.addAttribute("response",resp);
		return "index";
	}
	
}
