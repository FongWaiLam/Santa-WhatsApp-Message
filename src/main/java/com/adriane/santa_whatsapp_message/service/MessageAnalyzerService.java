package com.adriane.santa_whatsapp_message.service;

import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;
import java.util.Objects;


@Service
public class MessageAnalyzerService
{
// Target: Reply user with simple response
	public String analyzeAndReplyMessage(String message)
	{
		if (Objects.nonNull(message) && message.startsWith("WISH:"))
		{
			String gift = message.substring(5).trim();
			return "\uD83C\uDF85 Ho ho ho! Santa has noted your wish for " + gift;
		}
		else
		{
			return "Do you want to make a wish for your gift or make an image festive? 🎄\nReply\nWISH: <Gift> \nOR\nUpload an image directly.";
		}
	}
}
