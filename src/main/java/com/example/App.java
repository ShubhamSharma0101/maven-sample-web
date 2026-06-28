package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @GetMapping("/")
    public String displayLandingPage() {
        return "<!DOCTYPE html>" +
               "<html>" +
               "<head>" +
               "    <title>Java Space Base</title>" +
               "    <style>" +
               "        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #0f172a; color: #f8fafc; margin: 0; padding: 0; display: flex; justify-content: center; align-items: center; height: 100vh; }" +
               "        .dashboard-container { text-align: center; background: linear-gradient(145deg, #1e293b, #0f172a); padding: 3rem; border-radius: 24px; box-shadow: 0 20px 25px -5px rgb(0 0 0 / 0.5), 0 8px 10px -6px rgb(0 0 0 / 0.5); border: 2px solid #3b82f6; max-width: 500px; }" +
               "        h1 { font-size: 2.5rem; margin-bottom: 0.5rem; color: #3b82f6; text-transform: uppercase; letter-spacing: 2px; text-shadow: 0 0 10px rgba(59,130,246,0.5); }" +
               "        p { color: #94a3b8; font-size: 1.1rem; margin-bottom: 2rem; }" +
               "        .badge { background-color: #10b981; color: white; padding: 0.4rem 1rem; border-radius: 50px; font-weight: bold; font-size: 0.85rem; display: inline-block; margin-bottom: 1.5rem; box-shadow: 0 0 15px rgba(16,185,129,0.4); }" +
               "        .grid { display: grid; grid-template-columns: 1fr 1fr; gap: 1rem; margin-top: 2rem; }" +
               "        .card { background-color: #1e293b; padding: 1rem; border-radius: 12px; border: 1px solid #334155; transition: transform 0.2s; }" +
               "        .card:hover { transform: translateY(-5px); border-color: #60a5fa; }" +
               "        .stat { font-size: 1.8rem; font-weight: bold; color: #f59e0b; margin-bottom: 0.2rem; }" +
               "        .label { font-size: 0.8rem; color: #64748b; text-transform: uppercase; }" +
               "    </style>" +
               "</head>" +
               "<body>" +
               "    <div class='dashboard-container'>" +
               "        <span class='badge'>🚀 MAIN ENGINE ONLINE</span>" +
               "        <h1>Java Space Base</h1>" +
               "        <p>Your Spring Boot web portal is running successfully from Maven compile blocks.</p>" +
               "        <div class='grid'>" +
               "            <div class='card'>" +
               "                <div class='stat'>200 OK</div>" +
               "                <div class='label'>Server Status</div>" +
               "            </div>" +
               "            <div class='card'>" +
               "                <div class='stat'>v1.0</div>" +
               "                <div class='label'>App Version</div>" +
               "            </div>" +
               "        </div>" +
               "    </div>" +
               "</body>" +
               "</html>";
    }
}
