package main

import "fmt"

func main() {
    var m, n int
    fmt.Scan(&m, &n)
    if m >= 8 {
        fmt.Println("satisfactory")
    } else {
        fmt.Println("unsatisfactory")
    }
}