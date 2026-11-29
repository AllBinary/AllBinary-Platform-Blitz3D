; jpackage org.allbinary.logic.control.validate
; jclass ValidatorFactory extends Object
Global ValidatorFactory__sinit% = 0
Function ValidatorFactory__clinit%()
    If (ValidatorFactory__sinit <> 0) Then
        Return 0
    EndIf
    ValidatorFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ValidatorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ValidatorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidatorFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ValidatorFactory__new_0%()
    Local this%
    ValidatorFactory__clinit()
    this = jnew(jcid_ValidatorFactory, jsize_ValidatorFactory)
    ValidatorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

