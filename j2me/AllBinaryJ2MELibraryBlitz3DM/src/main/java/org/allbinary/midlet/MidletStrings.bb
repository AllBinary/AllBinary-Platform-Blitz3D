; jpackage org.allbinary.midlet
; jclass MidletStrings extends Object
; jfield MidletStrings COMMAND_ACTION
Global MidletStrings__sinit% = 0
Global MidletStrings__sv_instance% = 0
Function MidletStrings__sget_instance%()
    MidletStrings__clinit()
    Return MidletStrings__sv_instance
    Return 0
End Function
Function MidletStrings__sset_instance%(v%)
    MidletStrings__clinit()
    MidletStrings__sv_instance = v
    Return v
    Return 0
End Function
Function MidletStrings__clinit%()
    If (MidletStrings__sinit <> 0) Then
        Return 0
    EndIf
    MidletStrings__sinit = 1
    Object__clinit()
    MidletStrings__sv_instance = MidletStrings__new_0()
    Return 0
    Return 0
End Function
Function MidletStrings__initFields%(this%)
    MidletStrings__uset_COMMAND_ACTION(this, jr_str(jls_7339953a2d08f262))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MidletStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MidletStrings__initFields(this)
    Return 0
End Function
Function MidletStrings__new_0%()
    Local this%
    MidletStrings__clinit()
    this = jnew(jcid_MidletStrings, jsize_MidletStrings)
    MidletStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MidletStrings__s_getInstance_0%()
    MidletStrings__clinit()
    Return MidletStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_7339953a2d08f262 "commandAction"

