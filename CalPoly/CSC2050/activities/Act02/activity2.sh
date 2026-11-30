#!/bin/bash

if [ "$#" -ne 1 ]; then
	echo "Error: Exactly one argument is expected."
	exit 1
fi

FILE="$1"

if [ ! -f "$FILE" ]; then
    echo "Error: File '$FILE' does not exist."
    exit 1
fi

if [ "$FILE" != *.c ]; then
    echo "Error: '$FILE' is not a .c file."
    exit 1
fi

OWNER=$(ls -l "$FILE" | awk '{print $3}')
MONTH=$(ls -l "$FILE" | awk '{print $7}')
DAY=$(ls -l "$FILE" | awk '{print $8}')
TIME=$(ls -l "$FILE" | awk '{print $9}')

TEMP_FILE=$(mktemp)

echo "/**
 * File Name: $FILE
 * Owner: $OWNER
 * Last Modified On: $MONTH $DAY $TIME
 */" >> "$TEMP_FILE"


cat "$FILE" >> "$TEMP_FILE"

mv "$TEMP_FILE" "$FILE"

echo "Header added succesfully"

