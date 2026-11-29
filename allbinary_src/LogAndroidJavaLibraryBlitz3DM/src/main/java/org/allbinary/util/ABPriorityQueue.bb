; jpackage org.allbinary.util
; jclass ABPriorityQueue extends PriorityQueue
Global ABPriorityQueue__sinit% = 0
Function ABPriorityQueue__clinit%()
    If (ABPriorityQueue__sinit <> 0) Then
        Return 0
    EndIf
    ABPriorityQueue__sinit = 1
    PriorityQueue__clinit()
    Return 0
    Return 0
End Function
Function ABPriorityQueue__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABPriorityQueue__init_0%(this%)
    PriorityQueue__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABPriorityQueue__initFields(this)
    Return 0
End Function
Function ABPriorityQueue__new_0%()
    Local this%
    ABPriorityQueue__clinit()
    this = jnew(jcid_ABPriorityQueue, jsize_ABPriorityQueue)
    ABPriorityQueue__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

