# Product Requirements Document (PRD): Shilpa-Kala Showcase

## 1. Project Overview
**Name:** Shilpa-Kala Showcase (National Pride)
**Platform:** Android Mobile Application
**Objective:** To create a premium "Digital Gallery" connecting traditional stone and wood carvers (Shilpis) with national and international buyers.

## 2. Problem Statement
Stone carvers in heritage regions like Shivarapatna create world-class idols, yet they severely lack a digital footprint. International and national buyers face difficulties discovering and reaching these artisans. Consequently, this ancient art is at risk of fading as the younger generation perceives a lack of modern marketing and viable economic avenues.

## 3. The Vision
Shilpa-Kala Showcase serves as a dedicated platform for these master craftsmen. It acts as a verified portfolio app where Shilpis can exhibit their ongoing and completed masterpieces. The application bridges the gap between "Ancient Art" and the "Modern Buyer," ensuring the artisans receive the recognition and economic benefits they deserve.

## 4. Target Audience
*   **Primary Users (Creators):** Traditional stone and wood carvers (Shilpis).
*   **Secondary Users (Consumers):** National and international art collectors, interior designers, and modern buyers looking for authentic, handcrafted sculptures.

## 5. Core Features & User Flow
*   **Artist Portfolio:** A high-quality, scrolling image gallery displaying finished sculptures.
*   **Work-in-Progress (Timeline):** A visual storytelling feature that documents the transformation of a raw stone block into a finished statue.
*   **Order Inquiry:** A frictionless "Enquire" button that redirects the user to WhatsApp with a pre-formatted message (including the specific Product ID).
*   **Heritage Story:** An educational section detailing the history and significance of specific carving styles (e.g., Hoysala architecture).

## 6. Technical Implementation Details
*   **Image Optimization:** Utilize the **Glide** library for efficient, smooth loading and caching of high-resolution sculpture photos. The app must handle at least 20 high-res images concurrently without frame drops or memory leaks.
*   **Interactivity:** Implement pinch-to-zoom and pan functionalities for images to allow buyers to inspect intricate carving details closely.
*   **External Integration:** Use Android `Intent` (`ACTION_VIEW` or `ACTION_SENDTO`) to launch WhatsApp. The intent must pass a pre-filled text payload containing the specific product ID and inquiry details.
*   **Architecture & Language:** Recommended to use Kotlin with Jetpack Compose or XML for UI, following MVVM architecture for maintainability.

## 7. UI/UX Guidelines
*   **Design Language:** Premium, minimalist, and clean. The UI should mimic a high-end physical art gallery.
*   **Color Palette:** Neutral backgrounds (whites, grays, or deep blacks) to make the sculpture images stand out.
*   **Typography:** Elegant, modern, and readable fonts.

## 8. Impact Goals
*   **Artisanal Empowerment:** Providing rural master craftsmen with a global platform.
*   **Export Potential:** Boosting "Make in India" initiatives for high-value traditional crafts.
*   **Heritage Preservation:** Digitally documenting and archiving rare carving techniques for future generations.

## 9. Success Criteria
*   **Performance:** The application successfully renders at least 20 high-resolution images in a gallery view without scrolling lag or OOM (Out of Memory) errors.
*   **Functionality:** The WhatsApp "Inquiry" button consistently launches the app with the correct Product ID embedded in the draft message.
*   **Design Quality:** The user interface achieves a premium, minimalist art gallery aesthetic.
