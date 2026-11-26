#!/usr/bin/env bash
# Verifica os arquivos marcados para commit (git add) em busca de dados pessoais
# ou segredos. Roda sozinho antes de cada commit (instalado como pre-commit hook)
# e também pode ser rodado à mão:  bash scripts/verificar-dados-sensiveis.sh
#
# Se algo for encontrado, o commit é bloqueado e o motivo aparece na tela.
# Para ver o que está marcado:  git diff --cached --name-only

G=/usr/bin/grep
problemas=0

avisar() {
  echo "  ✗ $1"
  problemas=1
}

arquivos=$(git diff --cached --name-only --diff-filter=ACM)
[ -z "$arquivos" ] && exit 0

echo "🔍 Verificando dados sensíveis nos arquivos do commit..."

while IFS= read -r arq; do
  [ -f "$arq" ] || continue
  # O próprio verificador contém os padrões de busca: não analisa a si mesmo
  [ "$arq" = "scripts/verificar-dados-sensiveis.sh" ] && continue

  # Pastas e tipos de arquivo que não deveriam estar no repositório
  case "$arq" in
    .idea/*|*/.idea/*|out/*|*/out/*|*.class|.env|.env.*|*.pem|*.key|*id_rsa*|*id_ed25519*)
      avisar "$arq → este tipo de arquivo não deve ir para o GitHub"
      continue ;;
  esac

  # Arquivos grandes (acima de 5 MB)
  tamanho=$(wc -c < "$arq")
  [ "$tamanho" -gt 5242880 ] && avisar "$arq → arquivo grande ($((tamanho / 1048576)) MB)"

  # Conteúdo do arquivo como ficou no commit
  conteudo=$(git show ":$arq" 2>/dev/null | tr -d '\0')
  # Documentos do LibreOffice/Word são zip: lê o texto e os metadados de dentro
  case "$arq" in
    *.odt|*.ods|*.odp|*.docx|*.xlsx|*.pptx)
      tmp=$(mktemp)
      git show ":$arq" > "$tmp"
      conteudo=$(unzip -p "$tmp" 2>/dev/null | tr -d '\0')
      rm -f "$tmp" ;;
  esac

  checar() {  # $1 = descrição, $2 = padrão
    if printf '%s' "$conteudo" | $G -qiE -- "$2"; then
      avisar "$arq → $1"
    fi
  }

  checar "caminho do seu computador (/home/...)"        '/home/[a-z]'
  checar "e-mail"                                       '[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.(com|br|net|org|io)'
  checar "chave privada"                                '-----BEGIN [A-Z ]*PRIVATE KEY-----'
  checar "token do GitHub"                              '(ghp|gho|ghu|ghs|ghr)_[A-Za-z0-9]{20,}|github_pat_'
  checar "chave de API (AWS/OpenAI/Anthropic/Google)"   'AKIA[0-9A-Z]{16}|sk-[A-Za-z0-9_-]{20,}|AIza[0-9A-Za-z_-]{30,}'
  checar "senha escrita no código"                      '(password|senha|passwd|pwd)[[:space:]]*[:=][[:space:]]*["'"'"'][^"'"'"']{3,}'
  checar "CPF"                                          '[0-9]{3}\.[0-9]{3}\.[0-9]{3}-[0-9]{2}'
  checar "telefone"                                     '\(?[0-9]{2}\)?[[:space:]]?9[0-9]{4}-?[0-9]{4}'
  checar "autor nos metadados do documento"             '<dc:creator>[^<]+|<meta:initial-creator>[^<]+'
done <<< "$arquivos"

if [ "$problemas" -ne 0 ]; then
  echo
  echo "🚫 Commit bloqueado: revise os itens acima."
  echo "   Para tirar um arquivo do commit:  git restore --staged <arquivo>"
  echo "   Se tiver certeza de que é seguro: git commit --no-verify"
  exit 1
fi

echo "✅ Nenhum dado sensível encontrado."
exit 0
