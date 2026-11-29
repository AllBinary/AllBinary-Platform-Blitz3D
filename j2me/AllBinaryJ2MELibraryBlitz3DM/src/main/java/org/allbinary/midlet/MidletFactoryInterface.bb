; jpackage org.allbinary.midlet
; jclass MidletFactoryInterface extends Object
Global MidletFactoryInterface__sinit% = 0
Function MidletFactoryInterface__clinit%()
    If (MidletFactoryInterface__sinit <> 0) Then
        Return 0
    EndIf
    MidletFactoryInterface__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MidletFactoryInterface__initFields%(this%)
    Return 0
    Return 0
End Function
Function MidletFactoryInterface__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MidletFactoryInterface__initFields(this)
    Return 0
End Function
Function MidletFactoryInterface__new_0%()
    Local this%
    MidletFactoryInterface__clinit()
    this = jnew(jcid_MidletFactoryInterface, jsize_MidletFactoryInterface)
    MidletFactoryInterface__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MidletFactoryInterface__m_getInstance_0%(this%)
    Return AllBinaryMidlet__s_getNullInstance_0()
    Return 0
    Return 0
End Function

