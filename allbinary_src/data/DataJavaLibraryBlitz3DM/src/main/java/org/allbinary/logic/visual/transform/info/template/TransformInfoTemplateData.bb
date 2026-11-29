; jpackage org.allbinary.logic.visual.transform.info.template
; jclass TransformInfoTemplateData extends Object
; jfield TransformInfoTemplateData UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
Global TransformInfoTemplateData__sinit% = 0
Global TransformInfoTemplateData__sv_instance% = 0
Function TransformInfoTemplateData__sget_instance%()
    TransformInfoTemplateData__clinit()
    Return TransformInfoTemplateData__sv_instance
    Return 0
End Function
Function TransformInfoTemplateData__sset_instance%(v%)
    TransformInfoTemplateData__clinit()
    TransformInfoTemplateData__sv_instance = v
    Return v
    Return 0
End Function
Function TransformInfoTemplateData__clinit%()
    If (TransformInfoTemplateData__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoTemplateData__sinit = 1
    Object__clinit()
    TransformInfoTemplateData__sv_instance = TransformInfoTemplateData__new_0()
    Return 0
    Return 0
End Function
Function TransformInfoTemplateData__initFields%(this%)
    TransformInfoTemplateData__uset_UNCRYPTED_EXTENSION(this, jr_str(jls_4204e4de3fc1f8bf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoTemplateData__uset_ENCRYPTED_EXTENSION(this, jr_str(jls_eec582628e4be223))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTemplateData__s_getInstance_0%()
    TransformInfoTemplateData__clinit()
    Return TransformInfoTemplateData__sget_instance()
    Return 0
    Return 0
End Function
Function TransformInfoTemplateData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoTemplateData__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoTemplateData__new_0%()
    Local this%
    TransformInfoTemplateData__clinit()
    this = jnew(jcid_TransformInfoTemplateData, jsize_TransformInfoTemplateData)
    TransformInfoTemplateData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_4204e4de3fc1f8bf "xsl"
; jstr jls_eec582628e4be223 "abv"

