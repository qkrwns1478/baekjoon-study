package main

import (
    "fmt"
    "math"
)

func main() {
    var w, h float64
    fmt.Scan(&w, &h)
    d := (w+h) - math.Hypot(w, h)
    fmt.Printf("%.9f", d)
}