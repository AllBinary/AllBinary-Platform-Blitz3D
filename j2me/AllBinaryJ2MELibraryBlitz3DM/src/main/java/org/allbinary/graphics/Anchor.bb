; jpackage org.allbinary.graphics
; jclass Anchor extends Object
Global Anchor__sinit% = 0
Global Anchor__sv_TOP_LEFT% = 0
Function Anchor__sget_TOP_LEFT%()
    Anchor__clinit()
    Return Anchor__sv_TOP_LEFT
    Return 0
End Function
Function Anchor__sset_TOP_LEFT%(v%)
    Anchor__clinit()
    Anchor__sv_TOP_LEFT = v
    Return v
    Return 0
End Function
Function Anchor__clinit%()
    If (Anchor__sinit <> 0) Then
        Return 0
    EndIf
    Anchor__sinit = 1
    Object__clinit()
    Anchor__sv_TOP_LEFT = ((Graphics__sget_TOP() And Graphics__sget_LEFT()))
    Return 0
    Return 0
End Function
Function Anchor__initFields%(this%)
    Return 0
    Return 0
End Function
Function Anchor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Anchor__initFields(this)
    Return 0
End Function
Function Anchor__new_0%()
    Local this%
    Anchor__clinit()
    this = jnew(jcid_Anchor, jsize_Anchor)
    Anchor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

