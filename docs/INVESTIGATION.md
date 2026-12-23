# Investigação — Morphe Patcher

Fontes examinadas (repositórios oficiais do MorpheApp):

- `MorpheApp/morphe-manager` — app Android que aplica patches.
- `MorpheApp/morphe-patcher` — biblioteca/motor de patches (fonte da verdade).
- `MorpheApp/morphe-documentation` — documentação de uso e desenvolvimento.
- `MorpheApp/morphe-patches-template` — template de repositório de patches (base deste projeto).

## Como o Morphe Patcher funciona

- É construído sobre **Smali** (manipulação de bytecode Dalvik) e **ARSCLib** (recursos).
- Recebe uma lista de patches e os aplica a um APK, devolvendo os componentes
  modificados (dex files e resources) que podem ser reempacotados em um novo APK.
- Carrega patches de arquivos **MPP** (JAR ou container DEX) via
  `loadPatchesFromJar(setOf(File("patches.mpp")))`.
- A API de entrada é `Patcher(PatcherConfig(apkFile = ...))`; patches são adicionados com
  `patcher += patches` e executados com `patcher()` (corrotina, emite `PatchResult` por patch).

## Anatomia de um patch

- Declarado com a função `patch { ... }`; ponto de entrada `execute { ... }`.
- `compatibleWith(Compatibility(...))` declara pacote/versões alvo (sem ele, o patch é
  compatível com qualquer pacote).
- `dependsOn(outroPatch)` executa dependências primeiro.
- `extendWith("arquivo.mpe")` mescla um DEX pré-compilado no app antes de executar o patch.
- Fingerprints (`Fingerprint(...)`) localizam métodos por atributos (classe, nome, tipo de
  retorno, parâmetros, filtros de instrução) para modificar bytecode de forma robusta à
  ofuscação.

## Formato .mpp

- O arquivo `.mpp` é um container JAR/DEX que contém os patches compilados.
- Gerado pela tarefa `:patches:buildAndroid` do plugin `software.morphe.patches`.
- `patches-build.gradle.kts` gera também `patches-list.json` (metadados para o Morphe
  Manager) via `generatePatchesList`.

## Relevância para PairIP

- O PairIP aparece em apps como classes `com.pairip.*` (ex: `com.pairip.licensecheck.LicenseClient`,
  `com.pairip.application.Application`).
- Nenhuma API do Morphe desativa ou remove proteções de terceiros. Um patch de
  compatibilidade deve **detectar** o PairIP e **preservá-lo**, lançando `PatchException`
  com mensagem clara quando uma operação não suportada (ex: desativar PairIP) for
  solicitada — o que este projeto implementa.
