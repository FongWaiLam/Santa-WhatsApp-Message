package com.adriane.santa_whatsapp_message.service;

import com.twilio.rest.api.v2010.account.Message;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.assertEquals;


@SpringBootTest(classes = TwilioWhatsAppReplyService.class)
@ActiveProfiles("test")
class TwilioWhatsAppReplyServiceTest
{
	@Autowired
	private TwilioWhatsAppReplyService twilioWhatsAppReplyService;

	@MockitoBean
	private MessageAnalyzerService messageAnalyzerService;

	@MockitoBean
	private ImageProcessService imageProcessService;

	@MockitoBean
	private GoogleCloudStorageService googleCloudStorageService;

	@Test
	public void testReplyWhatsAppMessage()
	{
		Message message = twilioWhatsAppReplyService.replyWhatsAppMessage("whatsapp:+85200000000", "hi", null);
		System.out.println(message);
		 assertEquals("queued", message.getStatus().toString());
	}
}