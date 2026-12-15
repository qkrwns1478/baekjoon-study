package main

import "fmt"

func main() {
	var a3, a2, a1 int
	var b3, b2, b1 int
	fmt.Scan(&a3, &a2, &a1)
	fmt.Scan(&b3, &b2, &b1)
	scoreA := a3*3 + a2*2 + a1
	scoreB := b3*3 + b2*2 + b1
	if (scoreA > scoreB) {
		fmt.Println("A")
	} else if (scoreA < scoreB) {
		fmt.Println("B")
	} else {
		fmt.Println("T")
	}
}