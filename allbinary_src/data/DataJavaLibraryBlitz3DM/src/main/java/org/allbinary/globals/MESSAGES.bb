; jpackage org.allbinary.globals
; jclass MESSAGES extends Object
Global MESSAGES__sinit% = 0
Global MESSAGES__sv_CONTACTADMIN% = 0
Function MESSAGES__sget_CONTACTADMIN%()
    MESSAGES__clinit()
    Return MESSAGES__sv_CONTACTADMIN
    Return 0
End Function
Function MESSAGES__sset_CONTACTADMIN%(v%)
    MESSAGES__clinit()
    MESSAGES__sv_CONTACTADMIN = v
    Return v
    Return 0
End Function
Function MESSAGES__clinit%()
    If (MESSAGES__sinit <> 0) Then
        Return 0
    EndIf
    MESSAGES__sinit = 1
    Object__clinit()
    MESSAGES__sv_CONTACTADMIN = jr_str(jls_00500b8e03fdfe27)
    Return 0
    Return 0
End Function
Function MESSAGES__initFields%(this%)
    Return 0
    Return 0
End Function
Function MESSAGES__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MESSAGES__initFields(this)
    Return 0
    Return 0
End Function
Function MESSAGES__new_0%()
    Local this%
    MESSAGES__clinit()
    this = jnew(jcid_MESSAGES, jsize_MESSAGES)
    MESSAGES__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_00500b8e03fdfe27 "Please contact the administrator."

