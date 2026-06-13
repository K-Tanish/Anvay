# Business Context

## One Sentence Summary
Anvay is a mobile-first personal memory app that lets general consumers save anything — text, images, audio, links, screenshots — and retrieve it instantly through natural language, replacing the fragmented set of apps people currently use to remember their lives.

## Product or Service
Anvay is a unified personal memory app for iOS and Android. The core experience has two halves:

**Capture:** A low-friction interface that accepts any content type — text notes, images, audio, screenshots, links. Adding a memory takes under 5 seconds. The system automatically categorizes and enriches each entry with context (topic, entities, time) at save-time, so the user never manually organizes anything.

**Retrieval:** Entirely through natural language queries. The user asks a conversational question; Anvay uses cross-modal semantic/vector search to surface the right memory across all content types simultaneously — no folder navigation, no manual browsing. The retrieval experience is the product's primary differentiator and the main wow-moment for new users.

Use cases: meeting notes, reminders, ideas, shopping references, food and travel memories, to-do lists, wishlists, contact info, birthdays, and more.

**Current state:** MVP in progress — core capture and retrieval are being built.

**Technical moat:** Semantic vector search across all content types simultaneously. Unlike native OS search (Spotlight, Google) which is siloed by app, and unlike single-purpose note apps, Anvay maintains one unified embedding space across text, images, audio transcriptions, and links — enabling one query to surface memories regardless of how or when they were saved.

## ICP

**Primary:** General consumers aged 18–40 who currently spread personal memory across 4–6 apps (Notes, WhatsApp saved messages, Reminders, Photos, voice memos, etc.) and experience friction when trying to find things later. Smartphone-native. Not productivity-obsessed — just people who have lost a restaurant recommendation, forgotten a thought, or couldn't locate a screenshot saved months ago.

**Secondary (to validate):** Light power users who have tried structured tools (Notion, Obsidian) but found them too heavy for casual personal memory. This segment may have higher willingness to pay but is smaller in India.

**Geography:** India first — deliberate beachhead. Consumer SaaS in India is price-sensitive; freemium and pricing must be calibrated accordingly. Expansion to global English-speaking markets follows demonstrated traction.

## Mission
To give every person a reliable, effortless memory — so nothing worth keeping is ever lost.

## Business Classification
- Company Type: B2C SaaS
- Industry: Productivity / Personal Knowledge Management
- User Type: General Consumer (mobile, India-first)

## Company Values
- **Retrieval over organization:** the user should never have to think about where something is stored
- **Radical simplicity:** adding a memory should take under 5 seconds
- **Privacy by default:** personal memories are deeply sensitive; trust must be earned and maintained
- **Honest about limitations:** do not surface a wrong memory confidently

## Go-To-Market Strategy

**Wedge:** Natural language retrieval demonstrably better than anything on the platform. The first wow-moment is asking Anvay for something and getting it back instantly.

**Launch channel:** Organic mobile (App Store / Play Store) seeded by word-of-mouth from a tight early-user community. Target communities where personal knowledge management is already discussed: Reddit (r/PKMS, r/productivity), Twitter/X, and Indian tech communities (given founder context).

**Activation loop:**
1. User saves a few memories during onboarding
2. Hits a moment of retrieval — searches for something and gets it back fast
3. Converts from free habit to paid before the 7-day trial on compute-heavy features expires

**Expansion:** Once retrieval quality is proven, broaden the capture surface — browser extension for desktop link-saving, share-sheet integrations (save directly from WhatsApp, Safari, etc.).

## Business Model

**Freemium SaaS on mobile.**

- **Free tier:** Core capture and basic retrieval; unlimited text-based saves. Compute-heavy features (AI semantic search across all content types, audio transcription, image understanding) available free for the first 7 days.
- **Paid tier (post-trial):** Unlimited AI queries, full cross-modal search, audio transcription, image understanding, priority retrieval speed.
- **Pricing (TBD — needs experimentation):** ₹199–₹299/month or ~$2.99–$4.99/month given Indian consumer price sensitivity.

**Open risk on conversion mechanic:** 7 days may be too short for users to build a retrieval habit and experience the paywall at the right moment. Recommend tracking days-to-first-meaningful-retrieval in MVP data before finalizing the trial window.

