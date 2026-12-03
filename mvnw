#!/bin/sh
set -eu
versao=3.9.11
diretorio="${MAVEN_USER_HOME:-$HOME/.m2}/wrapper/apache-maven-$versao"
if [ ! -x "$diretorio/bin/mvn" ]; then
    temporario=$(mktemp -d)
    trap 'rm -rf "$temporario"' EXIT HUP INT TERM
    curl -fsSL "https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/$versao/apache-maven-$versao-bin.zip" -o "$temporario/maven.zip"
    unzip -q "$temporario/maven.zip" -d "$temporario"
    mkdir -p "$(dirname "$diretorio")"
    mv "$temporario/apache-maven-$versao" "$diretorio"
fi
exec "$diretorio/bin/mvn" "$@"
