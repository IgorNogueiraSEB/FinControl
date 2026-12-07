# Bolso & B3 (React Native + Expo)

Esta pasta contém o fluxo de build do Bolso & B3, aplicativo independente do FinControl nativo já existente neste repositório.

## Passo necessário: adicionar o código-fonte

**O ZIP original ainda não foi enviado para o GitHub**. O conector permite editar arquivos de texto, mas não anexar diretamente o ZIP binário que foi criado nesta conversa.

1. Baixe o arquivo `bolso-b3-android-v1.zip` na conversa do ChatGPT.
2. Abra https://github.com/IgorNogueiraSEB/FinControl/upload/main/mobile/bolso-b3
3. Arraste o ZIP para a página, mantendo **exatamente** o nome `bolso-b3-android-v1.zip`.
4. Clique em **Commit changes**.

O commit do ZIP iniciará automaticamente o GitHub Actions **Bolso B3 | Gerar APK Android**.

## Como instalar

1. Abra https://github.com/IgorNogueiraSEB/FinControl/actions/workflows/bolso-b3-apk.yml
2. Escolha uma execução com marca verde (concluída com sucesso).
3. Em **Artifacts**, baixe **Bolso-B3-APK**.
4. Extraia o ZIP do artifact e instale `Bolso-B3.apk` no Android.

O build usa Node 22, JDK 17, Expo prebuild e Gradle assembleRelease; baixa as dependências durante o workflow. A compilação ainda não foi validada num dispositivo real e pode precisar de ajustes após o primeiro envio do ZIP.

## Privacidade

Não publique tokens da brapi, dados de contas ou backups pessoais no repositório (ele é público). O app registra os dados no próprio aparelho, portanto faça backup antes de limpar dados ou reinstalar.

A versão Android nativa FinControl, na raiz do repositório, possui um fluxo independente `android.yml`.
