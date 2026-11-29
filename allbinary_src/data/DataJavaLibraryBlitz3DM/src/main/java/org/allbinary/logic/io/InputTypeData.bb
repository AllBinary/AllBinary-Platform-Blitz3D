; jpackage org.allbinary.logic.io
; jclass InputTypeData extends Object
; jfield InputTypeData NAME
Global InputTypeData__sinit% = 0
Global InputTypeData__sv_instance% = 0
Function InputTypeData__sget_instance%()
    InputTypeData__clinit()
    Return InputTypeData__sv_instance
    Return 0
End Function
Function InputTypeData__sset_instance%(v%)
    InputTypeData__clinit()
    InputTypeData__sv_instance = v
    Return v
    Return 0
End Function
Function InputTypeData__clinit%()
    If (InputTypeData__sinit <> 0) Then
        Return 0
    EndIf
    InputTypeData__sinit = 1
    Object__clinit()
    InputTypeData__sv_instance = InputTypeData__new_0()
    Return 0
    Return 0
End Function
Function InputTypeData__initFields%(this%)
    InputTypeData__uset_NAME(this, jr_str(jls_a0df6893769ef187))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputTypeData__s_getInstance_0%()
    InputTypeData__clinit()
    Return InputTypeData__sget_instance()
    Return 0
    Return 0
End Function
Function InputTypeData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputTypeData__initFields(this)
    Return 0
    Return 0
End Function
Function InputTypeData__new_0%()
    Local this%
    InputTypeData__clinit()
    this = jnew(jcid_InputTypeData, jsize_InputTypeData)
    InputTypeData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_a0df6893769ef187 "INPUT_TYPE_NAME"

