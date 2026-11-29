; jpackage org.allbinary.logic.math
; jclass MathData extends Object
; jfield MathData EQUALS PLUS GREATER_THAN MINUS DIVIDE MULTIPLY
Global MathData__sinit% = 0
Global MathData__sv_instance% = 0
Function MathData__sget_instance%()
    MathData__clinit()
    Return MathData__sv_instance
    Return 0
End Function
Function MathData__sset_instance%(v%)
    MathData__clinit()
    MathData__sv_instance = v
    Return v
    Return 0
End Function
Function MathData__clinit%()
    If (MathData__sinit <> 0) Then
        Return 0
    EndIf
    MathData__sinit = 1
    Object__clinit()
    MathData__sv_instance = MathData__new_0()
    Return 0
    Return 0
End Function
Function MathData__initFields%(this%)
    MathData__uset_PLUS(this, jr_str(jls_26b17225b626fb92))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MathData__uset_GREATER_THAN(this, jr_str(jls_cedf8da05466bb54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MathData__s_getInstance_0%()
    MathData__clinit()
    Return MathData__sget_instance()
    Return 0
    Return 0
End Function
Function MathData__init_0%(this%)
    Local l_commonSeps%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MathData__initFields(this)
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    MathData__uset_EQUALS(this, jgetf_EQUALS(l_commonSeps))
    MathData__uset_MINUS(this, jgetf_DASH(l_commonSeps))
    MathData__uset_DIVIDE(this, jgetf_FORWARD_SLASH(l_commonSeps))
    MathData__uset_MULTIPLY(this, jgetf_STAR(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MathData__new_0%()
    Local this%
    MathData__clinit()
    this = jnew(jcid_MathData, jsize_MathData)
    MathData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_26b17225b626fb92 "+"
; jstr jls_cedf8da05466bb54 ">"

