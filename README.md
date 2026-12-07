# Belmontiere - Horological Discovery & P2P Listing Platform

Belmontiere is a data-driven backend ecosystem designed specifically for watch enthusiasts. It is strictly not an e-commerce platform. Instead, it serves as a sophisticated discovery engine and peer-to-peer bulletin board where collectors can list timepieces, compare market data, and find high-spec alternatives without on-platform transaction intermediaries.

## Product Vision & Features
* **Community-Driven Listings (Zero-Intermediary):** A platform for watch passionates to showcase and list their collections, facilitating direct enthusiast-to-enthusiast connections.
* **Homage & Alternative Mapping:** An algorithmic approach to link luxury tier watches with their accessible, high-spec alternatives (e.g., matching specific design languages with reliable Seiko, Lorus, or Orient Star JDM counterparts).
* **Deep Specification Filtering:** Exceptional filtering capabilities targeting niche horological metrics, allowing users to query by mechanical caliber types, 316L stainless steel cases, sapphire crystal variants, and specific domestic market editions.
* **Personalized Recommendation Engine:** Intelligent user profiling to suggest timepieces tailored to individual collector preferences.
* **Automated Market Price Aggregation:** Price tracking and detailed market comparisons powered by a dedicated Python web scraping microservice.

## Core Architecture & Security (Foundation)
The system is built on a highly secure, scalable, and enterprise-grade backend infrastructure:
* **Stack:** Java 21, Spring Boot 4.1.0, PostgreSQL, Spring Data JPA.
* **Stateless JWT Authentication:** Implemented a dual-token system using Spring Security 7 and JJWT (0.12.5). Access Tokens manage active sessions, while long-lived Refresh Tokens are strictly embedded in `HttpOnly`, `SameSite=Strict` cookies to proactively mitigate XSS and CSRF vulnerabilities.
* **Clean Architecture:** Strict separation of concerns utilizing the DTO pattern to isolate domain entities from the presentation layer.
* **Centralized Error Handling:** Integrated a `@RestControllerAdvice` global exception handler for consistent, frontend-friendly validation responses without leaking internal stack traces.

## Current Status (Work in Progress)
The enterprise-grade security protocol, stateless authentication layer, and core architectural patterns are fully implemented and operational. 

**Active Development Phase:**
* Constructing the Python-based web scraping motor for automated market data collection.
* Integrating Cloudinary for optimized, scalable media and dial image storage.
* Modeling the alternative-mapping logic for the recommendation engine.
