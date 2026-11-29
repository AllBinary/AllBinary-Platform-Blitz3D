; jpackage org.allbinary.logic.visual.transform.info
; jclass CustomizerTransformInfoData extends Object
Global CustomizerTransformInfoData__sinit% = 0
Global CustomizerTransformInfoData__sv_NAME% = 0
Function CustomizerTransformInfoData__sget_NAME%()
    CustomizerTransformInfoData__clinit()
    Return CustomizerTransformInfoData__sv_NAME
    Return 0
End Function
Function CustomizerTransformInfoData__sset_NAME%(v%)
    CustomizerTransformInfoData__clinit()
    CustomizerTransformInfoData__sv_NAME = v
    Return v
    Return 0
End Function
Function CustomizerTransformInfoData__clinit%()
    If (CustomizerTransformInfoData__sinit <> 0) Then
        Return 0
    EndIf
    CustomizerTransformInfoData__sinit = 1
    Object__clinit()
    CustomizerTransformInfoData__sv_NAME = jr_str(jls_dc5ac255eedea7e1)
    Return 0
    Return 0
End Function
Function CustomizerTransformInfoData__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomizerTransformInfoData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomizerTransformInfoData__initFields(this)
    Return 0
    Return 0
End Function
Function CustomizerTransformInfoData__new_0%()
    Local this%
    CustomizerTransformInfoData__clinit()
    this = jnew(jcid_CustomizerTransformInfoData, jsize_CustomizerTransformInfoData)
    CustomizerTransformInfoData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_dc5ac255eedea7e1 "CUSTOMIZER_TRANSFORM_INFO_NAME"

