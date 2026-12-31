#include <stdio.h>

int missing_c_function(int value) {
    return value;
}

int main(void) {
    int type_error = 0;                      /* 1: incompatible initializer fixed */
    int missing_symbol = 0;                  /* 2: undeclared identifier fixed */
    int duplicate = 1;
    int duplicate_var = 2;                   /* 3: duplicate definition fixed */
    int value = 0;                           /* 4: missing expression fixed */
    return missing_c_function(value);        /* 5: missing function fixed */
}
