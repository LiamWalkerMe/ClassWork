#include <stdio.h>

void start() {}
void end() {}

void f_1(int f_1_arg)
{
   int f_1_local = f_1_arg;
}

int f_2(int f_2_arg)
{
   int f_2_local;

   f_2_local = f_2_arg;

   end();

   return f_2_local;
}

int main(void)
{
   int first = 111;
   int second = 222;
   int *p = &first;

   start();
   f_1(2050);
   f_2(0);

   return 0;
}
