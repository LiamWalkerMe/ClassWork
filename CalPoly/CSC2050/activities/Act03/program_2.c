#include <stdio.h>

void start() {}
void pause() {}

void function_a(int input)
{
   int function_a_local = input;
}

int function_b(int input)
{
   int function_b_local;

   function_b_local = input;

   pause();

   return function_b_local;
}

int main(void)
{
   int a = 357;
   int b = 0;

   start();
   function_a(a);
   function_b(b);

   return 0;
}
