package battleship

var pole = MutableList(11) { MutableList(11) { "~" } }


fun view(list: MutableList<MutableList<String>>){
    for (n in 0..10){
        for (k in 0..10){
            print("${list[n][k]} ")
        }
        println()
    }
}


fun postr(x1: Int, x2: Int, y1: Int, y2: Int) {
    if (x1 == y1) {
        val start = minOf(x2, y2)
        val end = maxOf(x2, y2)
        for (n in start..end) {
            pole[x1][n] = "O"
        }
    }
    if (x2 == y2) {
        val start = minOf(x1, y1)
        val end = maxOf(x1, y1)
        for (n in start..end) {
            pole[n][x2] = "O"
        }
    }
}


fun main() {
    for (n in 1..10) pole[0][n] = n.toString()
    for (n in 1..10) pole[n][0] = ('A' + n - 1).toString()
    view(pole)

    val text = arrayOf(
        "Enter the coordinates of the Destroyer (2 cells):",
        "Enter the coordinates of the Cruiser (3 cells):",
        "Enter the coordinates of the Submarine (3 cells):",
        "Enter the coordinates of the Battleship (4 cells):",
        "Enter the coordinates of the Aircraft Carrier (5 cells):"
    )

    val lenghts = arrayOf(2,3,3,4,5)

    for (i in 5 downTo 1) {
        println(text[i - 1])

        while (true) {
            val input = readLine()
            val (x, y) = input!!.split(" ")
            val x1 = x.get(0).code - 64
            val x2 = x.substring(1).toInt()
            val y1 = y.get(0).code - 64
            val y2 = y.substring(1).toInt()

            val length = if (x1 == y1) {
                kotlin.math.abs(x2 - y2) + 1
            } else {
                kotlin.math.abs(x1 - y1) + 1
            }

            if (length != lenghts[i-1]) {
                println("Error! Wrong length! Try again:")
                continue
            }
            else {
                postr(x1,x2,y1,y2)
                view(pole)
                break
            }
        }
    }

    println("The game starts!")
    view(pole)
    println("Take a shot!")
    while (true){
        val input = readln()
        val x = input.get(0).code - 64
        val y = input.substring(1).toInt()
        if (x >= 11 || y >= 11) {
            println("Error! You entered the wrong coordinates! Try again:")
            continue
        } else {
            if (pole[x][y] == "O") {
                pole[x][y] = "X"
                view(pole)
                println("You hit a ship!")
            } else {
                pole[x][y] = "M"
                view(pole)
                println("You missed!")
            }
            break
        }
    }

}

