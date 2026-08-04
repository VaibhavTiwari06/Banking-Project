function fib(A : number) : number {
    if(A <= 1) {
        return 1 ;
    }
    let n = fib(A-1) + fib(A-2);
    console.log(n)
    return n;
}

fib(10);