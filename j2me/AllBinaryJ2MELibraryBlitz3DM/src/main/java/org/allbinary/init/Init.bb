; jpackage org.allbinary.init
; jclass Init extends Object implements InitInterface
; jfield Init commonStrings
Global Init__sinit% = 0
Function Init__clinit%()
    If (Init__sinit <> 0) Then
        Return 0
    EndIf
    Init__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Init__initFields%(this%)
    Init__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Init__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Init__initFields(this)
    Return 0
End Function
Function Init__new_0%()
    Local this%
    Init__clinit()
    this = jnew(jcid_Init, jsize_Init)
    Init__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Init__m_init_0%(this%)
    Return 0
    Return 0
End Function

