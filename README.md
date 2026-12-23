# 👋🧩 Morphe PairIP Compatibility

Patch bundle for the [Morphe Patcher](https://github.com/MorpheApp/morphe-patcher)
that improves compatibility with Android apps protected by **[PairIP]**.

## ❓ About

This patch is a **compatibility layer**, not a crack or a stripper.

* It **detects** whether the target APK embeds PairIP classes
  (`com.pairip.licensecheck.LicenseClient`, `com.pairip.application.Application`).
* It **preserves** PairIP: it does **not** modify, disable, or remove PairIP, and it does
  **not** disable third-party authentication, licensing, or integrity mechanisms.
* It exposes a `requirePairipPreserved()` helper that other Morphe patches should call
  before modifying app behaviour, so they abort with a clear error instead of silently
  breaking PairIP.
* It bundles a small extension DEX (`extensions/extension.mpe`) with `isPairipPresent()`
  and `pairipCompatibilityNotice()` that is merged into patched APKs.

## 🩹 Patches

| Patch | Description | Default |
|-------|-------------|---------|
| PairIP Compatibility | Detects PairIP in the target app and preserves its licensing and integrity. | On |

<!-- PATCHES_START -->

<!-- Do not modify this section by hand. The patch list is generated when release.yml creates a new release. -->

A list of your patches will automatically be shown here after your first patches release is created.

<!-- PATCHES_END -->

## 🚀 Getting development started

1. Set up a Java/Kotlin development environment (JDK 21 + Gradle).
2. Create a new repository using this as a template (enable "Include all branches").
3. Enable "Allow GitHub Actions to create and approve pull requests" in
   Settings > Actions > General > Workflow permissions.
4. Update `patches/build.gradle.kts` (group, about section, source URL) and
   `gradle/libs.versions.toml` if you want to change dependency versions.
5. Create the patches, then run `./gradlew :patches:buildAndroid`.

The built patches `.mpp` file is found in `patches/build/libs/patches-*.mpp`.

Patch the `.mpp` using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
or add your repository URL to Morphe Manager.

## 🔧 Building locally

```
./gradlew :patches:buildAndroid
```

The produced `patches-<version>.mpp` is in `patches/build/libs/`.

## 🧪 Tests

Os testes automatizados estão em `tests/` (`ExtensionPatchTest.java`, `PairipDetectionTest.kt`)
e usam JUnit. Não estão integrados ao `buildAndroid` do plugin Morphe (para não quebrar a
compilação dos patches); execute-os separadamente com JUnit (ex: `javac` +
`junit-platform-console-standalone`).

## 📜 License

This project is licensed under the [GNU General Public License v3.0](LICENSE),
with the additional conditions under GPLv3 Section 7 (attribution / name
restriction) that apply to Morphe-derived works. See `NOTICE`.

[PairIP]: https://pairip.io/
