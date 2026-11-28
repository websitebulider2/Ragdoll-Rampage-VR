# Ragdoll Rampage VR

This project serves the authorized Wince v66 browser game from `index.html`.

The browser shows a full-screen **Enter VR** launcher instead of the 2D game. Selecting it shows a **RAGDOLL RAMPAGE VR** loading screen in the headset for 10 seconds before gameplay starts. The game canvas appears only in the immersive VR session. While playing, a blank black landscape panel floats above the non-dominant index fingernail—tap Y to show or hide it, or hold Y to clean blood. Mannequins can be spawned manually and do not appear automatically.

## Run locally

```bash
npm run dev
```

Open `http://localhost:4173`. In Codespaces, forward port `4173` to access the site externally. The game loads Three.js and Cannon.js from CDNJS.

## Publish on GitHub Pages

The site is already set up to deploy from the repository's `main` branch:

1. Open **Settings → Pages** in this repository.
2. Under **Build and deployment**, set **Source** to **GitHub Actions** and save.
3. Open the **Actions** tab and run **Deploy static site to GitHub Pages** with **Run workflow**, selecting `main`. Repeat this step after future changes to publish them.
4. Wait for the workflow to succeed. The permanent public URL will be <https://websitebulider2.github.io/Ragdoll-Rampage-VR/>.

The deployment workflow publishes `android/index.html`; its CSS and game code are inline, and its Three.js and Cannon.js libraries load from CDNJS. The Pages site is hosted by GitHub and does not depend on Codespaces or your computer staying online.

## Open on a Quest headset

WebXR requires a secure context. In Codespaces, forward port `4173`, then open the forwarded **HTTPS** URL in Meta Quest Browser. Do not use `localhost` on the Quest; it refers to the headset itself, not this server. Select **Enter VR** to start the VR session.

## Quest APK

The Android APK is a launcher for Meta Quest Browser, which provides the WebXR runtime; it is not a standalone copy of the game. It opens the published game URL with `?app=quest`, which attempts to enter VR. Browser security may still require you to press **VR** once in the headset.

The APK expects GitHub Pages to be published at `https://websitebulider2.github.io/Ragdoll-Rampage-VR/`. To build it, run the **Build Quest APK** workflow from the Actions tab, then download the `Ragdoll-Rampage-VR-Quest` artifact from that run and sideload the APK onto the Quest. Enable GitHub Pages with **GitHub Actions** as its source before using the APK; select **Enter VR** if the browser does not switch automatically.
