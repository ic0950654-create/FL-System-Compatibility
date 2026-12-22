# Research: Samsung Secure Folder and Family Link

Date checked: 2026-12-22

## Current finding

Samsung's community support moderator states that, on Android 14 / One UI 6.0 and later, Secure Folder creation/installation is restricted on phones signed in with a child account using Google Family Link. The stated reason is that Secure Folder could be used to bypass device-use restrictions. Samsung describes this as expected behavior and says Secure Folder use requires signing in with a non-child Google account.

Source:
- https://r1.community.samsung.com/t5/%EC%86%90%EC%89%AC%EC%9A%B4-%ED%95%B4%EA%B2%B0-%EB%B0%A9%EB%B2%95/%EA%B0%A4%EB%9F%AD%EC%8B%9C-%EC%86%8C%ED%94%84%ED%8A%B8%EC%9B%A8%EC%96%B4-%EC%97%85%EB%8D%B0%EC%9D%B4%ED%8A%B8-%ED%9B%84-%EB%B3%B4%EC%95%88-%ED%8F%B4%EB%8D%94%EA%B0%80-%EA%B0%91%EC%9E%90%EA%B8%B0-%EC%8B%A4%ED%96%89%EB%90%98%EC%A7%80-%EC%95%8A%EC%8A%B5%EB%8B%88%EB%8B%A4/ba-p/27787539

## Non-official reports

- Reddit users report that Secure Folder is blocked or removed on some Family Link-supervised Samsung devices, including reports around One UI 8 / Android 16.
- Some posts mention Shizuku and Canta, but the posts do not establish a reproducible, verified method for Galaxy A36. These claims are anecdotal and may be outdated, device/version-specific, or intended to bypass parental controls.
- A December 2026 post mentions a Galaxy A36 and Family Link, but it does not provide a confirmed working Secure Folder solution.

Sources:
- https://www.reddit.com/r/familylink/comments/1pbdztq/they_blocked_the_secure_folder/
- https://www.reddit.com/r/familylink/comments/1yaygcp/need_a_bypass_for_a_newer_phone/
- https://www.reddit.com/r/familylink/comments/1tb1cz1/samsung_one_ui_8_blocks_secure_folder/

## Assessment

1. The restriction is not simply a missing Secure Folder APK or a normal app-installation problem. Samsung describes it as an expected policy behavior tied to a supervised child account.
2. Copying files from Windows to the phone, changing an app label, or declaring an app to be a system app cannot by itself remove this account/policy restriction.
3. No reliable evidence was found that a Windows-side file-transfer utility or a Galaxy A36-specific non-official method can make Secure Folder work while Family Link supervision remains active.
4. Shizuku/Canta mentions are recorded as unverified community claims only. This project will not implement methods that evade or disable Family Link supervision.

## Safe project direction

A Windows utility may:
- connect to the phone over USB with the user's authorization;
- transfer ordinary user-selected files to shared storage;
- collect non-sensitive device/build information;
- create a backup of files the user is authorized to access;
- explain the supported account and compatibility requirements.

It must not:
- inject or replace Family Link / Android system components;
- falsify system-app identity or signatures;
- disable, evade, or tamper with parental-control enforcement;
- access Secure Folder's protected contents or Knox secrets.

## What remains unknown

- Exact Galaxy A36 model variant, Android version, and One UI version in the user's current setup.
- Whether the restriction message appears during Secure Folder setup, or whether the Secure Folder entry is absent/disabled.
- Whether Samsung or Google has since added a guardian-controlled exception for this feature. No confirmed current exception was found in the sources checked.


## Follow-up: Galaxy A36 / Android 17 / One UI 9.0 (2026-12-22)

The user reports their Galaxy A36 is on Android 17 / One UI 9.0. Samsung's update feed for Korean model SM-A366N confirms Android 17 and a December 17, 2026 build (A366NKSSBDZL1). Third-party firmware reporting identifies the One UI 9.0 rollout for A36.

Sources:
- Samsung firmware notice: https://doc.samsungmobile.com/SM-A366N/034262250721/kor.html
- SamMobile A36 One UI 9.0 report: https://www.sammobile.com/news/galaxy-a36-gets-stable-one-ui-9-0-android-17-update/

### Community research (non-official)

- A Samsung Members thread from August 2024 contains a user discussion asking whether Family Link prevents Secure Folder. A Secure Folder moderator replied that child Google accounts supervised by Family Link are restricted from creating/installing Secure Folder on Android 14 / One UI 6.x and later. This is consistent with Samsung's later help answer.
  Source: https://r1.community.samsung.com/t5/%EA%B0%A4%EB%9F%AD%EC%8B%9C-s/%EB%B3%B4%EC%95%88%ED%8F%B4%EB%8D%94%EC%82%AC%EC%9A%A9/td-p/28678072
- A recent Reddit thread contains anecdotal Secure Folder / Family Link comments, but no verified A36 + Android 17 method.
  Source: https://www.reddit.com/r/familylink/comments/1ymk29g/this_sucks/
- Search results also surfaced wiki/forum pages describing older bypass exploits. Those are not validated for A36 / Android 17 / One UI 9.0, and some are explicitly described as patched. No exploit instructions are copied into this project.

### One UI 9 parental-control distinction

Samsung support documentation says One UI 9.0 and later supports Samsung Account Family / Samsung Parental Controls app-allowance management, which is separate from Google Family Link. This may explain additional app-blocking behavior, but the documentation does not say that approving Secure Folder in Samsung Parental Controls overrides Google's child-account restriction.

Sources:
- https://www.samsung.com/us/support/answer/ANS10013460/
- https://www.samsung.com/us/support/answer/ANS10002400/

### Updated assessment

- The reported Android 17 / One UI 9.0 version is plausible and corroborated for the Korean A36 variant.
- The baseline Samsung restriction still applies to supervised child Google accounts on Android 14 / One UI 6.0 and later, according to Samsung's published moderator guidance.
- No reliable non-official report found in this search demonstrates a working Secure Folder creation method on Galaxy A36 / Android 17 / One UI 9.0 while Family Link supervision remains active.
- Do not infer that the Windows file-transfer tool can override this account-level restriction. ADB/file copying cannot create trusted Samsung/Google system authorization.
- The next safe diagnostic is to identify whether the user's block is specifically Google's supervised child-account policy or a separate Samsung Parental Controls app-approval state. Record the exact on-screen wording and the phone's model/build string; do not ask the user to expose account identifiers.


## Device-specific follow-up: SM-A366B

User confirmed the device model is **SM-A366B** (Galaxy A36 5G international model), not Korean SM-A366N.

Search findings:
- Samsung's official update feed for SM-A366B reports Android 17 build A366BXXSEDZL1, released 2026-12-21, security patch 2026-12-05.
  Source: https://doc.samsungmobile.com/SM-A366B/033040250414/mlt.html
- SamMobile lists A366BXXUCDZIF as Android 17 / One UI 9.0 for multiple CSC regions, including MM1 and EUX.
  Sources:
  - https://www.sammobile.com/samsung/galaxy-a36/firmware/SM-A366B/MM1/download/A366BXXUCDZIF/2111075/
  - https://www.sammobile.com/samsung/galaxy-a36/firmware/SM-A366B/EUX/download/A366BXXUCDZIF/2111070/
- Samsung Knox's supported-device list includes Galaxy A36 5G model variants, including SM-A366B.
  Source: https://www.samsungknox.com/en/knox-platform/supported-devices/kme

Important caveat: SM-A366B is a model variant, not a complete region/firmware identification. The active CSC / service-provider software version and exact build number are still needed to identify the precise regional firmware branch. Do not assume MM1, EUX, or the newest listed build is installed on the user's phone.

The Samsung moderator's Family Link restriction statement applies to Android 14 / One UI 6.0 and later generally, not only Korean model SM-A366N. It therefore remains relevant to SM-A366B on Android 17 / One UI 9.0:
- https://r1.community.samsung.com/t5/%EA%B0%A4%EB%9F%AD%EC%8B%9C-s/%EB%B3%B4%EC%95%88%ED%8F%B4%EB%8D%94%EC%82%AC%EC%9A%A9/td-p/28678072

No verified SM-A366B-specific non-official method to create Secure Folder while Family Link child-account supervision remains active was found.


## Exact service-provider software string supplied by user

User provided:
`SAOMC_A366B_OJM_MID_17_0005`
`MID/MID,MID/XSG/MID`

Interpretation from Samsung CSC reference sources:
- `A366B`: Galaxy A36 international model family.
- `OJM`: multi-CSC firmware package family used across multiple Middle East / Africa regions.
- `MID`: Iraq sales/active CSC in the OJM family (the exact string places MID immediately after OJM).
- `XSG`: UAE CSC appears among the additional slash-separated SIM/network-related codes; its presence does not by itself mean the phone's active sales CSC is XSG.
- `17_0005`: software customization version segment; do not interpret this alone as the full AP build number.

Sources:
- https://www.sammobile.com/news/samsung-csc-codes-explained-country-carrier-list/
- https://firmwareindex.com/regions/mid/
- https://www.sammobile.com/samsung/galaxy-a36/firmware/SM-A366B/MID/download/A366BXXUCDZIF/2111077/

Assessment:
The device should be researched as **SM-A366B / OJM multi-CSC / MID active region**, not as Korean SM-A366N and not as UAE XSG solely because XSG appears in the string. Firmware lookup must use the exact SM-A366B + MID branch. Do not flash a different CSC or firmware as a Secure Folder workaround; changing CSC is not a verified way to remove the supervised-child-account restriction and may cause data loss or other problems.


## Focused MID firmware and restriction analysis (2026-12-22)

### Firmware branch verified

For SM-A366B / MID, third-party firmware catalogs list:
- A366BXXUCDZIF / CSC A366BOJMCDZIF: Android 17 / One UI 9.0, September 2026 security patch.
- A366BXXSDDZK4 / CSC A366BOJMDDZK4: Android 17 / One UI 9.0, November 2026 security patch, binary revision D.

Sources:
- https://samfw.com/firmware/SM-A366B/MID
- https://www.sammobile.com/samsung/galaxy-a36/firmware/SM-A366B/MID/download/A366BXXSDDZK4/2232478/
- https://samfirm.shop/build/A366BXXUCDZIF

These catalogs corroborate that the user's reported Android 17 / One UI 9.0 and MID branch exist. They do NOT identify the exact build installed on the user's phone. The service-provider string `SAOMC_A366B_OJM_MID_17_0005 / MID/MID,MID/XSG/MID` is not a complete AP build identifier.

### CSC interpretation refinement

The `OJM` package is a multi-CSC family that includes MID and XSG. MID is listed as Iraq / Middle East; XSG is United Arab Emirates. The slash-separated service-provider string contains several sales/SIM/network identifiers; do not assume every occurrence means the phone is simultaneously configured for both countries. The first displayed code is commonly the active sales/network CSC, but exact semantics can vary by firmware and SIM state.

Sources:
- https://www.sammobile.com/news/samsung-csc-codes-explained-country-carrier-list/
- https://firmwareindex.com/regions/mid/

### What the Family Link evidence actually says

Samsung's Secure Folder moderator explicitly says that, on Android 14 / One UI 6.x and later, Secure Folder creation/installation is restricted on a phone using a **child Google account supervised by Family Link**, because Secure Folder could be used to bypass device-use restrictions. The moderator describes this as expected behavior and says to use a regular Google account rather than a child account. This is the strongest direct evidence found and is not specific to MID or to one Samsung model.

Sources:
- https://r1.community.samsung.com/t5/%EA%B0%A4%EB%9F%AD%EC%8B%9C-s/%EB%B3%B4%EC%95%88%ED%8F%B4%EB%8D%94%EC%82%AC%EC%9A%A9/td-p/28678072
- https://community.samsung.com/in/conversations/galaxy-s/Secure-folder-not-open/r2_16745847?commentId=r2_16767881

### Non-official claims: evidence quality

A Reddit thread claims Shizuku + Canta can enable Secure Folder on some Family Link-supervised devices, but it does not provide reproducible evidence for SM-A366B / Android 17 / One UI 9.0 / MID. Treat this as an unverified anecdote, not a validated method.
Source:
- https://www.reddit.com/r/familylink/comments/1pbdztq/they_blocked_the_secure_folder/

No MID-specific firmware flag, CSC toggle, or file-copy procedure was found that legitimately changes the child-account policy. Flashing MID/XSG firmware, changing CSC, or copying APKs should not be represented as a solution.

### Next safe technical evidence to collect

Ask the user for the AP / CP / CSC strings shown by dialing `*#1234#` in the Samsung Phone app (if supported on their device). These identify the exact installed firmware build; do not ask for IMEI, serial number, Google email, or other account identifiers.

Then compare the installed AP build and CSC against the MID firmware catalog and record whether Secure Folder setup fails at the initial creation stage. Do not attempt to disable Family Link device-admin components or alter system policy enforcement.


## Exact installed build identified by user (2026-12-22)

The user supplied the full build number shown in Settings:
`CP2A.260605.016.A366BXXSDDZK4`.

This matches the firmware catalog entry for:
- Model: SM-A366B
- AP/PDA: A366BXXSDDZK4
- CSC package: A366BOJMDDZK4
- Region branch: MID (Iraq)
- Android: 17
- One UI: 9.0
- Security patch: 2026-11-05
- Firmware build date: 2026-11-11
- Bootloader/binary revision: D

The matching MID catalog entry explicitly reports the same full build number, `CP2A.260605.016.A366BXXSDDZK4`, and CSC `A366BOJMDDZK4`.

Sources:
- https://samfrew.com/download/Galaxy__A36__5G__/syvh/MID/A366BXXSDDZK4/A366BOJMDDZK4
- https://samfw.com/firmware/SM-A366B/MID/A366BXXSDDZK4
- https://www.sammobile.com/samsung/galaxy-a36/firmware/SM-A366B/MID/download/A366BXXSDDZK4/2232478/

Assessment:
The exact installed system build is now identified as the MID / OJM Android 17 / One UI 9.0 branch. This resolves the previously unknown exact AP build. It does not change the Family Link assessment: Samsung's stated child-account restriction is account/policy-related and no verified MID firmware flag or file-transfer workaround has been found.


## User-confirmed symptom classification (2026-12-22)

The user selected both:
1. Secure Folder is present in the Settings/menu, but tapping it produces an error.
2. The displayed message explicitly refers to Family Link restrictions.

This makes a generic missing-app/APK explanation unlikely. It is consistent with Samsung's published moderator explanation that Secure Folder creation/installation is restricted when Family Link child-account supervision is active on Android 14 / One UI 6.0 and later.

Additional current Samsung documentation reviewed:
- Samsung says Google Family Link and Samsung Parental Controls are separate systems; if either restricts an app, the app may remain unavailable. On One UI 9.0+, Samsung Parental Controls can also manage an Allowed apps list.
- This is a possible second layer to distinguish, but the user's explicit Family Link error points directly to the Google Family Link restriction rather than proving a Samsung Parental Controls block.
- No parent-side approval option specifically overriding the Secure Folder child-account restriction is documented in the sources reviewed.

Sources:
- https://www.samsung.com/us/support/answer/ANS10013460/
- https://www.samsung.com/us/support/answer/ANS10002400/
- https://r1.community.samsung.com/t5/%EA%B0%A4%EB%9F%AD%EC%8B%9C-s/%EB%B3%B4%EC%95%88%ED%8F%B4%EB%8D%94%EC%82%AC%EC%9A%A9/td-p/28678072

Diagnostic conclusion:
The symptom is now classified as a Family Link-related Secure Folder creation block, not a firmware mismatch. The exact SM-A366B / MID build is already verified, so no additional firmware/CSC change is indicated. Safe next step is to record the exact error text (without account details) and, if desired, ask Samsung Support to confirm whether any supported guardian approval exists for this exact Android 17 / One UI 9.0 configuration. Do not attempt to bypass or disable parental-control enforcement.


## Approximate exact on-device error wording supplied by user (2026-12-22)

The user recalls the Secure Folder error as:
`패밀리 링크로 관리되는 계정이므로 보안폴더를 생성할 수 없습니다`
(The user said this is the remembered wording, not a fresh screenshot/transcription.)

This wording directly identifies a Family Link-managed account as the stated reason Secure Folder creation is blocked. Combined with the user's confirmation that the Secure Folder menu exists but displays an error, it strongly matches Samsung's published guidance about child Google accounts supervised by Family Link on Android 14 / One UI 6.0 and later.

Diagnostic update:
- No indication from this wording that the MID/OJM firmware branch is defective.
- No indication that installing/copying a Secure Folder APK would address the block.
- Remaining evidence gap: exact wording is recalled approximately and has not yet been verified from a screenshot because the device is currently in Family Link downtime.
- When access is available, verify the wording if convenient; no need to repeat firmware checks already completed.

Source:
- https://r1.community.samsung.com/t5/%EA%B0%A4%EB%9F%AD%EC%8B%9C-s/%EB%B3%B4%EC%95%88%ED%8F%B4%EB%8D%94%EC%82%AC%EC%9A%A9/td-p/28678072


## Additional non-official method verification (2026-12-23)

A fresh search for the exact Galaxy A36 / SM-A366B / Android 17 / One UI 9.0 combination did not surface a reproducible report demonstrating that Secure Folder can be created while the Google account remains Family Link-supervised.

Relevant findings:
- Samsung's device-specific SM-A366B software feed confirms build A366BXXSDDZK4 is Android 17, released 2026-11-30 with the 2026-11-05 security patch. It also lists a later A366BXXSEDZL1 release dated 2026-12-21. The later update is a security update; no evidence says it changes the Family Link Secure Folder policy.
- Galaxy A36 user documentation describes Secure Folder as a protected Knox-backed area and warns that OS/software modification can cause Secure Folder to lock or become inaccessible. This makes system-file replacement/root-style modification a particularly unreliable path for the user's stated goal.
- A community GitHub issue about SM-A366E / One UI 9 mentions root-related tooling in comments, but it is not an SM-A366B Secure Folder / Family Link success report and does not validate a solution. It is not evidence that root or Shizuku enables Secure Folder under supervision.
- Shizuku/Canta remains an anecdotal lead from unrelated Family Link discussions only. No device-specific, repeatable proof was found.

Sources:
- Samsung SM-A366B update feed: https://doc.samsungmobile.com/SM-A366B/033040250414/mlt.html
- Galaxy A36 user guide: https://device.report/m/9e3ff756ba2195ca444e249b4f7552c6cf1707879693702d1f0adac5816609bf.pdf
- Community issue (different model, not Secure Folder proof): https://github.com/BuSung-dev/Root-My-Galaxy/issues/703

Conclusion:
No verified non-official method has been found for this exact device/build while Family Link supervision remains active. This project will not attempt to disable or evade Family Link enforcement, alter privileged system components, or use root/ADB/third-party tools to bypass the restriction. Safe work can continue on read-only device diagnostics and ordinary USB file transfer; neither should be described as enabling Secure Folder.
