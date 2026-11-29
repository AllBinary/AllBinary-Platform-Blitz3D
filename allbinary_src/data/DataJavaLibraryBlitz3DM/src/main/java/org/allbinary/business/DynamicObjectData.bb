; jpackage org.allbinary.business
; jclass DynamicObjectData extends Object
Global DynamicObjectData__sinit% = 0
Global DynamicObjectData__sv_NAME% = 0
Function DynamicObjectData__sget_NAME%()
    DynamicObjectData__clinit()
    Return DynamicObjectData__sv_NAME
    Return 0
End Function
Function DynamicObjectData__sset_NAME%(v%)
    DynamicObjectData__clinit()
    DynamicObjectData__sv_NAME = v
    Return v
    Return 0
End Function
Function DynamicObjectData__clinit%()
    If (DynamicObjectData__sinit <> 0) Then
        Return 0
    EndIf
    DynamicObjectData__sinit = 1
    Object__clinit()
    DynamicObjectData__sv_NAME = jr_str(jls_6455d850a04bcfe9)
    Return 0
    Return 0
End Function
Function DynamicObjectData__initFields%(this%)
    Return 0
    Return 0
End Function
Function DynamicObjectData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DynamicObjectData__initFields(this)
    Return 0
    Return 0
End Function
Function DynamicObjectData__new_0%()
    Local this%
    DynamicObjectData__clinit()
    this = jnew(jcid_DynamicObjectData, jsize_DynamicObjectData)
    DynamicObjectData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_6455d850a04bcfe9 "DYNAMICCOMPONENT_NAME"

