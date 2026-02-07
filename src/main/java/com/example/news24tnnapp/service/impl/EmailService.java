package com.example.news24tnnapp.service.impl;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${spring.mail.username}") // Botun real maili (Gmail icazə versin deyə)
    private String botEmail;

    @Async
    public void sendPartnershipNotification(String fullName, String company, String phone, String visitorEmail) {
        try {
            // MimeMessage daha professionaldır (HTML və Reply-To dəstəkləyir)
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, "utf-8");

            helper.setFrom(botEmail);    // Düzgün göndərən (Bot)
            helper.setTo(adminEmail);    // Alan (Admin)
            helper.setReplyTo(visitorEmail); // <--- ƏN VACİB HİSSƏ: Cavabla deyəndə müştəriyə yazacaq

            helper.setSubject("Yeni Tərəfdaşlıq Sorğusu: " + company);

            // HTML Dizayn
            String text = String.format("""
                    <h3 style="color: #2c3e50;">Yeni Tərəfdaşlıq Müraciəti</h3>
                    <p><b>Şirkət:</b> %s</p>
                    <p><b>Ad Soyad:</b> %s</p>
                    <p><b>Email:</b> <a href="mailto:%s">%s</a></p>
                    <p><b>Telefon:</b> %s</p>
                    <hr>
                    <small>Bu mesaja cavab yazsanız, birbaşa müştəriyə gedəcək.</small>
                    """, company, fullName, visitorEmail, visitorEmail, phone);

            helper.setText(text, true); // true = HTML formatında göndər

            mailSender.send(message);
            System.out.println("Email uğurla göndərildi: " + company);

        } catch (Exception e) {
            System.err.println("Xəta: " + e.getMessage());
        }
    }
}