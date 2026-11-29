; jpackage org.allbinary.logic.io
; jclass OutputTypeData extends Object
; jfield OutputTypeData NAME
Global OutputTypeData__sinit% = 0
Global OutputTypeData__sv_instance% = 0
Function OutputTypeData__sget_instance%()
    OutputTypeData__clinit()
    Return OutputTypeData__sv_instance
    Return 0
End Function
Function OutputTypeData__sset_instance%(v%)
    OutputTypeData__clinit()
    OutputTypeData__sv_instance = v
    Return v
    Return 0
End Function
Function OutputTypeData__clinit%()
    If (OutputTypeData__sinit <> 0) Then
        Return 0
    EndIf
    OutputTypeData__sinit = 1
    Object__clinit()
    OutputTypeData__sv_instance = OutputTypeData__new_0()
    Return 0
    Return 0
End Function
Function OutputTypeData__initFields%(this%)
    OutputTypeData__uset_NAME(this, jr_str(jls_7c1e3954b410a0f5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OutputTypeData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OutputTypeData__initFields(this)
    Return 0
    Return 0
End Function
Function OutputTypeData__new_0%()
    Local this%
    OutputTypeData__clinit()
    this = jnew(jcid_OutputTypeData, jsize_OutputTypeData)
    OutputTypeData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OutputTypeData__s_getInstance_0%()
    OutputTypeData__clinit()
    Return OutputTypeData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_7c1e3954b410a0f5 "OUTPUT_TYPE_NAME"

