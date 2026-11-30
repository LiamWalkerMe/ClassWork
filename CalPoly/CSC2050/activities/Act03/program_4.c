#include <stdio.h>

void start() {}
void pause() {}

void function()
{
   int a = 0;
   char s1[] = "357";
   int b = 10;
   char *s2 = "357"; // this is different
   int c = 999;

   pause();
}

int main(void)
{
   start();
   function();

   return 0;
}
