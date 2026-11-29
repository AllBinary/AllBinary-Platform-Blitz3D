; jclass BooleanTest extends Object
Global BooleanTest__sinit% = 0
Function BooleanTest__clinit%()
    If (BooleanTest__sinit <> 0) Then
        Return 0
    EndIf
    BooleanTest__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BooleanTest__initFields%(this%)
    Return 0
    Return 0
End Function
Function BooleanTest__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BooleanTest__initFields(this)
    Return 0
End Function
Function BooleanTest__new_0%()
    Local this%
    BooleanTest__clinit()
    this = jnew(jcid_BooleanTest, jsize_BooleanTest)
    BooleanTest__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

