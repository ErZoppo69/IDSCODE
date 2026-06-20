#!/bin/bash

# 1. Verifica se il file è stato passato come argomento e se esiste
if [ -z "$1" ] || [ ! -f "$1" ]; then
    echo "Errore: Specifica un file .java valido."
    echo "Uso: $0 NomeFile.java"
    exit 1
fi

# Definiamo il percorso di JavaFX per comodità nello script
FX_PATH="/home/zoppo/Scrivania/IDS/Progetto/javafx-sdk-21.0.11/lib"

# 2. Compilazione
echo "Compilazione di $1 in corso..."
javac --module-path "$FX_PATH" --add-modules javafx.controls "$1"

# Controlla se la compilazione ha avuto successo
if [ $? -ne 0 ]; then
    echo "Errore durante la compilazione."
    exit 1
fi

# 3. Estrazione del nome della classe (rimuove l'estensione .java dal nome del file)
CLASS_NAME=$(basename "$1" .java)

# 4. Esecuzione
echo "Avvio di $CLASS_NAME..."
java --module-path "$FX_PATH" --add-modules javafx.controls "$CLASS_NAME"
