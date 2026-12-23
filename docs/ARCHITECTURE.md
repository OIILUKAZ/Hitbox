# Arquitetura — Morphe PairIP Compatibility

## Componentes

### 1. Patch principal (`pairipCompatibilityPatch`)
- Local: `patches/src/main/kotlin/app/morphe/pairip/patch/PairipCompatibilityPatch.kt`.
- Detecta se o APK alvo embeda classes PairIP via `classDefByOrNull(...)`.
- Se PairIP estiver presente: não faz modificações (compatibilidade no-op em relação ao PairIP).
- Se não estiver: nada a fazer.
- Declarado com `compatibleWith(COMPATIBILITY_PAIRIP)` — universal (qualquer app).

### 2. Guarda de preservação (`requirePairipPreserved`)
- Mesma fonte do patch principal.
- Função de nível de arquivo que lança `PatchException` com mensagem clara se PairIP estiver
  presente e outra operação tentar modificá-lo.
- Outros patches do Morphe devem chamá-la dentro de seu `execute` block antes de modificar
  o app, evitando conflitos com o PairIP.

### 3. Extensão DEX (`extensions/extension.mpe`)
- Local: `extensions/extension/src/main/java/app/morphe/pairip/extension/ExtensionPatch.java`.
- Mesclada no APK patched pelo plugin Morphe.
- `isPairipPresent()`: verifica em tempo de execução (reflexão `Class.forName`) se classes
  PairIP estão no app patched.
- `pairipCompatibilityNotice()`: aviso legível de que o PairIP é preservado.

## Fluxo de build

```
./gradlew :patches:buildAndroid
```
1. Compila fontes Kotlin/Java dos patches e da extensão.
2. Desugar/D8 do arquivo de patches (classes → DEX).
3. AnimalSniffer: verifica que apenas APIs Android são usadas.
4. Empacota `.mpp` em `patches/build/libs/patches-<version>.mpp`.
5. (release) `generatePatchesList` produz `patches-list.json`.

## Modelo de dependência

- Plugin Gradle: `software.morphe.patches` v2.3.1 (aplicado em `settings.gradle.kts`).
- Versão mínima de API Android: 26.
- JDK: 21.
