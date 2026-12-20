collectNumbers(scanner, currentIndex, totalNeeded): Validates each token with hasNextDouble(), recurses to currentIndex + 1 until the base case allocates new double[totalNeeded], and assigns numbers[currentIndex] as the call stack unwinds.
multiplyRecursive(numbers, index): Returns 1.0 at numbers.length, then multiplies numbers[index] by the product of the rest of the array.
main: Uses TOTAL_NUMBERS = 5 and prints the resulting product.
