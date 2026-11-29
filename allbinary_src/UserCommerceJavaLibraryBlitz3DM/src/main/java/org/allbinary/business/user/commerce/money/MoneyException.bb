; jpackage org.allbinary.business.user.commerce.money
; jclass MoneyException extends Exception
Global MoneyException__sinit% = 0
Function MoneyException__clinit%()
    If (MoneyException__sinit <> 0) Then
        Return 0
    EndIf
    MoneyException__sinit = 1
    Exception__clinit()
    Return 0
    Return 0
End Function
Function MoneyException__initFields%(this%)
    Return 0
    Return 0
End Function
Function MoneyException__init_0%(this%)
    Exception__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MoneyException__initFields(this)
    Return 0
    Return 0
End Function
Function MoneyException__new_0%()
    Local this%
    MoneyException__clinit()
    this = jnew(jcid_MoneyException, jsize_MoneyException)
    MoneyException__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

