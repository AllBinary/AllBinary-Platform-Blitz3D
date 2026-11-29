; jpackage org.allbinary.logic.io.path
; jclass AbPathUtil extends Object
; jfield AbPathUtil NO_ABPATH
Global AbPathUtil__sinit% = 0
Global AbPathUtil__sv_instance% = 0
Function AbPathUtil__sget_instance%()
    AbPathUtil__clinit()
    Return AbPathUtil__sv_instance
    Return 0
End Function
Function AbPathUtil__sset_instance%(v%)
    AbPathUtil__clinit()
    AbPathUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AbPathUtil__clinit%()
    If (AbPathUtil__sinit <> 0) Then
        Return 0
    EndIf
    AbPathUtil__sinit = 1
    Object__clinit()
    AbPathUtil__sv_instance = AbPathUtil__new_0()
    Return 0
    Return 0
End Function
Function AbPathUtil__initFields%(this%)
    AbPathUtil__uset_NO_ABPATH(this, AbPath__s_createAbPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbPathUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AbPathUtil__initFields(this)
    Return 0
End Function
Function AbPathUtil__new_0%()
    Local this%
    AbPathUtil__clinit()
    this = jnew(jcid_AbPathUtil, jsize_AbPathUtil)
    AbPathUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbPathUtil__s_getInstance_0%()
    AbPathUtil__clinit()
    Return AbPathUtil__sget_instance()
    Return 0
    Return 0
End Function

