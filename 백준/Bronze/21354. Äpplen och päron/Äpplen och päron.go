package main
import "fmt"
func main() {
    var a, p int
    fmt.Scan(&a, &p)
    aa := a * 7
    pp := p * 13
    if aa > pp {
        fmt.Println("Axel")
    } else if aa < pp {
        fmt.Println("Petra")
    } else {
        fmt.Println("lika")
    }
}