// stack_diagram_example.c

void start() {}
void pause() {}

void function2(int z) {
    int w = z + 1;
    z = z - 1;
    w++;
}

void function3(int *q) {
    *q = 0;
}

int function1(int x, int y) {
    function2(x);
    function3(&y);
    return x + y;
}

int main()
{
    int a = 0;

    start(); // Start diagram here. This function is not included in the diagram.
    
    a = function1(a, 2);

    pause(); // End diagram here. This function is not included in the diagram.

    return 0;
}
