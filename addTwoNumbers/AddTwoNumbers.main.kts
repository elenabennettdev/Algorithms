fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {

    var carry = 0
    var pointer1 = l1
    var pointer2 = l2
    val dummyHead = ListNode(0)
    var currentNode = dummyHead

    while (pointer1 != null || pointer2 != null || carry != 0) {
        val digit1 = pointer1?.value ?: 0
        val digit2 = pointer2?.value ?: 0
        val sum = digit1 + digit2 + carry

        carry = sum / 10
        currentNode.next = ListNode(sum % 10)
        currentNode = currentNode.next!!


        pointer1 = pointer1?.next
        pointer2 = pointer2?.next
    }

    return dummyHead.next
}

class ListNode(var value: Int) {
    var next: ListNode? = null
}

fun main() {
    // ساخت لیست اول: 342 -> [2,4,3]
    val number1 = ListNode(2)
    number1.next = ListNode(4)
    number1.next!!.next = ListNode(3)

    // ساخت لیست دوم: 465 -> [5,6,4]
    val number2 = ListNode(5)
    number2.next = ListNode(6)
    number2.next!!.next = ListNode(4)

    // فراخوانی تابع
    val result = addTwoNumbers(number1, number2)

    // چاپ خروجی
    var current = result
    print("Output: [")
    while (current != null) {
        print(current.value)
        current = current.next
        if (current != null) print(",")
    }
    println("]")
}

println(main())











