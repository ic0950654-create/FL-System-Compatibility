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
