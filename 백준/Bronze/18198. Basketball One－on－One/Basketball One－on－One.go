package main

import "fmt"

func main() {
    var s string
    fmt.Scan(&s)
    a, b := 0, 0
    for i := 0; i < len(s); i += 2 {
        p := s[i]
        n := int(s[i+1] - '0')
        if p == 'A' {
            a += n
        } else {
            b += n
        }
    }
    if a > b {
        fmt.Println("A")
    } else {
        fmt.Println("B")
    }
}