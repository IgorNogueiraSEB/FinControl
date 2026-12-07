# Bolso & B3 (React Native + Expo)

Aplicativo Android de controle de gastos, cartões, ações e FIIs. Projeto mantido separadamente do app nativo FinControl existente neste repositório.

## Código-fonte

O pacote `mobile/bolso-b3-source.tar.xz` contém o código completo desta versão (arquivos TypeScript/JavaScript, testes e configurações Expo). Para extrair no Linux/macOS:

```bash
mkdir -p bolso-b3
tar -xJf mobile/bolso-b3-source.tar.xz -C bolso-b3
cd bolso-b3
npm install
npm test
```

## Gerar e baixar o APK pelo GitHub

1. Abra a aba **Actions** deste repositório.
2. Escolha **Bolso B3 | Gerar APK Android**.
3. Clique em **Run workflow** e selecione `main` (ou aguarde a execução automática quando o código for atualizado).
4. Ao concluir com sucesso, abra a execução e baixe o artefato **Bolso-B3-APK**.
5. Extraia o ZIP baixado e instale o arquivo `.apk` no celular Android, permitindo instalação por esta fonte quando solicitado.

O APK é compilado em **release**, inclui o código JavaScript e funciona sem o servidor Expo Go. Para teste pessoal, é assinado com a chave de debug gerada pelo template Android do Expo. **Não é assinatura de produção**: versões geradas com chaves diferentes poderão exigir reinstalação; faça backup dos dados antes de reinstalar.

**Privacidade:** não inclua informações financeiras pessoais nem tokens API nos commits. O app salva dados localmente e o token da brapi é configurado no próprio aparelho.

Compilação CI dependente dos serviços do GitHub, Android SDK e registries npm. O sucesso não está garantido até a conclusão do workflow.
