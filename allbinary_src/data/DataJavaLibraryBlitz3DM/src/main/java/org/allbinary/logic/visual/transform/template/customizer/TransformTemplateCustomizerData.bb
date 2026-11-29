; jpackage org.allbinary.logic.visual.transform.template.customizer
; jclass TransformTemplateCustomizerData extends Object
Global TransformTemplateCustomizerData__sinit% = 0
Global TransformTemplateCustomizerData__sv_NAME% = 0
Function TransformTemplateCustomizerData__sget_NAME%()
    TransformTemplateCustomizerData__clinit()
    Return TransformTemplateCustomizerData__sv_NAME
    Return 0
End Function
Function TransformTemplateCustomizerData__sset_NAME%(v%)
    TransformTemplateCustomizerData__clinit()
    TransformTemplateCustomizerData__sv_NAME = v
    Return v
    Return 0
End Function
Function TransformTemplateCustomizerData__clinit%()
    If (TransformTemplateCustomizerData__sinit <> 0) Then
        Return 0
    EndIf
    TransformTemplateCustomizerData__sinit = 1
    Object__clinit()
    TransformTemplateCustomizerData__sv_NAME = jr_str(jls_dfcf4da01c395aef)
    Return 0
    Return 0
End Function
Function TransformTemplateCustomizerData__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformTemplateCustomizerData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformTemplateCustomizerData__initFields(this)
    Return 0
    Return 0
End Function
Function TransformTemplateCustomizerData__new_0%()
    Local this%
    TransformTemplateCustomizerData__clinit()
    this = jnew(jcid_TransformTemplateCustomizerData, jsize_TransformTemplateCustomizerData)
    TransformTemplateCustomizerData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_dfcf4da01c395aef "TEMPLATE_CUSTOMIZER_NAME"

