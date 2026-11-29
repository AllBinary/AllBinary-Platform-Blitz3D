; jpackage org.allbinary.game.layer
; jclass SWTUtil extends Object
Global SWTUtil__sinit% = 0
Global SWTUtil__sv_isSWT% = 0
Function SWTUtil__sget_isSWT%()
    SWTUtil__clinit()
    Return SWTUtil__sv_isSWT
    Return 0
End Function
Function SWTUtil__sset_isSWT%(v%)
    SWTUtil__clinit()
    SWTUtil__sv_isSWT = v
    Return v
    Return 0
End Function
Global SWTUtil__sv_SWT% = 0
Function SWTUtil__sget_SWT%()
    SWTUtil__clinit()
    Return SWTUtil__sv_SWT
    Return 0
End Function
Function SWTUtil__sset_SWT%(v%)
    SWTUtil__clinit()
    SWTUtil__sv_SWT = v
    Return v
    Return 0
End Function
Function SWTUtil__clinit%()
    If (SWTUtil__sinit <> 0) Then
        Return 0
    EndIf
    SWTUtil__sinit = 1
    Object__clinit()
    SWTUtil__sv_isSWT = 1
    SWTUtil__sv_SWT = jr_str(jls_7846ad278b6ae8de)
    Return 0
    Return 0
End Function
Function SWTUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function SWTUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SWTUtil__initFields(this)
    Return 0
End Function
Function SWTUtil__new_0%()
    Local this%
    SWTUtil__clinit()
    this = jnew(jcid_SWTUtil, jsize_SWTUtil)
    SWTUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_7846ad278b6ae8de "SWT"

