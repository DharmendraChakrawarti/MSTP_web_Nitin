package com.maatrshri.backend.seed;

import com.maatrshri.backend.entity.*;
import com.maatrshri.backend.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final AdminRepository adminRepo;
    private final ServiceRepository serviceRepo;
    private final PortfolioRepository portfolioRepo;
    private final CareerRepository careerRepo;
    private final TestimonialRepository testimonialRepo;
    private final TeamMemberRepository teamMemberRepo;
    private final SiteSettingsRepository siteSettingsRepo;
    private final ContactRepository contactRepo;
    private final ApplicationRepository applicationRepo;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed-data:false}")
    private boolean seedData;

    @Value("${app.admin.email:admin@maatrshrigroup.in}")
    private String adminEmail;

    @Value("${app.admin.password:admin123}")
    private String adminPassword;

    public DataInitializer(AdminRepository adminRepo, ServiceRepository serviceRepo,
                           PortfolioRepository portfolioRepo, CareerRepository careerRepo,
                           TestimonialRepository testimonialRepo, TeamMemberRepository teamMemberRepo,
                           SiteSettingsRepository siteSettingsRepo, ContactRepository contactRepo,
                           ApplicationRepository applicationRepo, PasswordEncoder passwordEncoder) {
        this.adminRepo = adminRepo;
        this.serviceRepo = serviceRepo;
        this.portfolioRepo = portfolioRepo;
        this.careerRepo = careerRepo;
        this.testimonialRepo = testimonialRepo;
        this.teamMemberRepo = teamMemberRepo;
        this.siteSettingsRepo = siteSettingsRepo;
        this.contactRepo = contactRepo;
        this.applicationRepo = applicationRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!seedData) {
            log.info("Seed data disabled (app.seed-data=false)");
            return;
        }
        log.info("Seeding database...");
        seedAdmin();
        seedServices();
        seedPortfolios();
        seedCareers();
        seedTestimonials();
        seedTeam();
        seedSiteSettings();
        seedContacts();
        seedApplications();
        log.info("Database seeding complete ✅");
    }

    private void seedAdmin() {
        if (adminRepo.count() == 0) {
            adminRepo.save(Admin.builder()
                    .email(adminEmail)
                    .password(passwordEncoder.encode(adminPassword))
                    .build());
            log.info("✅ Default Admin created: {}", adminEmail);
        }
    }

    private void seedServices() {
        List<ServiceEntity> services = List.of(
            // FOUNDATION
            buildService("it-services", "IT Services",
                "We provide comprehensive IT services to help businesses optimize their technology infrastructure, ensuring seamless operations, security, and scalability in the digital age.",
                List.of(
                    Map.of("title", "IT Consulting", "desc", "Strategic guidance to align technology with business goals."),
                    Map.of("title", "Cloud Solutions", "desc", "Secure and scalable cloud migration and management."),
                    Map.of("title", "Cybersecurity", "desc", "Advanced protection against digital threats and data breaches."),
                    Map.of("title", "Network Infrastructure", "desc", "Reliable and high-performance network setup.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Cloud Computing", "Docker", "Kubernetes", "Linux", "AWS", "Cybersecurity")),
            buildService("salesforce-services", "Salesforce Services",
                "Our Salesforce experts help you maximize your CRM investment through custom development, integration, and strategic consulting to drive sales and customer engagement.",
                List.of(
                    Map.of("title", "Sales & Service Cloud", "desc", "Customized CRM workflows for sales and support teams."),
                    Map.of("title", "Apex & Lightning Components", "desc", "Tailored backend logic and modern UI components."),
                    Map.of("title", "Integration & Automation", "desc", "Connect Salesforce with ERP, marketing, and database tools."),
                    Map.of("title", "Consulting & Training", "desc", "Maximize team adoption and ROI with expert guidance.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Salesforce", "Apex", "Lightning", "SOQL", "Sales Cloud")),
            buildService("web-development", "Web Development",
                "We build fast, responsive, and highly scalable web applications tailored to your specific business requirements with modern frontend and backend architectures.",
                List.of(
                    Map.of("title", "Full Stack Web Apps", "desc", "Custom web solutions engineered for speed and reliability."),
                    Map.of("title", "Responsive UI/UX", "desc", "Pixel-perfect mobile and desktop user interfaces."),
                    Map.of("title", "Progressive Web Apps (PWA)", "desc", "App-like web experiences with offline capabilities."),
                    Map.of("title", "API Integration", "desc", "Seamless connection with third-party APIs and microservices.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("React", "NextJS", "NodeJS", "TypeScript", "MongoDB")),
            buildService("mobile-app", "Mobile App Development",
                "Create engaging native and cross-platform mobile experiences for iOS and Android that delight users and drive long-term business growth.",
                List.of(
                    Map.of("title", "iOS & Android Native Apps", "desc", "High-performance native apps built with Swift and Kotlin."),
                    Map.of("title", "Cross-Platform Frameworks", "desc", "Single codebase solutions powered by React Native & Flutter."),
                    Map.of("title", "Intuitive Mobile UI", "desc", "User-centric designs built for high retention and engagement."),
                    Map.of("title", "Push Sync & Offline Support", "desc", "Reliable offline storage and real-time push notifications.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("React Native", "Flutter", "Swift", "Kotlin", "iOS / Android")),
            buildService("digital-marketing", "Digital Marketing Services",
                "Data-driven marketing strategies to increase your online visibility, drive targeted traffic, and convert qualified leads into loyal customers.",
                List.of(
                    Map.of("title", "Search Engine Optimization (SEO)", "desc", "Boost organic search rankings and domain authority."),
                    Map.of("title", "Pay-Per-Click (PPC) Ads", "desc", "High ROI ad campaigns across Google and social platforms."),
                    Map.of("title", "Social Media Strategy", "desc", "Engaging content campaigns tailored for your target audience."),
                    Map.of("title", "Conversion Rate Optimization", "desc", "Turn web visitors into paying customers with analytics.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("SEO", "Google Ads", "Meta Ads", "Semrush", "Analytics")),
            buildService("software-development", "Software Development",
                "Custom enterprise software engineering solutions tailored to automate your unique business processes and solve complex technical challenges.",
                List.of(
                    Map.of("title", "Custom Enterprise Software", "desc", "Tailor-made software built around your exact workflows."),
                    Map.of("title", "Microservices Architecture", "desc", "Decoupled, high-availability cloud-native services."),
                    Map.of("title", "Legacy Refactoring", "desc", "Modernize legacy codebases into modern tech stacks."),
                    Map.of("title", "API & Database Integration", "desc", "Unify internal software tools into a single platform.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Java", "Python", "NodeJS", "Docker", "PostgreSQL")),
            // INNOVATION
            buildService("ai-services", "Artificial Intelligence",
                "Leverage the power of AI, Machine Learning, and LLMs to automate repetitive tasks, personalize customer experiences, and unlock new operational capabilities.",
                List.of(
                    Map.of("title", "Custom AI & ML Models", "desc", "Train algorithms on proprietary business datasets."),
                    Map.of("title", "Generative AI & Chatbots", "desc", "Smart conversational assistants powered by OpenAI and LLMs."),
                    Map.of("title", "Predictive Analytics", "desc", "Forecast sales trends, user behavior, and market shifts."),
                    Map.of("title", "Natural Language Processing (NLP)", "desc", "Automate document parsing and sentiment analysis.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("OpenAI", "TensorFlow", "PyTorch", "Python", "LangChain")),
            buildService("iot", "Internet Of Things",
                "Connect, monitor, and manage smart hardware devices to collect real-time data, automate industrial workflows, and build connected ecosystems.",
                List.of(
                    Map.of("title", "Smart Hardware Integration", "desc", "Connect sensors, microcontrollers, and edge hardware."),
                    Map.of("title", "Real-Time Telemetry", "desc", "Monitor sensor data streams on live interactive dashboards."),
                    Map.of("title", "IoT Cloud Architecture", "desc", "Scalable cloud backends powered by AWS IoT and MQTT."),
                    Map.of("title", "Edge Computing", "desc", "Process device data locally for zero latency decisions.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("MQTT", "C++", "AWS IoT", "Raspberry Pi", "Arduino")),
            buildService("database-design", "Database Design",
                "Architecting robust, scalable, high-availability relational and NoSQL databases engineered for lightning-fast queries and zero downtime.",
                List.of(
                    Map.of("title", "Relational & NoSQL Architecture", "desc", "Custom schema modeling for SQL and MongoDB databases."),
                    Map.of("title", "High Availability & Replication", "desc", "Master-replica clustering for 99.99% uptime."),
                    Map.of("title", "Indexing & Performance Tuning", "desc", "Optimize slow queries to execute in milliseconds."),
                    Map.of("title", "Data Migration & Security", "desc", "Seamlessly migrate legacy data with zero data loss.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("PostgreSQL", "MongoDB", "MySQL", "Redis", "SQL")),
            buildService("data-analytics", "Data Analytics",
                "Transform raw organizational data into actionable business intelligence dashboards to drive informed strategic decision-making.",
                List.of(
                    Map.of("title", "Business Intelligence Dashboards", "desc", "Interactive visual reports built in Tableau & Power BI."),
                    Map.of("title", "Real-Time Data Pipelines", "desc", "ETL processing to consolidate multi-source company data."),
                    Map.of("title", "Statistical Modeling", "desc", "Discover hidden operational bottlenecks and growth insights."),
                    Map.of("title", "Automated Executive Reports", "desc", "Scheduled metrics delivered automatically to stakeholders.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Tableau", "PowerBI", "Python", "Pandas", "SQL")),
            buildService("industrial-automation", "Industrial Automation",
                "Streamline manufacturing and industrial processes with advanced SCADA, PLC programming, and smart industrial robotics automation.",
                List.of(
                    Map.of("title", "PLC & HMI Programming", "desc", "Custom controller logic for industrial machinery."),
                    Map.of("title", "SCADA System Design", "desc", "Centralized plant monitoring and control interfaces."),
                    Map.of("title", "Robotic Automation", "desc", "Automate repetitive manufacturing assembly lines."),
                    Map.of("title", "Factory Line Telemetry", "desc", "Track machine health and prevent unplanned downtime.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("SCADA", "PLC", "Robotics", "Industrial IoT", "Modbus")),
            buildService("software-testing", "Software Testing",
                "Rigorous manual and automated QA testing to ensure your software applications are bug-free, secure, and perform flawlessly under heavy load.",
                List.of(
                    Map.of("title", "Automated E2E Testing", "desc", "Regression test suites powered by Cypress & Selenium."),
                    Map.of("title", "Performance & Load Testing", "desc", "Simulate high traffic loads to test server boundaries."),
                    Map.of("title", "Security Vulnerability Audits", "desc", "Penetration testing to eliminate security gaps."),
                    Map.of("title", "API & Unit Testing", "desc", "Ensure 100% backend API contract validity.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Selenium", "Jest", "Cypress", "Postman", "JUnit")),
            // ENTERPRISE
            buildService("staffing", "Staffing & Payroll",
                "Comprehensive IT workforce staffing, talent acquisition, and automated payroll processing solutions for scaling enterprises.",
                List.of(
                    Map.of("title", "Technical Talent Acquisition", "desc", "Source top-tier developers, engineers, and designers."),
                    Map.of("title", "Dedicated IT Staff Augmentation", "desc", "Scale your engineering team rapidly with pre-vetted devs."),
                    Map.of("title", "End-to-End Payroll Management", "desc", "Automated salary calculations, tax filing, and direct deposits."),
                    Map.of("title", "HR Compliance & Auditing", "desc", "Stay compliant with local labor laws and tax regulations.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("HRMS", "Payroll Systems", "Talent Analytics")),
            buildService("payment-gateway", "Payment Gateway Service",
                "Secure, PCI-compliant multi-currency payment integration solutions allowing your platforms to accept global credit cards, UPI, and digital wallets.",
                List.of(
                    Map.of("title", "Multi-Currency Checkout", "desc", "Accept international payments seamlessly."),
                    Map.of("title", "Recurring Subscription Billing", "desc", "Automated SaaS billing cycles and dunning management."),
                    Map.of("title", "PCI-DSS Compliant Security", "desc", "Bank-grade tokenization for card numbers."),
                    Map.of("title", "Fraud Detection & Webhooks", "desc", "Instant transaction webhooks and automated fraud shielding.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Stripe", "PayPal", "Razorpay", "PCI-DSS", "Webhooks")),
            buildService("cloud-hosting", "Cloud & Hosting Service",
                "High-performance cloud server architecture, automated DevOps pipelines, and managed hosting for maximum uptime and ultra-low latency.",
                List.of(
                    Map.of("title", "Cloud Migration (AWS/GCP/Azure)", "desc", "Seamlessly shift infrastructure to the cloud."),
                    Map.of("title", "Kubernetes Container Orchestration", "desc", "Auto-scaling container clusters for peak traffic."),
                    Map.of("title", "Managed Server Infrastructure", "desc", "24/7 server monitoring, backups, and OS patching."),
                    Map.of("title", "DDoS Shield & CDN Setup", "desc", "Global content delivery network for fast load times.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("AWS", "Azure", "GCP", "Docker", "Kubernetes", "Nginx")),
            buildService("shopify-wordpress", "Shopify & Wordpress Development",
                "Custom e-commerce storefronts and content management websites engineered for maximum conversion rates, SEO, and fast page speeds.",
                List.of(
                    Map.of("title", "Custom Shopify Store Development", "desc", "Tailored Shopify Liquid themes and custom app extensions."),
                    Map.of("title", "WordPress CMS Architecture", "desc", "Custom Gutenberg blocks and high-speed WP setups."),
                    Map.of("title", "WooCommerce Integration", "desc", "Scalable e-commerce capabilities on WordPress."),
                    Map.of("title", "Speed & SEO Optimization", "desc", "Achieve 90+ Google Lighthouse scores.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Shopify", "WordPress", "WooCommerce", "PHP", "Liquid")),
            buildService("oracle", "Oracle Development & Consulting",
                "Enterprise Oracle database development, PL/SQL optimization, Oracle ERP Cloud consulting, and seamless database migrations.",
                List.of(
                    Map.of("title", "Oracle ERP Cloud Implementation", "desc", "Streamline enterprise financial and operational workflows."),
                    Map.of("title", "Advanced PL/SQL Engineering", "desc", "Write high-performance stored procedures and triggers."),
                    Map.of("title", "Database Performance Tuning", "desc", "Optimize heavy enterprise Oracle query execution."),
                    Map.of("title", "Data Warehouse Integration", "desc", "Consolidate enterprise data into Oracle Autonomous DB.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Oracle DB", "PL/SQL", "Oracle ERP Cloud", "Apex")),
            // WEB3 SERVICES
            buildService("ico", "ICO Development",
                "Launch successful Initial Coin Offerings with audited smart contracts, investor tokenomics, and fundraising launchpad portals.",
                List.of(
                    Map.of("title", "Tokenomics Strategy", "desc", "Design balanced token distribution and vesting schedules."),
                    Map.of("title", "Audited ICO Smart Contracts", "desc", "Bug-free crowdsale contracts on Ethereum & BNB Chain."),
                    Map.of("title", "Investor Launchpad Portal", "desc", "Web3 dashboard for purchasing tokens during public/private sales."),
                    Map.of("title", "KYC/AML Integration", "desc", "Automate investor identity verification.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Solidity", "Ethereum", "ERC20", "Web3.js", "Smart Contracts")),
            buildService("token", "Token Development",
                "Create secure custom utility, governance, NFT, or deflationary tokens across Ethereum, BNB Chain, Polygon, and Solana networks.",
                List.of(
                    Map.of("title", "ERC-20 & BEP-20 Standard Tokens", "desc", "Create custom crypto tokens for utility or governance."),
                    Map.of("title", "NFT Smart Contracts (ERC-721 / 1155)", "desc", "Build mintable, tradeable digital asset collections."),
                    Map.of("title", "Token Burn & Staking Mechanics", "desc", "Custom smart contract reward and staking pools."),
                    Map.of("title", "Smart Contract Auditing", "desc", "Full security audit against reentrancy and vulnerabilities.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Solidity", "BEP20", "ERC20", "OpenZeppelin", "Hardhat")),
            buildService("web3", "Web3 Development",
                "Build next-generation decentralized ecosystems, Web3 protocols, and dApps powered by blockchain technology.",
                List.of(
                    Map.of("title", "Decentralized Architecture", "desc", "Architect tamper-proof Web3 protocols."),
                    Map.of("title", "Smart Contract Engineering", "desc", "Write and deploy verified EVM smart contracts."),
                    Map.of("title", "Web3 Wallet Connectivity", "desc", "Integrate Metamask, WalletConnect, and Coinbase Wallet."),
                    Map.of("title", "IPFS Storage Integration", "desc", "Decentralized file hosting for NFTs and dApp assets.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Web3.js", "Ethers.js", "Solidity", "IPFS", "Metamask API")),
            buildService("dapp", "DApp Development",
                "End-to-end decentralized application development featuring intuitive Web3 interfaces, smart contract backends, and IPFS storage.",
                List.of(
                    Map.of("title", "Full-Stack Web3 DApp Building", "desc", "Responsive React frontend connected to Web3 smart contracts."),
                    Map.of("title", "Decentralized Storage", "desc", "Store metadata and files on IPFS & Arweave."),
                    Map.of("title", "Multi-Wallet Integration", "desc", "Seamlessly support browser extensions & mobile wallets."),
                    Map.of("title", "Gas Optimization", "desc", "Write gas-efficient Solidity code to reduce transaction fees.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("React", "Solidity", "Ethers.js", "IPFS", "Hardhat")),
            buildService("wallet", "Wallet Development",
                "Non-custodial and custodial crypto wallet solutions featuring multi-chain token support, biometric security, and seamless Web3 dApp browsing.",
                List.of(
                    Map.of("title", "Multi-Chain Crypto Support", "desc", "Store Bitcoin, Ethereum, Solana, and custom tokens."),
                    Map.of("title", "Seed Phrase & Biometric Security", "desc", "BIP-39 mnemonic seed generation with biometrics."),
                    Map.of("title", "In-App Token Swaps", "desc", "Trade crypto directly within the wallet UI."),
                    Map.of("title", "dApp Browser Integration", "desc", "Connect to Web3 protocols directly via WalletConnect.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("BIP-39", "Cryptography", "Ethers.js", "React Native", "Solidity")),
            buildService("exchange", "Exchange Development",
                "High-frequency cryptocurrency exchange platforms featuring institutional-grade security, ultra-fast order matching, and liquidity integration.",
                List.of(
                    Map.of("title", "Ultra-Fast Order Engine", "desc", "Execute millions of trade orders per second with zero latency."),
                    Map.of("title", "Spot & Margin Trading", "desc", "Advanced candlestick charts and order book interfaces."),
                    Map.of("title", "Liquidity Provider Integration", "desc", "Connect to external crypto liquidity pools."),
                    Map.of("title", "Bank-Grade Cold/Hot Wallet Storage", "desc", "Multi-signature wallet security for user funds.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Order Engine", "WebSocket", "Solidity", "PostgreSQL", "Redis")),
            buildService("mlm", "MLM Software Development",
                "Decentralized, smart contract-driven Multi-Level Marketing software ensuring automated matrix payouts, transparency, and unalterable trust.",
                List.of(
                    Map.of("title", "Smart Contract Matrix Payouts", "desc", "Automate commission distributions directly on-chain."),
                    Map.of("title", "Un-alterable Compensation Plan", "desc", "Transparent referral tracking stored on the blockchain."),
                    Map.of("title", "Multi-Tier Genealogy Tree", "desc", "Visualize downlines and team earnings in real-time."),
                    Map.of("title", "Instant Crypto Withdrawals", "desc", "Automated instant wallet deposits for members.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("Smart Contracts", "DeFi Protocols", "Solidity", "Web3.js")),
            buildService("dex", "Dex Platform",
                "Decentralized exchange (DEX) platforms featuring Automated Market Maker (AMM) protocols, yield farming, and peer-to-peer liquidity pools.",
                List.of(
                    Map.of("title", "AMM Swap Protocol", "desc", "Trade tokens peer-to-peer without central intermediaries."),
                    Map.of("title", "Liquidity Pools & Yield Farming", "desc", "Allow users to stake token pairs and earn LP fees."),
                    Map.of("title", "Custom DEX Aggregator", "desc", "Route trades across multiple DEXs for optimal pricing."),
                    Map.of("title", "Slippage & Price Impact Protection", "desc", "Safeguard users against MEV bots and front-running.")
                ),
                List.of("Consultation", "Planning", "Development", "Testing", "Deployment", "Support"),
                List.of("AMM Protocols", "Liquidity Pools", "Solidity", "Uniswap Protocol", "Ethers.js"))
        );

        for (ServiceEntity svc : services) {
            if (!serviceRepo.existsByServiceId(svc.getServiceId())) {
                serviceRepo.save(svc);
            } else {
                // Update existing
                serviceRepo.findByServiceId(svc.getServiceId()).ifPresent(existing -> {
                    existing.setTechnologies(svc.getTechnologies());
                    existing.setFeatures(svc.getFeatures());
                    existing.setDescription(svc.getDescription());
                    serviceRepo.save(existing);
                });
            }
        }
        log.info("✅ All 25 Services seeded/updated");
    }

    private ServiceEntity buildService(String serviceId, String title, String description,
                                       List<Map<String, String>> features, List<String> processStepTitles,
                                       List<String> technologies) {
        List<Map<String, String>> processSteps = processStepTitles.stream()
                .map(s -> Map.of("title", s))
                .toList();

        return ServiceEntity.builder()
                .serviceId(serviceId)
                .title(title)
                .description(description)
                .icon("")
                .features(features)
                .processSteps(processSteps)
                .technologies(technologies)
                .build();
    }

    private void seedPortfolios() {
        if (portfolioRepo.count() > 0) return;

        portfolioRepo.saveAll(List.of(
            Portfolio.builder()
                .portfolioId("ekatr").title("Ekatr - Event Platform").image("")
                .caseStudyTitle("Case Study - Ekatr")
                .description("Ekatr by White Circle Group is a creative event solution focused on bringing people together through meaningful experiences. Inspired by the idea of 'togetherness,' the platform is designed to deliver seamless and memorable events.")
                .challengeDescription("Users struggled with cluttered interfaces, poor navigation, and complex booking processes on existing event platforms. The challenge was to create a clean, intuitive platform.")
                .challenges(List.of(Map.of("title","Cluttered Interfaces"), Map.of("title","Complex Process"), Map.of("title","Poor Discoverability"), Map.of("title","Low Engagement")))
                .tools(List.of(Map.of("name","Figma"), Map.of("name","React"), Map.of("name","Node.js"), Map.of("name","MongoDB")))
                .testimonial(Map.of("text","I am extremely satisfied with the delivery of Ekatr. The platform turned out exactly as envisioned.", "author","Rahul Sharma", "role","Ekatr Client"))
                .build(),
            Portfolio.builder()
                .portfolioId("consta").title("Consta - AI Solution").image("")
                .caseStudyTitle("Case Study: Consta - AI Solution")
                .description("Consta by White Circle Group is an AI-powered platform designed to simplify complex technological challenges. It enables businesses to leverage advanced AI models.")
                .challengeDescription("Businesses struggled to integrate AI into their workflows due to complex interfaces and lack of technical clarity. The challenge was to design an intuitive interface.")
                .challenges(List.of(Map.of("title","Cluttered Interfaces"), Map.of("title","Complex Process")))
                .tools(List.of(Map.of("name","Figma"), Map.of("name","React"), Map.of("name","Node.js")))
                .testimonial(Map.of("text","Consta has made a recognized difference for our team. The platform is clean, powerful, and easy to use.", "author","Sumit Sharma", "role","Consta Client"))
                .build(),
            Portfolio.builder()
                .portfolioId("samraat-logs").title("Samraat Logs - Logistics Platform").image("")
                .caseStudyTitle("Case Study: Samraat Logs")
                .description("Samraat Logs is a logistics platform developed to streamline supply chain operations with real-time tracking.")
                .challengeDescription("Users faced difficulty tracking shipments due to outdated systems. The challenge was to create a modern platform with real-time tracking.")
                .challenges(List.of(Map.of("title","Cluttered Interfaces"), Map.of("title","Complex Process")))
                .tools(List.of(Map.of("name","Figma"), Map.of("name","React")))
                .testimonial(Map.of("text","Samraat logs has completely transformed our logistics process.", "author","Mohit Sharma", "role","Samraat Logs Client"))
                .build(),
            Portfolio.builder()
                .portfolioId("aquaplus").title("AquaPlus - Water Brand Website").image("")
                .caseStudyTitle("Case Study: AquaPlus")
                .description("AquaPlus is a modern brand website designed to showcase premium water products.")
                .challengeDescription("The existing website lacked strong visual appeal and failed to communicate product value effectively.")
                .challenges(List.of(Map.of("title","Cluttered Interfaces")))
                .tools(List.of(Map.of("name","Figma"), Map.of("name","React")))
                .testimonial(Map.of("text","AquaPlus now perfectly reflects our brand identity.", "author","Rohit Sharma", "role","AquaPlus Client"))
                .build()
        ));
        log.info("✅ Initial Portfolio seeded");
    }

    private void seedCareers() {
        if (careerRepo.count() > 0) return;

        careerRepo.saveAll(List.of(
            Career.builder()
                .jobId("100").title("Software developer (SDE-1)").department("Product and Platform Engineering")
                .type("Full-time").experience("0-2 years").location("Bhopal, India").date("30/06/2026")
                .description("Extensive experience in Java programming, demonstrating advanced proficiency in developing scalable applications. You will be responsible for building robust backend systems and integrating with microservices.")
                .primarySkills("Java Backend, Java, Python").secondarySkills("Java + spring boot + Microservices, SQL")
                .overview("JD Focus: Strong CS fundamentals, coding, and data structures skills.")
                .eligibility("Candidates must have a CGPA of 7.5 and above.")
                .build(),
            Career.builder()
                .jobId("101").title("Software Engineer Intern").department("Engineering")
                .type("Internship").experience("0 years").location("Raipur, India").date("25/06/2026")
                .description("Looking for a passionate intern to help build scalable user interfaces and backend systems.")
                .primarySkills("JavaScript, React, Node.js").secondarySkills("HTML, CSS, Git")
                .overview("JD Focus: Fast learner with a solid foundation in computer science and web development.")
                .eligibility("Currently pursuing or recently graduated with a Bachelor's degree.")
                .build(),
            Career.builder()
                .jobId("102").title("Frontend developer").department("UI/UX Engineering")
                .type("Full-time").experience("1-4 years").location("Bhopal, India").date("20/06/2026")
                .description("Join our frontend team to build robust UI interfaces serving millions of users.")
                .primarySkills("React, Next.js, TypeScript").secondarySkills("Tailwind CSS, Redux")
                .overview("JD Focus: Deep understanding of React ecosystem.")
                .eligibility("B.Tech/BE in CS/IT. Strong problem-solving skills.")
                .build()
        ));
        log.info("✅ Initial Careers seeded");
    }

    private void seedTestimonials() {
        if (testimonialRepo.count() > 0) return;

        testimonialRepo.saveAll(List.of(
            Testimonial.builder()
                .author("Ashish Maurya").role("Event Organizer")
                .content("The website exceeded my expectations. Loved the minimal and clean look. Done within the deadline and communication was excellent. Highly recommended.")
                .rating(5).avatar("")
                .build(),
            Testimonial.builder()
                .author("Sanjay").role("Public Speaker")
                .content("Outstanding job by the team ! Everything was smooth and well-coordinated. Truly a memorable experience.")
                .rating(4).avatar("")
                .build()
        ));
        log.info("✅ Initial Testimonials seeded");
    }

    private void seedTeam() {
        if (teamMemberRepo.count() > 0) return;

        teamMemberRepo.saveAll(List.of(
            TeamMember.builder().name("Nitin Kumar Tiwari").role("Founder").image("").build(),
            TeamMember.builder().name("Nikhil Raj Soni").role("Managing Director").image("").build(),
            TeamMember.builder().name("Dharmendra Chakrawarti").role("Head Designer").image("").build(),
            TeamMember.builder().name("Om Hardaha").role("Website Designer").image("").build(),
            TeamMember.builder().name("Saurabh Namdev").role("Technical Relationship Manager").image("").build()
        ));
        log.info("✅ Initial Leadership Team seeded");
    }

    private void seedSiteSettings() {
        if (siteSettingsRepo.count() > 0) return;

        siteSettingsRepo.save(SiteSettings.builder()
            .contactEmail("hr@maatrshrigroup.in")
            .contactPhone("+91 78987 69872")
            .contactAddress("Headquarter: Swastik Galaxy A Block, 1st Floor, Near Indra Square, Shahdol, MP")
            .socialLinks(Map.of(
                "instagram", "https://www.instagram.com/_whitecirclegroup?igsh=dWljbTVoMnFlcXRq",
                "linkedin", "https://www.linkedin.com/company/whitecircle-group/",
                "whatsapp", "https://wa.me/message/4BLHTNLKXWDKG1"
            ))
            .aboutUsText("At MAATRSHRI, we are more than just a technology provider; we are architects of the digital future. We have partnered with global enterprises to solve complex business challenges through cutting-edge IT solutions, strategic consulting, and robust engineering.")
            .privacyPolicy("At MAATRSHRI Group, we take your privacy seriously. This Privacy Policy describes how your personal information is collected, used, and shared when you visit or make a purchase from our website.")
            .build());
        log.info("✅ Initial Site Settings seeded");
    }

    private void seedContacts() {
        if (contactRepo.count() > 0) return;

        contactRepo.saveAll(List.of(
            Contact.builder()
                .name("Rahul Sharma").email("rahul.sharma@gmail.com")
                .subject("Web Development Inquiry")
                .message("Hello MAATRSHRI team, we are looking for a full stack web development agency for our e-commerce platform.")
                .build(),
            Contact.builder()
                .name("Priya Verma").email("priya.verma@techsolutions.com")
                .subject("AI & Cloud Consulting")
                .message("Hi, I would like to schedule a consultation regarding DevOps and Cloud hosting options for our enterprise app.")
                .build()
        ));
        log.info("✅ Initial Contact Inquiries seeded");
    }

    private void seedApplications() {
        if (applicationRepo.count() > 0) return;

        applicationRepo.saveAll(List.of(
            Application.builder()
                .jobTitle("Software developer (SDE-1)").jobId("100")
                .firstName("Amit").lastName("Patel").email("amit.patel@example.com")
                .countryCode("+91").phone("9876543210").country("India").city("Bhopal")
                .resumeName("Amit_Patel_Resume.pdf")
                .coverLetter("I am a passionate software engineer with 1.5 years experience in Java, Spring Boot, and React. Looking forward to joining MAATRSHRI Group!")
                .githubUrl("https://github.com/amitpatel").linkedinUrl("https://linkedin.com/in/amitpatel")
                .build(),
            Application.builder()
                .jobTitle("Frontend developer").jobId("102")
                .firstName("Neha").lastName("Singh").email("neha.singh@example.com")
                .countryCode("+91").phone("8765432109").country("India").city("Indore")
                .resumeName("Neha_Singh_Frontend.pdf")
                .coverLetter("Experienced frontend developer proficient in React, Next.js, and CSS design systems. Excited to apply for the Frontend Developer role.")
                .githubUrl("https://github.com/nehasingh").linkedinUrl("https://linkedin.com/in/nehasingh")
                .build()
        ));
        log.info("✅ Initial Job Applications seeded");
    }
}
