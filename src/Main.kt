import org.nocrala.tools.texttablefmt.BorderStyle
import org.nocrala.tools.texttablefmt.ShownBorders
import org.nocrala.tools.texttablefmt.Table
import kotlin.math.roundToLong

fun main() {
    //step1
    val productNames = mutableListOf<String>(
        "Laptop",
        "Mouse",
        "Keyboard",
        "Monitor",
        "Webcam",
        "Wireless Charger",
        "USB Hub",
        "Headphones",
        "External Hard Drive",
        "Smartphone",
        "Tablet",
        "Bluetooth Speaker",
        "Printer",
        "Graphics Card",
        "Desk Lamp",
        "Office Chair",
        "Microphone"
    )
    val productPrices = mutableListOf<Double>(
        999.99,
        25.50,
        45.40,
        189.99,
        49.99,
        29.99,
        15.00,
        89.99,
        79.50,
        699.99,
        399.99,
        59.99,
        149.99,
        349.99,
        24.99,
        129.99,
        25.99
    )
    var isMenuOpen = false;
    var askBuyMore = false;
    val shoppingCart: MutableList<String> = mutableListOf();
    var totalCost = 0.0;
    var finalCost: Double;
    //step2
    val table = Table(3, BorderStyle.UNICODE_ROUND_BOX_WIDE, ShownBorders.ALL)
    table.setColumnWidth(0, 3, 10)
    table.setColumnWidth(1, 10, 20)
    table.setColumnWidth(2, 5, 10)
    println("====| Welcome to My shop|====")
    listOf("ID", "Product Name", "Quantity").forEach { header ->
        table.addCell(header)
    }
    for((index, value) in productNames.withIndex()) {
        table.addCell((index +1).toString())
        table.addCell(value)
        table.addCell(productPrices[index].toString())
    }
    println(table.render())
    //step3
    do {
        print("Enter name of product you want to buy: ")
        val productName: String = readln().lowercase().trim()
        if (productName.isBlank() ||
            productNames.none { it.lowercase().equals(productName, ignoreCase = true) }) {
            println("❌ Invalid Product Name Cannot Blank! Please enter a valid product name.")
            isMenuOpen = true
        } else {
            if(shoppingCart.any { it.lowercase().equals(productName, ignoreCase = true) }) {
                println("Product already exists!")
                isMenuOpen = true
            }else{
                for (name in productNames) {
                    if (name.lowercase() == productName) {
                        shoppingCart.add(name)
                    }
                }
                do {
                    print("Do you want to buy more? (Y/N): ")
                    val buyMore: String = readln().lowercase().trim()
                    if (buyMore !in listOf("y", "n")) {
                        println("❌Cannot be Blank. Invalid Please Type Y or N")
                        askBuyMore = true
                    }else{
                        if(buyMore.equals("y", ignoreCase = true)) {
                            isMenuOpen = true
                            askBuyMore = false
                        }else{
                            isMenuOpen = false
                            val t = Table(3, BorderStyle.UNICODE_ROUND_BOX_WIDE, ShownBorders.ALL)
                            t.setColumnWidth(0, 3, 10)
                            t.setColumnWidth(1, 10, 20)
                            t.setColumnWidth(2, 5, 10)

                            println("\n====|      Your Cart    |====")
                            listOf("ID", "Product Name", "Price").forEach { header ->
                                t.addCell(header)
                            }

                            for ((index, value) in shoppingCart.withIndex()) {
                                t.addCell((index + 1).toString())
                                t.addCell(value)
                                for ((i, product) in productNames.withIndex()) {
                                    if (product == value) {
                                        t.addCell("\$%.2f".format(productPrices[i]))
                                    }
                                }
                            }

                            println(t.render())

                            // Step 4: Calculate initial total
                            for ((i, value) in productNames.withIndex()) {
                                if (shoppingCart.contains(value)) {
                                    totalCost += productPrices[i]
                                }
                            }
                            finalCost = totalCost
                            println("💵 Total Price: \$%.2f".format(finalCost))
                            // Step 5: Combo discounts
                            val hasLaptopMouse = shoppingCart.contains("Laptop") && shoppingCart.contains("Mouse")
                            val hasHeadphonesMic = shoppingCart.contains("Headphones") && shoppingCart.contains("Microphone")
                            if (hasLaptopMouse && !hasHeadphonesMic) {
                                println("======================================")
                                println("🎁 Combo Applied: Laptop + Mouse (8% off Mouse)")
                                for ((index, value) in shoppingCart.withIndex()) {
                                    if (value == "Mouse") {
                                        finalCost -= (productPrices[index] * 0.08)
                                    }
                                }
                                println(">> Total after Combo Discount: \$%.2f".format(finalCost))
                            } else if (!hasLaptopMouse && hasHeadphonesMic) {
                                println("======================================")
                                println("🎁 Combo Applied: Headphones + Microphone (Save \$10)")
                                finalCost -= 10
                                println(">> Total after Combo Discount: \$%.2f".format(finalCost))

                            } else if (hasLaptopMouse && hasHeadphonesMic) {
                                println("======================================")
                                println("🎁 Combo Applied: Laptop + Mouse (8% off Mouse)")
                                for ((index, value) in shoppingCart.withIndex()) {
                                    if (value == "Mouse") {
                                        finalCost -= (productPrices[index] * 0.08)
                                    }
                                }
                                println("🎁 Combo Applied: Headphones + Microphone (Save \$10)")
                                finalCost -= 10
                                println("======================================")
                                println(">> Total after Combo Discount: \$%.2f".format(finalCost))
                            }
                            // Final discount based on total
                            if (finalCost > 1500) {
                                println("======================================")
                                println("🎉 Discount: 10% off for total over \$1500")
                                finalCost -= finalCost * 0.10
                            } else if (finalCost > 500) {
                                println("======================================")
                                println("🎉 Discount: 5% off for total over \$500")
                                finalCost -= finalCost * 0.05
                            } else {
                                println("======================================")
                                println("ℹ️ No additional discount applied")
                            }
                            println("======================================")
                            println("🧾 Final Total: \$%.4f".format(finalCost))
                            println("======================================")
                        }
                    }
                }while(askBuyMore);
            }
        }
    } while (isMenuOpen)
}
