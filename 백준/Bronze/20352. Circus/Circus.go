package main

import (
    "fmt"
    "math"
)

func main() {
    var a float64
    fmt.Scan(&a)
    fmt.Printf("%.10f\n", 2 * math.Sqrt(a * math.Pi))
}