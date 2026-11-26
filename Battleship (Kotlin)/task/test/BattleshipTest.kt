import org.hyperskill.hstest.dynamic.DynamicTest
import org.hyperskill.hstest.exception.outcomes.WrongAnswer
import org.hyperskill.hstest.stage.StageTest
import org.hyperskill.hstest.testcase.CheckResult
import org.hyperskill.hstest.testing.TestedProgram

class BattleshipTest : StageTest<Any>() {

    @DynamicTest
    fun exampleTest(): CheckResult {
        val pr = TestedProgram()
        var output = pr.start().trim()

        if (!output.lowercase().contains("aircraft carrier")) {
            return CheckResult.wrong(
                "After starting the program, request the coordinates of the Aircraft Carrier as follows:\n"
                        + "\"Enter the coordinates of the Aircraft Carrier (5 cells):\""
            )
        }

        output = pr.execute("F3 F7").trim()
        var matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "F3 F7")

        if (!output.lowercase().contains("battleship")) {
            return CheckResult.wrong(
                "After asking for the Aircraft Carrier's coordinates, request the coordinates of the "
                        + "Battleship as follows:\n"
                        + "\"Enter the coordinates of the Battleship (4 cells):\""
            )
        }

        output = pr.execute("A1 D1").trim()
        matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "A1 D1")

        if (!output.lowercase().contains("submarine")) {
            return CheckResult.wrong(
                "After asking for the Battleship's coordinates, request the coordinates of the "
                        + "Submarine as follows:\n"
                        + "\"Enter the coordinates of the Submarine (3 cells):\""
            )
        }

        output = pr.execute("J7 J10").trim()
        if (isGameFieldPrinted(output)) {
            return CheckResult.wrong("Your program should not print a game field if there is an input mistake.")
        }

        output = pr.execute("J10 J8").trim()
        matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "J10 J8")

        if (!output.lowercase().contains("cruiser")) {
            return CheckResult.wrong(
                "After asking for the Submarine's coordinates, request the coordinates of the "
                        + "Cruiser as follows:\n"
                        + "\"Enter the coordinates of the Cruiser (3 cells):\""
            )
        }

        output = pr.execute("B9 D8").trim()
        if (isGameFieldPrinted(output)) {
            return CheckResult.wrong("Your program should not print a game field if there is an input mistake.")
        }

        output = pr.execute("B9 D9").trim()
        matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "B9 D9")

        if (!output.lowercase().contains("destroyer")) {
            return CheckResult.wrong(
                "After asking for the Cruiser's coordinates, request the coordinates of the "
                        + "Destroyer as follows:\n"
                        + "\"Enter the coordinates of the Destroyer (2 cells):\""
            )
        }

        output = pr.execute("E6 D6").trim()
        if (isGameFieldPrinted(output)) {
            return CheckResult.wrong(
                "Your program should not print a game field if there is an input mistake. (Too close to another ship)"
            )
        }

        if (!output.lowercase().contains("error")) {
            return CheckResult.wrong(
                "Your program should report an error if there is an input mistake. (Too close to another ship)"
            )
        }

        output = pr.execute("I2 J2").trim()
        matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "I2 J2")

        if (!output.contains("starts")) {
            return CheckResult.wrong(
                "After entering the coordinates of all ships you should print:\n"
                        + "\"The game starts!\""
            )
        }

        output = pr.execute("A1")
        checkShot(getFieldMatrix(output), "A1", output)

        return CheckResult.correct()
    }

    @DynamicTest
    fun test1(): CheckResult {
        val pr = TestedProgram()
        var output = pr.start().trim()

        if (!output.lowercase().contains("aircraft carrier")) {
            return CheckResult.wrong(
                "After starting the program, request the coordinates of the Aircraft Carrier as follows:\n"
                        + "\"Enter the coordinates of the Aircraft Carrier (5 cells):\""
            )
        }

        output = pr.execute("J3 J7").trim()
        var matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "J3 J7")

        if (!output.lowercase().contains("battleship")) {
            return CheckResult.wrong(
                "After asking for the Aircraft Carrier's coordinates, request the coordinates of the "
                        + "Battleship as follows:\n"
                        + "\"Enter the coordinates of the Battleship (4 cells):\""
            )
        }

        output = pr.execute("C8 B8")
        if (isGameFieldPrinted(output)) {
            return CheckResult.wrong(
                "Your program should not print a game field if there is an input mistake. (Incorrect length of the ship)"
            )
        }

        if (!output.lowercase().contains("error")) {
            return CheckResult.wrong(
                "Your program should report an error if there is an input mistake. (Incorrect length of the ship)"
            )
        }

        output = pr.execute("C8 F8").trim()
        matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "C8 F8")

        if (!output.lowercase().contains("submarine")) {
            return CheckResult.wrong(
                "After asking for the Battleship's coordinates, request the coordinates of the "
                        + "Submarine as follows:\n"
                        + "\"Enter the coordinates of the Submarine (3 cells):\""
            )
        }

        output = pr.execute("A1 C2").trim()
        if (isGameFieldPrinted(output) || !output.lowercase().contains("error")) {
            return CheckResult.wrong("Your program should not print a game field if there is an input mistake.")
        }

        output = pr.execute("A1 C1").trim()
        matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "A1 C1")

        if (!output.lowercase().contains("cruiser")) {
            return CheckResult.wrong(
                "After asking for the Submarine's coordinates, request the coordinates of the "
                        + "Cruiser as follows:\n"
                        + "\"Enter the coordinates of the Cruiser (3 cells):\""
            )
        }

        output = pr.execute("H1 H3").trim()
        matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "H1 H3")

        if (!output.lowercase().contains("destroyer")) {
            return CheckResult.wrong(
                "After asking for the Cruiser's coordinates, request the coordinates of the "
                        + "Destroyer as follows:\n"
                        + "\"Enter the coordinates of the Destroyer (2 cells):\""
            )
        }

        output = pr.execute("G2 E2").trim()
        if (isGameFieldPrinted(output)) {
            return CheckResult.wrong(
                "Your program should not print a game field if there is an input mistake. (Too close to another ship)"
            )
        }

        output = pr.execute("B5 C5").trim()
        matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "B5 C5")

        if (!output.contains("starts")) {
            return CheckResult.wrong(
                "After entering the coordinates of all ships you should print:\n"
                        + "\"The game starts!\""
            )
        }

        output = pr.execute("M1")
        if (isGameFieldPrinted(output)) {
            return CheckResult.wrong("Your program should not print a game field if there is an input mistake.")
        }

        output = pr.execute("A11")
        if (isGameFieldPrinted(output)) {
            return CheckResult.wrong("Your program should not print a game field if there is an input mistake.")
        }

        output = pr.execute("E4")
        checkMissing(getFieldMatrix(output), "E4", output)

        return CheckResult.correct()
    }

    @DynamicTest
    fun test2(): CheckResult {
        val pr = TestedProgram()
        var output = pr.start().trim()

        if (!output.lowercase().contains("aircraft carrier")) {
            return CheckResult.wrong(
                "After starting the program, request the coordinates of the Aircraft Carrier as follows:\n"
                        + "\"Enter the coordinates of the Aircraft Carrier (5 cells):\""
            )
        }

        output = pr.execute("J3 J7").trim()
        var matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "J3 J7")

        if (!output.lowercase().contains("battleship")) {
            return CheckResult.wrong(
                "After asking for the Aircraft Carrier's coordinates, request the coordinates of the "
                        + "Battleship as follows:\n"
                        + "\"Enter the coordinates of the Battleship (4 cells):\""
            )
        }

        output = pr.execute("C8 B8")
        if (isGameFieldPrinted(output)) {
            return CheckResult.wrong(
                "Your program should not print a game field if there is an input mistake. (Incorrect length of the ship)"
            )
        }

        output = pr.execute("C8 F8").trim()
        matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "C8 F8")

        if (!output.lowercase().contains("submarine")) {
            return CheckResult.wrong(
                "After asking for the Battleship's coordinates, request the coordinates of the "
                        + "Submarine as follows:\n"
                        + "\"Enter the coordinates of the Submarine (3 cells):\""
            )
        }

        output = pr.execute("A1 C2").trim()
        if (isGameFieldPrinted(output)) {
            return CheckResult.wrong("Your program should not print a game field if there is an input mistake.")
        }

        output = pr.execute("A1 C1").trim()
        matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "A1 C1")

        if (!output.lowercase().contains("cruiser")) {
            return CheckResult.wrong(
                "After asking for the Submarine's coordinates, request the coordinates of the "
                        + "Cruiser as follows:\n"
                        + "\"Enter the coordinates of the Cruiser (3 cells):\""
            )
        }

        output = pr.execute("H1 H3").trim()
        matrix = getFieldMatrix(output)
        findShipByCoordinates(matrix, "H1 H3")

        if (!output.lowercase().contains("destroyer")) {
            return CheckResult.wrong(
                "After asking for the Cruiser's coordinates, request the coordinates of the "
                        + "Destroyer as follows:\n"
                        + "\"Enter the coordinates of the Destroyer (2 cells):\""
            )
        }

        output = pr.execute("G2 E2").trim()
        if (isGameFieldPrinted(output)) {
            return CheckResult.wrong(
                "Your program should not print a game field if there is an input mistake. (Too close to another ship)"
            )
        }

        output = pr.execute("E5 F5").trim()
        findShipByCoordinates(getFieldMatrix(output), "E5 F5")

        if (!output.contains("starts")) {
            return CheckResult.wrong(
                "After entering the coordinates of all ships you should print:\n"
                        + "\"The game starts!\""
            )
        }

        output = pr.execute("E8")
        checkShot(getFieldMatrix(output), "E8", output)

        return CheckResult.correct()
    }

    private fun findShipByCoordinates(matrix: Array<Array<String>>, coordinates: String) {
        val coordinatesInt = parseCoordinates(coordinates)

        if (coordinatesInt[0] > coordinatesInt[2]) {
            val swap = coordinatesInt[0]
            coordinatesInt[0] = coordinatesInt[2]
            coordinatesInt[2] = swap
        } else if (coordinatesInt[1] > coordinatesInt[3]) {
            val swap = coordinatesInt[1]
            coordinatesInt[1] = coordinatesInt[3]
            coordinatesInt[3] = swap
        }

        if (coordinatesInt[0] == coordinatesInt[2]) {
            val cord = coordinatesInt[0]
            for (i in coordinatesInt[1]..coordinatesInt[3]) {
                val cell = matrix[cord][i].lowercase()
                if (cell != "x" && cell != "o") {
                    throw WrongAnswer("The ship's cells were not found at the coordinates \"$coordinates\"")
                }
            }
        } else {
            val cord = coordinatesInt[1]
            for (i in coordinatesInt[0]..coordinatesInt[2]) {
                val cell = matrix[i][cord].lowercase()
                if (cell != "x" && cell != "o") {
                    throw WrongAnswer("The ship's cells were not found at the \"$coordinates\"")
                }
            }
        }
    }

    private fun checkShot(matrix: Array<Array<String>>, coordinate: String, output: String) {
        val parsedCoordinate = IntArray(2)
        parsedCoordinate[0] = charToInt(coordinate.lowercase().substring(0, 1))
        parsedCoordinate[1] = coordinate.substring(1).toInt() - 1

        if (!output.lowercase().contains("hit")) {
            throw WrongAnswer(
                "Your program reacted unpredictably to a hit.\n"
                        + "You should print \"You hit a ship!\"."
            )
        }

        if (output.lowercase().contains("missed")) {
            throw WrongAnswer(
                "Seems like your program prints both \"hit\" and \"missed\".\n"
                        + "You should print only \"You hit a ship!\"."
            )
        }

        if (!matrix[parsedCoordinate[0]][parsedCoordinate[1]].lowercase().contains("x")) {
            throw WrongAnswer("You should print \"X\" in coordinates where you hit the ship.")
        }
    }

    private fun checkMissing(matrix: Array<Array<String>>, coordinate: String, output: String) {
        val parsedCoordinate = IntArray(2)
        parsedCoordinate[0] = charToInt(coordinate.lowercase().substring(0, 1))
        parsedCoordinate[1] = coordinate.substring(1).toInt() - 1

        if (!output.lowercase().contains("missed")) {
            throw WrongAnswer(
                "Your program reacted unpredictably to a miss.\n"
                        + "You should print \"You missed!\"."
            )
        }

        if (output.lowercase().contains("hit")) {
            throw WrongAnswer(
                "Seems like your program prints both \"hit\" and \"missed\".\n"
                        + "You should print only \"You missed!\"."
            )
        }

        if (!matrix[parsedCoordinate[0]][parsedCoordinate[1]].lowercase().contains("m")) {
            throw WrongAnswer("You should print \"M\" in coordinates where you missed.")
        }
    }

    private fun parseCoordinates(coordinatesString: String): IntArray {
        val splitCoords = coordinatesString.split(" ")
        val parsedCoordinates = IntArray(4)

        parsedCoordinates[0] = charToInt(splitCoords[0].substring(0, 1))
        parsedCoordinates[1] = splitCoords[0].substring(1).toInt() - 1
        parsedCoordinates[2] = charToInt(splitCoords[1].substring(0, 1))
        parsedCoordinates[3] = splitCoords[1].substring(1).toInt() - 1

        return parsedCoordinates
    }

    private fun charToInt(charCoordinate: String): Int {
        val character = charCoordinate.lowercase()[0]
        return character - 'a'
    }

    private fun getFieldMatrix(output: String): Array<Array<String>> {
        val cantParseException = WrongAnswer("Can't parse the game field\nMake sure you print it like in examples!")

        val splitOutput = output.lines()
        val matrix = Array(10) { Array(10) { "" } }

        try {
            var index = 0
            while (!(splitOutput[index].contains("1")
                        && splitOutput[index].contains("2")
                        && splitOutput[index].contains("10"))
            ) {
                index++
                if (index > 1000) {
                    throw cantParseException
                }
            }
            index++

            for (i in 0 until 10) {
                val temp = splitOutput[index].substring(2).trim()
                if (temp.isBlank()) {
                    throw cantParseException
                }
                val splitLine = temp.split(" ").toTypedArray()
                if (splitLine.size != 10) {
                    throw cantParseException
                }
                matrix[i] = splitLine
                index++
            }
        } catch (_: IndexOutOfBoundsException) {
            throw cantParseException
        }

        return matrix
    }

    private fun isGameFieldPrinted(output: String): Boolean =
        output.contains("1") && output.contains("2") && output.contains("10")
}
