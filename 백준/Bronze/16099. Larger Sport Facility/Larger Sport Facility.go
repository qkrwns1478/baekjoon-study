package main
import "fmt"

func main() {
    var t int
    fmt.Scan(&t)
    for i := 0; i < t; i++ {
        var lt, wt, le, we int
        fmt.Scan(&lt, &wt, &le, &we)
        at := lt * wt
        ae := le * we
        if at > ae {
            fmt.Println("TelecomParisTech")
        } else if at < ae {
            fmt.Println("Eurecom")
        } else {
            fmt.Println("Tie")
        }
    }
}