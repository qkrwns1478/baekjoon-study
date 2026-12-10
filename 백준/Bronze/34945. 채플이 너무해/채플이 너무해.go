package main

import "fmt"

func main() {
    var x int
    fmt.Scan(&x)

    if x < 6 {
        fmt.Println("Oh My God!")
    } else {
        fmt.Println("Success!")
    }
}