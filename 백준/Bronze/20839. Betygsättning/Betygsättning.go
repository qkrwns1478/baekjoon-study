package main

import "fmt"

func main() {
    var x, y, z, xx, yy, zz int
    fmt.Scan(&x, &y, &z)
    fmt.Scan(&xx, &yy, &zz)
    if xx >= x && yy >= y && zz >= z {
        fmt.Println("A")
    } else if xx*2 >= x && yy >= y && zz >= z {
        fmt.Println("B")
    } else if yy >= y && zz >= z {
        fmt.Println("C")
    } else if yy*2 >= y && zz >= z {
        fmt.Println("D")
    } else {
        fmt.Println("E")
    }
}