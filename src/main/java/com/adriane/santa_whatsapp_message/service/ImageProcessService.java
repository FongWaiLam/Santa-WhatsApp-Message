package com.adriane.santa_whatsapp_message.service;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Random;

@Log4j2
@Service
public class ImageProcessService
{
	public void addSantaToImage(BufferedImage base)
	{
		BufferedImage santa = null;
		try(InputStream is =
			  getClass().getResourceAsStream("/static/images/santa.png"))
		{
			if (is == null) {
				throw new IllegalStateException("Santa image not found in classpath");
			}
			santa = ImageIO.read(is);
		}
		catch (IOException e)
		{
			e.printStackTrace();
			throw new RuntimeException("Failed to load Santa image", e);
		}

		int width = base.getWidth();
		int height = base.getHeight();
		int padding = width/50;

		int santaWidth = santa.getWidth();
		int santaHeight = santa.getHeight();

		int targetSantaWidth = width / 7;
		double scale = (double) targetSantaWidth / santaWidth;
		int targetSantaHeight = (int) (santaHeight * scale);

		int santaX = width - targetSantaWidth - padding;
		int santaY = height - targetSantaHeight - padding;

		Graphics2D graphics2D = base.createGraphics();

		graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));

		graphics2D.setRenderingHint(
			  RenderingHints.KEY_INTERPOLATION,
			  RenderingHints.VALUE_INTERPOLATION_BILINEAR
		);
		graphics2D.setRenderingHint(
			  RenderingHints.KEY_ANTIALIASING,
			  RenderingHints.VALUE_ANTIALIAS_ON
		);

		graphics2D.drawImage(santa, santaX, santaY, targetSantaWidth, targetSantaHeight, null);
		graphics2D.dispose();
	}

	public BufferedImage addSnowToImage(BufferedImage base) {
		int width = base.getWidth();
		int height = base.getHeight();

		Graphics2D g = base.createGraphics();
		// AlphaComposite.SRC_OVER: draw on top of what’s already there
		// 0.6f: 60% opacity
		g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.9f));
		g.setColor(Color.WHITE);
		g.setRenderingHint(
			  RenderingHints.KEY_ANTIALIASING,
			  RenderingHints.VALUE_ANTIALIAS_ON
		);

		Random random = new Random();

		for (int i = 0; i < 400; i++) {
			int x = random.nextInt(width);
			int y = random.nextInt(height);
			int size = random.nextInt(5) + 3;
			g.fillOval(x, y, size, size);
		}

		g.dispose();
		return base;
	}

	public byte[] convertImageToByteArray(BufferedImage image, String fileType)
	{
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		try
		{
			ImageIO.write(image, fileType, out);
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		return out.toByteArray();
	}

	public void saveBufferImageToFile(BufferedImage bufferedImage, String formatName, String filePath)
	{
		File file = new File(filePath);
		try
		{
			ImageIO.write(bufferedImage, formatName, file);
		} catch (IOException e)
		{
			e.printStackTrace();
			System.err.println("An I/O error occurred while writing the image.");
		} catch (IllegalArgumentException e)
		{
			// Catches if im or output is null
			System.err.println("Invalid arguments provided: " + e.getMessage());
		}
	}


	public BufferedImage bytesToBufferedImage(byte[] imageBytes) {
		ByteArrayInputStream bais = new ByteArrayInputStream(imageBytes);
		BufferedImage bufferedImage = null;
		try
		{
			bufferedImage = ImageIO.read(bais);
			bais.close();
		}
		catch (IOException e)
		{
			log.error("bytesToBufferedImage() - IOException - imageBytes: {}", imageBytes);
			e.printStackTrace();
		}

		return bufferedImage;
	}

	public BufferedImage downloadImageFromUrl(String mediaUrl)
	{
		try (InputStream in = new URL(mediaUrl).openStream()) {
			return ImageIO.read(in);
		}
		catch (MalformedURLException e)
		{
			throw new RuntimeException(e);
		}
		catch (IOException e)
		{
			throw new RuntimeException(e);
		}
	}
}
