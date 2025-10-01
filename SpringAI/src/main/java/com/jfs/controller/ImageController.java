package com.jfs.controller;

import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ImageController {
	
	@Autowired
	ImageModel imageModel;
	
	@PostMapping("/generateImage")
	public String generateImage(@RequestParam("prompt") String prompt,Model model) {
		
		OpenAiImageOptions openai = OpenAiImageOptions.builder().model("dall-e-3").N(1).height(1024).quality("hd").build();
		
		ImagePrompt imagePrompt = new ImagePrompt(prompt,openai);
		ImageResponse imageResponse = imageModel.call(imagePrompt);
		String url = imageResponse.getResult().getOutput().getUrl();
		model.addAttribute("url",url);
		return "imageModel";
	}
}
