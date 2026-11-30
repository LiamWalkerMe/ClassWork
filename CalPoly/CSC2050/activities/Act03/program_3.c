#include <stdio.h>

void start() {}
void pause() {}

void function()
{
   int a = 0;
   int b[5];
   int c = 10;

   for (int i = 0; i < 5; i++) {
      b[i] = i;
   }

   pause();
}

int main(void)
{
   start();
   function();

   return 0;
}
