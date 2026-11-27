# Rebranding notes

- App name: CodeNest | applicationId / namespace: `com.codenest.app`
- Logo: new hexagon + terminal-prompt mark (launcher, notification icon, README logo, Play icon, feature graphic). Accent colour changed to teal.
- Self-update is disabled (`appUpdateManifestUrl` is empty in `app/build.gradle.kts`). Set it to your own `codenest-update.json` URL to enable.
- Privacy policy URL is a placeholder (`https://example.com/privacy`) - set `privacyPolicyUrl`.
- Search for `YOUR_GITHUB_USERNAME`, `YOUR_NAME`, `YOUR_CHANNEL` and replace with your own.
- Kept on purpose (functionality): runtime download URL (`runtimeReleaseBaseUrl`), `pocketdev-*` runtime bundle file names, `.pocketdev/` workspace dir, `com.pocketdev.*` template package for generated projects, `pocketspawn` native lib.
- LICENSE: original MIT notice kept (required by the licence); your line added below it.
- README screenshots in `assets/readme` and `fastlane/.../phoneScreenshots` still show the original app UI - replace with your own.
- Backup files now use the `.cnbackup` extension (was `.mhbackup`).
- Added `BUILD.md`. Vendored the PRoot / libandroid-shmem sources (they were empty git submodules in the original ZIP).
- Release builds fall back to the debug signing key when no upload key is configured.
