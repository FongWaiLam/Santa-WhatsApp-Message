package com.adriane.santa_whatsapp_message.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.Map;
import java.util.Objects;

@Log4j2
@Service
public class TwilioWhatsAppReplyService
{
	@Value("${twilio.accountSid}")
	private String accountSid;
	@Value("${twilio.authToken}")
	private String authToken;

	private String whatsAppPrefix = "whatsapp:";
	private String hkContactPrefix = "+852";
	private String senderWhatsAppPrefixAndContact = "whatsapp:+14155238886"; //Twilio sandbox

	@Autowired
	private ImageProcessService imageProcessService;

	@Autowired
	private MessageAnalyzerService messageAnalyzerService;

	@Autowired
	private GoogleCloudStorageService googleCloudStorageService;

	public byte[] downloadImageFromTwilioUrl(String mediaUrl)
	{
		if (mediaUrl != null && !mediaUrl.isEmpty())
		{
			URL url = null;
			try
			{
				url = new URL(mediaUrl);
			}
			catch (MalformedURLException e)
			{
				log.error("downloadImageFromTwilioUrl() - MalformedURLException - mediaUrl: {}", mediaUrl);
				e.printStackTrace();
			}
			HttpURLConnection conn = null;
			try
			{
				conn = (HttpURLConnection) url.openConnection();
			}
			catch (IOException e)
			{
				log.error("downloadImageFromTwilioUrl() - IOException - mediaUrl: {}", mediaUrl);
				e.printStackTrace();
			}

			// Twilio Basic Auth: AccountSID:AuthToken
			String auth = accountSid + ":" + authToken;
			String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
			conn.setRequestProperty("Authorization", "Basic " + encodedAuth);

			try
			{
				return conn.getInputStream().readAllBytes();
			}
			catch (IOException e)
			{
				log.error("downloadImageFromTwilioUrl() - IOException - mediaUrl: {}", mediaUrl);
				e.printStackTrace();
			}
		}
		return null;
	}

	public Message replyWhatsAppMessage(String replyToNumber, String body, Map<String, String> params) {
		URL url = null;
		String response = "Merry Christmas!"; //Fallback
		try
		{
			url = new URL("https://img.freepik.com/free-vector/hand-drawn-christmas-wishes-lettering-collection_23-2149725762.jpg?semt=ais_hybrid&w=740&q=80"); //Fallback
		}
		catch (MalformedURLException e)
		{
			throw new RuntimeException(e);
		}

		if (Objects.nonNull(params) && params.containsKey("MediaUrl0"))
		{
			// process the image, add snow effect
			String mediaUrl = params.get("MediaUrl0");
//			String contentType = params.get("MediaContentType0"); //image/jpeg
			BufferedImage bufferedImage = createFestiveImage(mediaUrl);
			byte[] byteFile = imageProcessService.convertImageToByteArray(bufferedImage, "jpg");

			Date date = new Date();
			url = googleCloudStorageService.uploadTwilioImageBlob("santa-snow-" + date.toString(), byteFile);
			response = "🎄 Your Christmas photo is ready!";
		} else
		{
			response = messageAnalyzerService.analyzeAndReplyMessage(body);
		}
		Twilio.init(accountSid, authToken);
		Message message;

		if (Objects.nonNull(body) && body.startsWith("WISH:"))
		{
			message = Message.creator(
						new PhoneNumber(replyToNumber),
						new PhoneNumber(senderWhatsAppPrefixAndContact),
						response)
				  .create();
		} else
		{
			message = Message.creator(
						new PhoneNumber(replyToNumber),
						new PhoneNumber(senderWhatsAppPrefixAndContact),
						Arrays.asList(
							  URI.create(url.toString())
						)
				  ).setBody(response)
				  .create();
		}
		System.out.println(message.getSid());
		return message;
	}

	public BufferedImage createFestiveImage(String mediaUrl)
	{
		byte[] byteImage = downloadImageFromTwilioUrl(mediaUrl);
		BufferedImage bufferedImage = imageProcessService.bytesToBufferedImage(byteImage);
		imageProcessService.addSnowToImage(bufferedImage);
		imageProcessService.addSantaToImage(bufferedImage);
		return bufferedImage;
	}
}
