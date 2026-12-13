package main

import (
    "fmt"
    "math"
)

func main() {
    var n int64
    fmt.Scan(&n)
    fmt.Println(math.Sqrt(float64(n))*4)
}