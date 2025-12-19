package com.adriane.santa_whatsapp_message.controller;

import com.adriane.santa_whatsapp_message.service.TwilioWhatsAppReplyService;
import com.twilio.rest.api.v2010.account.Message;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@Tag(name = "Twilio WhatsApp", description = "Operations for reply to user initiated WhatsApp message")
@RestController
@RequestMapping("/twilio/whatsapp")
public class TwilioWhatsAppController
{
	@Autowired
	private TwilioWhatsAppReplyService twilioWhatsAppReplyService;


//	  | Parameter                        | Meaning                         |
//	  | -------------------------------- | ------------------------------- |
//	  | `NumMedia`                       | Number of media files attached  |
//	  | `MediaUrl0`                      | URL to download the first media |
//	  | `MediaContentType0`              | MIME type of the first media    |
//	  | `MediaUrl1`, `MediaContentType1` | Additional media (if any)       |

	@Operation( summary = "reply to user message webhook",
	description = "Reply the from contact from Twilio by sending a message")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Replied",
		content = @Content(schema = @Schema(implementation = Message.class)))})
	@PostMapping(
		  value = "/webhook"
	)
	public ResponseEntity<Message> reply(
		  @RequestParam(name = "From", required = true) String from,
		  @RequestParam(name = "Body", required = false) String body,
		  @RequestParam Map<String, String> params)
	{
		return ResponseEntity.ok(twilioWhatsAppReplyService.replyWhatsAppMessage(from, body, params));
	}
}
