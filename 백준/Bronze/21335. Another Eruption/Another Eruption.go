package main
import "fmt"
import "math"

func main() {
    var a float64
    fmt.Scan(&a)
    r := math.Sqrt(a / math.Pi)
    c := 2 * math.Pi * r
    fmt.Printf("%.9f", c)
}