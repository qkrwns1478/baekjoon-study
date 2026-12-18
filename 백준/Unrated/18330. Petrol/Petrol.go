package main

import "fmt"

func main() {
    var n, k, c int
    fmt.Scan(&n, &k)
    q := k + 60
    if n <= q {
        c = n * 1500
    } else {
        c = q * 1500 + (n-q) * 3000
    }
    fmt.Println(c)
}