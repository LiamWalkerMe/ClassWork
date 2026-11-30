#include <stdio.h>

void start() {}
void pause() {}

void function(int input)
{
   int function_local = input;

   pause();
}

int main(void)
{
   int a = 357;
   int b = 0;

   start();

   function(a);

   return 0;
}
