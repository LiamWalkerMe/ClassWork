#!/usr/bin/env bash

inputs=(1 2 3 4 5) # An Array
outputs=(2 4 6 8 10)

i=0
s=0
while (( i < ${#inputs[@]} )); do # "(())"" are for arithmetic truth tests, "#" is used to count the number of elements given by inputs[@]
  input=${inputs[$i]}
  output=$(python3 double.py "$input")
  if [ "$output" = "${outputs[$i]}" ]; then
    echo "Test: $i, Input: $input, Output: $output, Expected: ${outputs[$i]}, SUCCESS!"
    s=$((s + 1))
  else
    echo "Test: $i, Input: $input, Output: $output, Expected: ${outputs[$i]}, FAILURE!"
  fi
  i=$((i + 1))
done

exit $((i != s)) # 0 if all tests are successful
