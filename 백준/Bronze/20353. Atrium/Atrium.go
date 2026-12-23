package main

import (
    "fmt"
    "math"
)

func main() {
    var a float64
    fmt.Scan(&a)
    p := math.Sqrt(a)*4
    fmt.Printf("%.8f", p)
}
