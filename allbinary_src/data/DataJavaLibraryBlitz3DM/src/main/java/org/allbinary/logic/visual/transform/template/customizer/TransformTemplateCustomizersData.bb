; jpackage org.allbinary.logic.visual.transform.template.customizer
; jclass TransformTemplateCustomizersData extends Object
Global TransformTemplateCustomizersData__sinit% = 0
Global TransformTemplateCustomizersData__sv_NAME% = 0
Function TransformTemplateCustomizersData__sget_NAME%()
    TransformTemplateCustomizersData__clinit()
    Return TransformTemplateCustomizersData__sv_NAME
    Return 0
End Function
Function TransformTemplateCustomizersData__sset_NAME%(v%)
    TransformTemplateCustomizersData__clinit()
    TransformTemplateCustomizersData__sv_NAME = v
    Return v
    Return 0
End Function
Function TransformTemplateCustomizersData__clinit%()
    If (TransformTemplateCustomizersData__sinit <> 0) Then
        Return 0
    EndIf
    TransformTemplateCustomizersData__sinit = 1
    Object__clinit()
    TransformTemplateCustomizersData__sv_NAME = jr_str(jls_b31938397c319f53)
    Return 0
    Return 0
End Function
Function TransformTemplateCustomizersData__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformTemplateCustomizersData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformTemplateCustomizersData__initFields(this)
    Return 0
    Return 0
End Function
Function TransformTemplateCustomizersData__new_0%()
    Local this%
    TransformTemplateCustomizersData__clinit()
    this = jnew(jcid_TransformTemplateCustomizersData, jsize_TransformTemplateCustomizersData)
    TransformTemplateCustomizersData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_b31938397c319f53 "TEMPLATE_CUSTOMIZERS_NAME"

