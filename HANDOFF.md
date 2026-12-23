# Handoff — Morphe PairIP Compatibility

## Estado atual

| Etapa | Status | Observações |
|-------|--------|-------------|
| Investigação do Morphe Patcher (repos, docs, formato .mpp) | ✅ Concluída | Repos oficiais: `MorpheApp/morphe-patcher`, `morphe-documentation`, `morphe-patches-template`. Plugin `software.morphe.patches` 2.3.1. |
| Estrutura do projeto (src, tests, docs, README, HANDOFF, workflows, gradle) | ✅ Concluída | Veja árvore abaixo. |
| Patch de compatibilidade PairIP + extensão .mpe | ✅ Implementado | `pairipCompatibilityPatch`, `ExtensionPatch`, `requirePairipPreserved`. |
| Build Gradle + workflows GitHub Actions | ✅ Configurado | `release.yml` (release + workflow_dispatch) e `verify.yml`. |
| Build local validado (`:patches:buildAndroid`) | ❌ Não validado | Não foi executado neste ambiente (sem token/remote do GitHub). |
| Testes automatizados passando | ❌ Não executados | Testes criados em `tests/`; não rodados via Gradle. |
| .mpp disponível | ❌ Não gerado | Requer build bem-sucedido. |
| Release publicada no GitHub | ❌ Pendente | Requer repositório remoto + token do usuário (não configurado neste ambiente). |

## O que o patch faz (e o que NÃO faz)

**Faz:**
- Detecta se o APK alvo embeda classes PairIP (`com.pairip.licensecheck.LicenseClient`,
  `com.pairip.application.Application`).
- Preserva o PairIP: não modifica, desativa ou remove PairIP.
- Fornece `requirePairipPreserved()` para outros patches do Morphe chamarem antes de
  modificar o app; lança `PatchException` com mensagem clara se PairIP estiver presente.
- Mescla uma extensão DEX (`extensions/extension.mpe`) com `isPairipPresent()` e
  `pairipCompatibilityNotice()` no APK patched.

**Não faz (por regra do projeto):**
- Não desativa, não remove e não contorna mecanismos de autenticação, licenciamento
  ou integridade de terceiros (incluindo o próprio PairIP).

## Árvore do projeto

```
morphe-pairip-compatibility/
├── build.gradle.kts
├── settings.gradle.kts          # aplica plugin software.morphe.patches 2.3.1
├── gradle.properties
├── gradlew, gradle/             # wrapper copiado do morphe-patches-template
├── patches/
│   ├── build.gradle.kts         # módulo de patches (about, D8 desugar, animalsniffer)
│   ├── patches-bundle.json
│   ├── patches-list.json
│   └── src/main/kotlin/
│       ├── app/morphe/pairip/shared/PairipConstants.kt
│       ├── app/morphe/pairip/patch/PairipCompatibilityPatch.kt
│       └── util/PatchListGenerator.kt
├── extensions/
│   ├── proguard-rules.pro
│   └── extension/
│       ├── build.gradle.kts     # namespace app.morphe.pairip.extension
│       └── src/main/java/app/morphe/pairip/extension/ExtensionPatch.java
├── tests/
│   ├── ExtensionPatchTest.java
│   └── PairipDetectionTest.kt
├── docs/
│   ├── INVESTIGATION.md
│   ├── ARCHITECTURE.md
│   └── COMPATIBILITY.md
├── README.md
├── HANDOFF.md
└── .github/workflows/
    ├── release.yml
    └── verify.yml
```

## Próximos passos (requerem ação do usuário)

1. Criar o repositório remoto no GitHub (ex: `USER/morphe-pairip-compatibility`) e
   apontar o remote local: `git remote add origin https://github.com/USER/morphe-pairip-compatibility.git`.
2. Configurar `GITHUB_TOKEN` (e, opcional, `MORPHE_SIGNING_KEY`) para que o
   `semantic-release` consiga publicar a Release e o artefato `.mpp`.
3. Ajustar `patches/build.gradle.kts` (source/author/contact/website) para apontar
   ao repositório real.
4. Rodar `./gradlew :patches:buildAndroid` para validar o build e gerar o `.mpp`.
5. Rodar `./gradlew :patches:test` para executar os testes.
6. Fazer push e criar a Release via GitHub Actions (`workflow_dispatch` ou push).

## Arquivos criados neste projeto

- `README.md`, `HANDOFF.md`, `LICENSE`, `NOTICE`
- `patches/build.gradle.kts`, `patches/patches-bundle.json`, `patches/patches-list.json`
- `patches/src/main/kotlin/app/morphe/pairip/...` (patch, constants, fingerprints logic)
- `patches/src/main/kotlin/util/PatchListGenerator.kt`
- `extensions/extension/...` (ExtensionPatch.java)
- `tests/ExtensionPatchTest.java`, `tests/PairipDetectionTest.kt`
- `docs/INVESTIGATION.md`, `docs/ARCHITECTURE.md`, `docs/COMPATIBILITY.md`
- `.github/workflows/release.yml`, `.github/workflows/verify.yml`
- `gradle/`, `gradlew`, `gradle.properties` (wrapper + config)
