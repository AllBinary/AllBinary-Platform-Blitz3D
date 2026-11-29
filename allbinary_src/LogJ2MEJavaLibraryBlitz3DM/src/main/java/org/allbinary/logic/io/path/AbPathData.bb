; jpackage org.allbinary.logic.io.path
; jclass AbPathData extends Object
; jfield AbPathData EXTENSION_SEP SEPARATORCHAR SEPARATOR
Global AbPathData__sinit% = 0
Global AbPathData__sv_instance% = 0
Function AbPathData__sget_instance%()
    AbPathData__clinit()
    Return AbPathData__sv_instance
    Return 0
End Function
Function AbPathData__sset_instance%(v%)
    AbPathData__clinit()
    AbPathData__sv_instance = v
    Return v
    Return 0
End Function
Function AbPathData__clinit%()
    If (AbPathData__sinit <> 0) Then
        Return 0
    EndIf
    AbPathData__sinit = 1
    Object__clinit()
    AbPathData__sv_instance = AbPathData__new_0()
    Return 0
    Return 0
End Function
Function AbPathData__initFields%(this%)
    AbPathData__uset_EXTENSION_SEP(this, jgetf_PERIOD(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPathData__uset_SEPARATORCHAR(this, 47)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPathData__uset_SEPARATOR(this, jgetf_FORWARD_SLASH(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbPathData__s_getInstance_0%()
    AbPathData__clinit()
    Return AbPathData__sget_instance()
    Return 0
    Return 0
End Function
Function AbPathData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPathData__initFields(this)
    Return 0
    Return 0
End Function
Function AbPathData__new_0%()
    Local this%
    AbPathData__clinit()
    this = jnew(jcid_AbPathData, jsize_AbPathData)
    AbPathData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

