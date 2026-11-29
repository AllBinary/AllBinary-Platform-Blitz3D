; jpackage org.allbinary.midlet
; jclass MidletIcon extends Object
Global MidletIcon__sinit% = 0
Global MidletIcon__sv_RESOURCE% = 0
Function MidletIcon__sget_RESOURCE%()
    MidletIcon__clinit()
    Return MidletIcon__sv_RESOURCE
    Return 0
End Function
Function MidletIcon__sset_RESOURCE%(v%)
    MidletIcon__clinit()
    MidletIcon__sv_RESOURCE = v
    Return v
    Return 0
End Function
Function MidletIcon__clinit%()
    If (MidletIcon__sinit <> 0) Then
        Return 0
    EndIf
    MidletIcon__sinit = 1
    Object__clinit()
    MidletIcon__sv_RESOURCE = jr_str(jls_baec6461b0d69dde)
    Return 0
    Return 0
End Function
Function MidletIcon__initFields%(this%)
    Return 0
    Return 0
End Function
Function MidletIcon__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MidletIcon__initFields(this)
    Return 0
End Function
Function MidletIcon__new_0%()
    Local this%
    MidletIcon__clinit()
    this = jnew(jcid_MidletIcon, jsize_MidletIcon)
    MidletIcon__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_baec6461b0d69dde "icon"

