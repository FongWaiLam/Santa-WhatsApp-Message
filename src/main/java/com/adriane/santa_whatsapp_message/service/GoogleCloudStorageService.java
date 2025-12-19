package com.adriane.santa_whatsapp_message.service;


import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.concurrent.TimeUnit;

@Service
public class GoogleCloudStorageService
{

	public URL uploadTwilioImageBlob(String fileName, String filePath)
	{
		byte[] fileBytes = null;
		try
		{
			fileBytes = Files.readAllBytes(Paths.get(filePath));
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		return uploadTwilioImageBlob(fileName, fileBytes);
	}

	public URL uploadTwilioImageBlob(String fileName, byte[] fileBytes)
	{
		String bucketName = "hys-twilio-media";
		String blobNamePrefix = "twilio/";
		String contentType = "image/jpeg";

//		Credentials credentials = null;
//		try
//		{
//			credentials = GoogleCredentials
//				  .fromStream(new FileInputStream("gcp/PROJECT_ID-feac88150e95.json"));
//		}
//		catch (IOException e)
//		{
//			e.printStackTrace();
//		}

//		Storage storage = StorageOptions.newBuilder().setCredentials(credentials)
//			  .setProjectId("PROJECT_ID").build().getService();

		Storage storage = StorageOptions.getDefaultInstance().getService();
		//		Bucket bucket = storage.get(bucketName);

		// Blob 1
		String testImageObjectName = blobNamePrefix + fileName;
		BlobId blobId = BlobId.of(bucketName, testImageObjectName);
		BlobInfo blobInfo = BlobInfo.newBuilder(blobId)
			  .setContentType(contentType)
			  .build();

		storage.create(blobInfo, fileBytes);


		//		BlobInfo blobInfo = BlobInfo.newBuilder(BlobId.of(bucketName, testImageObjectName)).build();
		URL url = storage.signUrl(
			  blobInfo,
			  30, TimeUnit.MINUTES, // 30 minutes
			  Storage.SignUrlOption.withV4Signature()
		);
		System.out.println(url);

		return url;
	}
}
