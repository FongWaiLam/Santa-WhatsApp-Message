package com.adriane.santa_whatsapp_message.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = ImageProcessService.class)
@ActiveProfiles("test")
class ImageProcessServiceTest
{
	@Autowired
	private ImageProcessService imageProcessService;

	@Test
	public void testDownloadImageFromUrl()
	{
		imageProcessService.downloadImageFromUrl("https://res.klook.com/image/upload/fl_lossy.progressive,q_60/v1755071654/destination/rjgbib6j1mmzviy5gvi1.jpg");
	}

	@Test
	public void testAddSantaToImage()
	{
		BufferedImage bufferedImage = imageProcessService.downloadImageFromUrl("https://res.klook.com/image/upload/fl_lossy.progressive,q_60/v1755071654/destination/rjgbib6j1mmzviy5gvi1.jpg");
		imageProcessService.addSantaToImage(bufferedImage);
		imageProcessService.saveBufferImageToFile(bufferedImage, "jpg", "C:\\Users\\UserName\\Pictures\\santa-on-image.jpg");
	}

	@Test
	public void testSnowToImage()
	{
		BufferedImage bufferedImage = imageProcessService.downloadImageFromUrl("https://res.klook.com/image/upload/fl_lossy.progressive,q_60/v1755071654/destination/rjgbib6j1mmzviy5gvi1.jpg");
		imageProcessService.addSnowToImage(bufferedImage);
		imageProcessService.saveBufferImageToFile(bufferedImage, "jpg", "C:\\Users\\UserName\\Pictures\\snow-on-image.jpg");
	}

	@Test
	public void testSnowAndSantaToImage()
	{
		BufferedImage bufferedImage = imageProcessService.downloadImageFromUrl("https://res.klook.com/image/upload/fl_lossy.progressive,q_60/v1755071654/destination/rjgbib6j1mmzviy5gvi1.jpg");
		imageProcessService.addSnowToImage(bufferedImage);
		imageProcessService.addSantaToImage(bufferedImage);
		imageProcessService.saveBufferImageToFile(bufferedImage, "jpg", "C:\\Users\\UserName\\Pictures\\snow-santa-on-image.jpg");
	}

	@Test
	public void testSaveBufferImageToFile()
	{
		BufferedImage bufferedImage = imageProcessService.downloadImageFromUrl("https://res.klook.com/image/upload/fl_lossy.progressive,q_60/v1755071654/destination/rjgbib6j1mmzviy5gvi1.jpg");
		imageProcessService.saveBufferImageToFile(bufferedImage, "jpg", "C:\\Users\\UserName\\Pictures\\download-image.jpg");

	}
}