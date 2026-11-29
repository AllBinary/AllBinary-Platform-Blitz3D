; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass CheckType extends Object
; jfield CheckType types
Global CheckType__sinit% = 0
Function CheckType__clinit%()
    If (CheckType__sinit <> 0) Then
        Return 0
    EndIf
    CheckType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CheckType__initFields%(this%)
    Local jt_0%, jt_1%
    jt_1 = this
    jt_0 = jr_newArray(3)
    jr_aput(jt_0, 0, jr_str(jls_060bf2d587991d8f))
    jr_aput(jt_0, 1, jr_str(jls_78b334f15edf8735))
    jr_aput(jt_0, 2, jr_str(jls_3a744f333bd764e9))
    CheckType__uset_types(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CheckType__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CheckType__initFields(this)
    Return 0
    Return 0
End Function
Function CheckType__new_0%()
    Local this%
    CheckType__clinit()
    this = jnew(jcid_CheckType, jsize_CheckType)
    CheckType__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_060bf2d587991d8f "Check"
; jstr jls_3a744f333bd764e9 "Cashiers Check"
; jstr jls_78b334f15edf8735 "Money Order"

