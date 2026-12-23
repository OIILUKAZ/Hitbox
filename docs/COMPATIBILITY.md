# Compatibilidade com PairIP

## O que este patch faz com o PairIP

- **Detecta** a presença de classes PairIP no APK alvo (LicenseClient e Application).
- **Preserva** o PairIP integralmente: não desativa, não remove e não contorna o PairIP.
- **Não interfere** em autenticação, licenciamento ou integridade de terceiros.

## O que não é suportado

- Desativar, remover ou modificar classes PairIP. Se outra operação tentar isso, o patch
  lança `PatchException` com mensagem clara via `requirePairipPreserved()`.

## Condições de incompatibilidade identificadas

| Condição | Comportamento do patch |
|----------|------------------------|
| APK com classes `com.pairip.*` | Detectado; PairIP preservado; patch é no-op de compatibilidade. |
| APK sem classes PairIP | Detectado como ausente; nada a fazer. |
| Outro patch tenta modificar PairIP | `requirePairipPreserved()` lança `PatchException` com mensagem clara. |

## Versões do Android

- Declarado com `formFactor = MOBILE`, `minSdk` não restrito (qualquer SDK).
- Compilado para API Android 26+ (mínimo do Morphe patches plugin).

## Limitações conhecidas

- O patch é universal (sem `packageName` fixo) porque o PairIP é embarcado em muitos apps
  diferentes; não há um único pacote alvo.
- A detecção é feita em tempo de build (patch), não impede modificações feitas por outros
  patches que não chamem `requirePairipPreserved()`.
