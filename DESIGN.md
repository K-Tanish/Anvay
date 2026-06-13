---
brand:
  name: Anvay
  tagline: Unified Personal Memory
  promise: Effortless recall, perfectly retained.
  locked_brand_kit: brand-kit-v2.png
  theme: custom
  product_surfaces: [mobile_ios, mobile_android, marketing_web, docs, slides, email]
  personality: [calm, editorial, warm, considered, quietly_premium]
color:
  base:
    warm_ivory: "#EBEBEB"
    deep_maroon: "#220C10"
    muted_terracotta_gold: "#C3966F"
    deep_teal: "#16363B"
    bright_teal: "#017D8D"
    sage: "#A6B5AD"
    ink_soft: "#3A2A2D"      # inferred, softened maroon for body text on ivory
    grid_line: "#220C1014"   # inferred, ~8% maroon for faded background grid
  semantic:
    background: "#EBEBEB"
    surface: "#F2EFEA"        # inferred warm paper layer
    surface_raised: "#FFFFFF"
    foreground: "#220C10"
    foreground_muted: "#5C4A4D" # inferred
    border: "#220C1022"        # inferred 13% maroon
    border_strong: "#220C1055"
    accent: "#C3966F"
    accent_quiet: "#A6B5AD"
    primary: "#017D8D"
    primary_pressed: "#16363B"
    on_primary: "#EBEBEB"
    success: "#17636B"         # inferred teal-leaning
    warning: "#C3966F"
    danger: "#7A2A20"          # inferred, maroon-leaning, never pure red
    info: "#017D8D"
font_sources:
  - id: fontshare
    foundry: Fontshare / Indian Type Foundry
    license: ITF Free Font License / Fontshare EULA
    source_url: https://www.fontshare.com/
    best_for: display, body, ui, editorial
    implementation_note: Self-host with next/font/local using files downloaded from Fontshare. Do not relabel as OFL — Fontshare ships under its own free EULA per family.
  - id: google-fonts
    foundry: Google Fonts
    license: Open-source licenses, commonly SIL Open Font License 1.1 (per family)
    source_url: https://fonts.google.com/
    best_for: body, ui, mono, multi-script, fast-implementation
    implementation_note: Load via next/font/google or self-host official downloads. Pin weights actually used.
  - id: velvetyne
    foundry: Velvetyne Type Foundry
    license: Libre / open-source, commonly SIL OFL 1.1 (per family)
    source_url: https://velvetyne.fr/
    best_for: display, art-direction, brand-accent
    implementation_note: Keep bundled license file with the font; useful as an expressive display alternative if Gambarino must be substituted.
typography:
  display:
    fontFamily: Gambarino
    weights: [400]
    sourceId: fontshare
    sourceStatus: approved
    role: Editorial display, hero, brand wordmark moments
    alternatives:
      - fontFamily: Fraunces
        sourceId: google-fonts
        sourceStatus: approved
        note: Softer high-contrast serif fallback, less surgical than Canela.
      - fontFamily: Basteleur
        sourceId: velvetyne
        sourceStatus: approved
        note: Expressive non-Google display option from Velvetyne; verify weight coverage before production use.
  body:
    fontFamily: Switzer
    weights: [400, 500, 600]
    sourceId: fontshare
    sourceStatus: approved
    role: UI, paragraphs, captions
    alternatives:
      - fontFamily: Inter
        sourceId: google-fonts
        sourceStatus: approved
        note: Google Fonts fallback with broad multi-script coverage.
      - fontFamily: General Sans
        sourceId: fontshare
        sourceStatus: approved
        note: Secondary Fontshare humanist sans if Switzer is unavailable.
  mono:
    fontFamily: JetBrains Mono
    weights: [400, 500]
    sourceId: google-fonts
    sourceStatus: approved
    role: Timestamps, IDs, technical annotation
    alternatives:
      - fontFamily: DM Mono
        sourceId: google-fonts
        sourceStatus: approved
        note: Lighter mono fallback for captions and labels.
  eyebrow:
    fontFamily: Switzer
    weights: [500]
    sourceId: fontshare
    sourceStatus: approved
    role: Tracked small-caps section labels, eyebrow labels, category tags (e.g., `02 PALETTE`)
    tracking: "+120"
    case: uppercase
    alternatives:
      - fontFamily: Inter
        sourceId: google-fonts
        sourceStatus: approved
        note: Google Fonts fallback when Switzer cannot be bundled.
radius:
  xs: 4px
  sm: 8px
  md: 12px
  lg: 16px
  pill: 999px
  arch: "50% 50% 12px 12px"   # signature arched crop, top-arched panel
spacing_scale: [0, 2, 4, 8, 12, 16, 20, 24, 32, 40, 56, 72, 96, 128]
shadow:
  paper: "0 1px 0 #220C1010, 0 12px 28px -18px #220C1033"
  raised: "0 8px 24px -12px #220C1040"
  none: "none"
motion:
  ease_standard: cubic-bezier(0.22, 0.61, 0.36, 1)
  ease_emphasized: cubic-bezier(0.32, 0.72, 0.12, 1)
  duration_fast: 140ms
  duration_base: 220ms
  duration_slow: 360ms
---

# DESIGN.md

## Overview

Anvay is a unified personal memory app for iOS and Android: capture anything (text, image, audio, screenshot, link), then retrieve through natural language. The brand has to feel calm, premium, and trustworthy — closer to a well-bound notebook than a productivity SaaS dashboard.

The locked brand kit image `brand-kit-v2.png` is the visual source of truth for this system. Color values, the faded background grid, the arched crop motif, the small four-point "spark" mark seen next to the wordmark, the editorial section numbering (01–06), and the type pairing are all read from that artifact. Where this document extends beyond what the board literally shows (e.g., danger color, exact body weight), values are labeled inferred.

Intended surfaces: native mobile product, marketing site, docs, investor and product slides, transactional email, social and press.

## Content Fundamentals

**Voice.** Quiet, literate, confident. Anvay speaks like a thoughtful person, not a productivity coach. Short sentences. Verbs of memory: *remember, recall, retrieve, keep, return to, find again*.

**Tone by surface.**
- Marketing: warm, slightly poetic ("Effortless recall, perfectly retained.")
- In-product: plain, practical, ego-free.
- Errors and limits: honest, never confident when wrong ("Honest about limitations" is a stated company value and must show up in copy).

**Casing.** Sentence case everywhere in product UI and body copy. SMALL CAPS with wide tracking only for section labels, eyebrow labels, and category tags — mirroring the board's `02 PALETTE`, `UNIFIED PERSONAL MEMORY` treatment. Never ALL CAPS for buttons.

**Punctuation quirks.** Oxford comma. Em dashes with spaces around them. Period at the end of marketing one-liners ("Effortless recall, perfectly retained."). No exclamation marks in product copy.

**Emoji stance.** Avoid in product surfaces. Allowed sparingly in user-generated content rendering only. The brand's own ornament is the small four-point spark from the wordmark, not emoji.

**Naming.** Features get human nouns, not jargon: *Memories*, *Captures*, *Threads*, *Places*, *People*, *Things*. Never *Items*, *Entries*, *Objects*.

**Concrete examples.**
- Button label: `Capture memory` · `Ask Anvay` · `Save` (never `Submit`, never `Go!`).
- Error: `We couldn't find a match. Try fewer words, or a different detail you remember.`
- Empty state: `Nothing here yet. The next thing worth remembering starts a memory.`

## Visual Foundations

**Colors.** Warm Ivory `#EBEBEB` is the canvas — always. Deep Maroon `#220C10` is the ink: wordmark, headlines, body text on ivory. Muted Terracotta-Gold `#C3966F` is the warm accent — used for ornament, hairlines under section headers, the spark mark, secondary highlights. Deep Teal `#16363B` and Bright Teal `#017D8D` are the interactive system: primary buttons, links, focus rings, active tabs. Sage `#A6B5AD` is the quiet supporting color — used for restful surfaces, subtle illustration, and inactive states. Never use pure black, pure white, or saturated reds/blues.

**Background grid.** The signature texture is a faded maroon grid on ivory at roughly 6–10% opacity (`#220C10` at ~0.06–0.10 alpha). It must read as *paper structure*, never as a UI grid. Implement as a tiled SVG or CSS background, ~24px cell, 0.5px lines. Per iteration notes: keep it slightly faded — never dark.

**Typography pairing.** Three voices working together:
- *Gambarino* (display, Fontshare): a contemporary serif with elegant thick-thin variation but rounder, less surgical terminals than Canela or Editorial New. This is the refinement the v2 iteration asked for — high-contrast feeling without being clinically sharp. Used for the wordmark, hero lines, and section openers. Google Fonts fallback: Fraunces. Non-Google expressive alternative: Basteleur (Velvetyne).
- *Switzer* (UI/body, Fontshare): a humanist sans with warm, slightly wider proportions. Carries 99% of in-product text, settings, paragraphs, and labels. Comfortable down to 12px. Google Fonts fallback: Inter.
- *JetBrains Mono* (annotation, Google Fonts): timestamps, IDs, numerical data like `Dec 15, 2023` and `123456, 78790`. Used sparingly as a quiet technical note, never as decoration. Alternative: DM Mono.

Hierarchy is built through *scale and weight*, not color: display 56–96px, H1 32–40px, H2 22–24px, body 15–16px, caption 12–13px, eyebrow 11px uppercase tracked +120.

**Spacing.** Editorial rhythm. Section blocks separated by 56–96px on web, 32–48px on mobile. Inside components, prefer 8/12/16/24. Generous left margins on long-form text.

**Borders.** Hairlines, not heavy strokes. 0.5–1px in `border` (maroon at 13%) for dividers; 1px in `border_strong` for inputs and cards. Section dividers on the board are single fine rules — replicate that restraint.

**Corner radii.** Default `md` 12px for cards and inputs. Buttons use `sm` 8px. Chips use `pill`. One signature shape: the **arch** — a top-arched rectangle (`arch` token) used for hero crops, onboarding panels, and image masks. Do not over-apply; one arch per screen.

**Shadows.** Almost none. Use `paper` shadow only to lift modals and toasts. No glow, no neon.

**Transparency & blur.** Allowed in two places: the faded grid background, and a 12–16px backdrop blur behind the mobile capture sheet. Nowhere else.

**Hover / press.**
- Primary button: hover lifts brightness by 6% toward Bright Teal; pressed shifts toward Deep Teal `#16363B`; 140ms ease.
- Links: underline appears on hover in Terracotta-Gold.
- Cards: 1px border shifts from `border` to `border_strong`; no scale, no shadow jump.

**Motion.** Calm. 140–360ms with standard easing. Cross-fades and short translates (4–8px) preferred over springs. Never bounce.

**Imagery vibe.** Architectural, material, quiet. Soft daylight, natural surfaces (paper, plaster, fabric, ceramic), generous negative space, often a single curved or arched form against a flat field. Teal as a sculptural color, gold as light. Never stock product photography, never people-mid-laughter office shots.

**Layout rules.** Editorial, asymmetric. Use a 12-column grid on web with a left "margin gutter" wider than the right. Section numbers (`01`, `02`, …) sit in the top-left of each block in mono or tracked uppercase, echoing the board.

## Iconography And Assets

**Icon system.** 1.25px stroke, rounded joins, 20px and 24px sizes, on a 24px frame. Tone: editorial, not geometric-tech. Lucide is an acceptable starting point with strokes thinned to 1.25px and corners softened. Active/filled states use Deep Teal fill at 100% opacity; resting state uses Deep Maroon at 70%.

**Ornament.** The four-point spark mark beside the wordmark (visible on the board) is Anvay's only decorative glyph. Use it sparingly: end of hero lines, loading indicator, success confirmations. It is *not* a logo replacement.

**Illustration.** Photographic-leaning art direction over illustration. When illustration is needed, use flat shapes in Sage + Terracotta-Gold + Deep Teal, with arched silhouettes.

**Logo status.** The wordmark "Anvay" set in Gambarino with the small spark glyph appears on the board and should be treated as the working logo. Official vector logo files are **not yet provided** — flagged as missing. Until then, render the wordmark live in Gambarino at the documented tracking, with the spark as a separate SVG.

**Assets that should be sourced or created.**
- Vector wordmark (SVG + monochrome variants).
- Standalone spark glyph (SVG).
- App icon (Anvay's `A` in Gambarino on Warm Ivory with arched container) — needs design.
- Photographic art-direction library matching the four art tiles.
- Faded grid SVG tile (24px).

## Components

**Primary button.** Bright Teal `#017D8D` fill, on-primary `#EBEBEB` text in Switzer 500, 8px radius, 14px vertical / 20px horizontal padding, no shadow at rest. Hover: shift toward Deep Teal. Pressed: Deep Teal. Disabled: Sage fill, ivory text at 80%. Optional trailing icon (the spark or arrow). Label sentence case: `Capture memory`.

**Secondary button.** Ivory fill, 1px Deep Maroon border at 30% opacity, Deep Maroon label. Hover: border darkens to 55%. Used for `Ask Anvay`, `Cancel`.

**Tertiary / text button.** Deep Teal label, Terracotta-Gold underline on hover.

**Inputs.** Ivory fill, 1px border at 30% maroon, 10px radius, 14px label inside in Switzer 400, leading icon in Deep Maroon at 70%. Focus: 1px Bright Teal border + 2px Bright Teal halo at 20%. Error: border in `danger`, helper text below in `danger`. Search input shows a microphone trailing icon for voice capture.

**Segmented control.** Pill-shaped container in Deep Maroon (almost black-maroon), active segment is Ivory pill inside with Deep Maroon label, inactive segments are Ivory at 70% on the maroon ground. Used for category filters like `All · People · Places · Things`.

**Tabs.** Underline tabs in Switzer 500, active tab underlined in Terracotta-Gold (2px), inactive labels in `foreground_muted`.

**Chips.** Pill, ivory fill, 1px hairline border, leading `#` glyph in mono for tags (e.g., `# Recipe`), trailing × for removal. Selected chip fills in Sage.

**Cards (memory card).** Ivory raised surface, 12px radius, 1px hairline border, internal padding 16px. Layout: small thumbnail (arched crop optional) on the left, title in Switzer 500, meta line in mono (`Today · 9:41 AM`), bookmark icon top-right. No colored left border, no nested cards, no gradient.

**Navigation.**
- Mobile: bottom bar, 4 destinations max, icons 24px, active icon in Deep Teal with the spark mark as a subtle dot indicator above the active label.
- Web/docs: top bar, wordmark left, links in Switzer 500 spaced 32px, single Bright Teal CTA right.

**Progress.** Thin 2px track in `border`, fill in Bright Teal, percentage label in mono to the right (`72%`).

**Status mark.** Small dot + label combo (`● Synced`). Dot color encodes state: Bright Teal = synced, Terracotta-Gold = pending, `danger` = failed.

**Alerts.** Soft ivory surface, 1px hairline border, leading icon at 20px, title in Switzer 500, body in Switzer 400. Tone color is carried by the icon only — no full-bleed colored banners. Example: `🔒 Private by default` (icon, not emoji, in production).

**Dashboard / memory tiles.** Grid of cards on Warm Ivory canvas with the faded grid showing through. Tiles vary in height (editorial masonry, not equal grid). Each tile uses one of: a photo with arched crop, a quote in Gambarino, or a plain text memory in Switzer.

**Modals & sheets.** Mobile capture sheet rises from bottom, ivory surface, 16px top radius, faint paper shadow, optional 12px backdrop blur over a darkened ivory scrim.

## UI Kit Guidance

**Typical product screen (mobile, home).** Warm Ivory canvas with the faded maroon grid behind everything. Top: small wordmark left, profile glyph right. Below: a single Gambarino prompt — *"What do you want to remember?"* — set large, left-aligned, generous line-height. Below that: a Switzer search input with mic icon, full width. Then an editorial masonry of recent memory cards, mixing photo tiles (arched crops), short text memories, and a single mono-labeled date divider (`Dec 15, 2023`). Bottom: floating primary button `Capture memory` in Bright Teal with the spark icon. No tab bar dominance, no neon notification dots.

**Marketing site.** Single column-width hero, wordmark top-left, section number `01` opposite. Hero line in Gambarino at 80–120px, two lines max. A small Switzer subhead. One Bright Teal CTA. Background is the faded grid on ivory. Sections numbered `02`, `03`… with a Terracotta-Gold hairline under each section label. Imagery follows the four art-direction tiles: Architectural Clarity, Material Warmth, Structured Simplicity, Calm Focus.

**Web app / docs.** Two-column: left nav in Switzer 500 with section numbers in mono, right reading column max-width 680px. Headings in Gambarino, body in Switzer 16/26. Code and IDs in JetBrains Mono. Inline references use Terracotta-Gold underlines.

**Slides.** 16:9 Warm Ivory with faded grid. Section number top-left (`01`), brand wordmark or `ANVAY` tracked uppercase top-right. One idea per slide. Display type in Gambarino, body and bullets in Switzer. Charts use Deep Teal + Bright Teal + Terracotta-Gold + Sage only.

**Email.** Ivory background, plain wordmark header, Gambarino subject-line echo, Switzer body, one Bright Teal CTA button. No grid texture in email (delivery fragility — inferred).

**Do not invent:** bluish-purple gradients, glassmorphism on cards, colored-left-border alert cards, emoji-prefixed feature cards, 3D mascots, dark-mode-first surfaces. None of these are in the brand kit.

## Preview And Verification Notes

Downstream agents should produce these small inspectable preview cards:

**Type.**
- Display specimen: Gambarino set as `Effortless recall, perfectly retained.` at 56px on Warm Ivory.
- Body specimen: Switzer paragraph at 16/26 with a Terracotta-Gold inline link.
- Mono specimen: `123456, 78790 · Dec 15, 2023` in JetBrains Mono.

**Colors.**
- Six swatches in palette order with hex labels: Warm Ivory, Deep Maroon, Muted Terracotta-Gold, Deep Teal, Bright Teal, Sage.
- Contrast pairs: Deep Maroon on Warm Ivory; Warm Ivory on Bright Teal; Deep Maroon on Sage.

**Spacing.**
- Vertical rhythm strip showing 8 / 12 / 16 / 24 / 32 / 56.
- Hairline divider sample at 0.5px in `border` and 1px in `border_strong`.

**Components.**
- Primary button (rest, hover, pressed, disabled).
- Segmented control with `All · People · Places · Things`.
- Search input with mic icon, focus state.
- Memory card with arched thumbnail crop and mono timestamp.
- Status dot row: Synced, Pending, Failed.

**Brand.**
- Wordmark with spark glyph on faded-grid ivory.
- Section header pattern: `02 PALETTE` with terracotta-gold hairline rule.
- App icon study: `A` in Gambarino inside an arched container.

Each preview card sits on Warm Ivory with the faded grid visible, ≤ 480px wide, with a single mono caption label (e.g., `01 / type / display`).

## Caveats And Missing Assets

- **Logo files.** Working wordmark is live-rendered Gambarino plus spark SVG. Vector master, monochrome lockups, and clear-space rules are not yet provided. Flagged.
- **App icon.** Not in the brand kit. Direction proposed (arched container, Gambarino `A`) is inferred.
- **Exact display font.** The board's display face matches the softer, rounder serif feel requested in v2 iteration notes. Gambarino (Fontshare) is the inferred best match from a non-Google foundry; Fraunces (Google Fonts) is the documented fallback; Basteleur (Velvetyne) is available as an expressive non-Google alternative. If a specific licensed face (e.g., Canela Deck, Editorial New Light) is preferred, substitute and keep the same role mapping.
- **Body font.** Switzer (Fontshare) is inferred from the board's humanist sans appearance. Inter (Google Fonts) is the documented fallback; General Sans (Fontshare) is a second Fontshare option. Confirm.
- **Danger color.** Not present on the board. `#7A2A20` is inferred so danger never collides with the warm palette.
- **Photography library.** Four art-direction tiles imply a style (Architectural Clarity, Material Warmth, Structured Simplicity, Calm Focus) but the actual licensed photo set must be sourced.
- **Faded grid SVG.** Spec described; tile asset not yet produced.
- **Dark mode.** Not in the brand kit. Treat as out of scope until designed; do not invent.
- **Localization / multi-script.** Switzer covers Latin/Latin-Extended. Indic, Cyrillic, CJK pairings need a future decision.

## Downstream Skill Guidance

Downstream agents (prototype builders, slide generators, marketing site builders, email composers, component-library generators) must:

1. **Read DESIGN.md first.** It is the locked design contract for Anvay. The brand kit image `brand-kit-v2.png` is the visual source of truth; this file is its operational form.
2. **Design to this brand, not to a generic template.** Use Warm Ivory canvases with the faded maroon grid, editorial section numbering, Gambarino + Switzer + JetBrains Mono, and the teal/gold/sage palette. Do not import shadcn defaults, Tailwind sky/indigo accents, or stock SaaS gradients.
3. **Copy available assets** (color tokens, type roles, radius, spacing, motion) verbatim from the frontmatter rather than re-deriving them.
4. **Preserve `font_sources` metadata** when bundling fonts into any artifact. Keep `sourceId`, license, and implementation notes intact so the next agent can self-host or load fonts correctly. Do not relabel Fontshare families as OFL, and keep Velvetyne's bundled license text with any Velvetyne files shipped.
5. **Ask for exact missing sources** (logo vector, app icon, photo library, exact licensed display face) when pixel-accurate output is required. Until then, render the wordmark live in Gambarino and flag the substitution in delivery notes.
6. **Respect the don't-invent list**: no bluish-purple gradients, no colored-left-border cards, no emoji-prefixed feature tiles, no dark-mode surfaces, no 3D mascots. If a surface needs something Anvay doesn't have, propose it as a flagged extension, not as silent invention.