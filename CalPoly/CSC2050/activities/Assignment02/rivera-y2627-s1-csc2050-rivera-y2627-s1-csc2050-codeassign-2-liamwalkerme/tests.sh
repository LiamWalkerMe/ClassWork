#!/bin/bash

# Check if file exists 
if [ ! -f ./tokenize ]; then
    echo "Error: ./tokenize executable not found. Run 'make' first."
    exit 1
fi

input_files=(Input/input*.txt)
output_files=(Tests/output*.txt)

TEMP_FILE="temp.txt"

for name in "${!input_files[@]}"; do
    input_file="${input_files[$name]}"
    expected_output_file="${output_files[$name]}"

    # Run tokenize program wiht input and save to temp file
    ./tokenize < "$input_file" > "$TEMP_FILE"

    # Compare output with expected output using diff
    if diff -q "$TEMP_FILE" "$expected_output_file" > /dev/null; then
        echo "$(basename "$input_file"): SUCCESS"
    else
        echo "$(basename "$input_file"): FAILED."
        echo "Got:"
        cat "$TEMP_FILE"
        echo ""
        echo "Expected:"
        cat "$expected_output_file"
        echo ""
    fi
done

rm -f "$TEMP_FILE"
