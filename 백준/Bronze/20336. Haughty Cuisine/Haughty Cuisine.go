package main

import (
    "bufio"
    "fmt"
    "os"
)

func main() {
    br := bufio.NewReader(os.Stdin)
    bw := bufio.NewWriter(os.Stdout)
    defer bw.Flush()
    var n, d int
    fmt.Fscan(br, &n, &d)
    fmt.Fprintln(bw, d)
    for i := 0; i < d; i++ {
        var s string
        fmt.Fscan(br, &s)
        fmt.Fprintln(bw, s)
    }
}