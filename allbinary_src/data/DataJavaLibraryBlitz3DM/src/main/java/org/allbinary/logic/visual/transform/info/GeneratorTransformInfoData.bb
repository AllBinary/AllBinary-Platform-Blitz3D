; jpackage org.allbinary.logic.visual.transform.info
; jclass GeneratorTransformInfoData extends Object
Global GeneratorTransformInfoData__sinit% = 0
Global GeneratorTransformInfoData__sv_NAME% = 0
Function GeneratorTransformInfoData__sget_NAME%()
    GeneratorTransformInfoData__clinit()
    Return GeneratorTransformInfoData__sv_NAME
    Return 0
End Function
Function GeneratorTransformInfoData__sset_NAME%(v%)
    GeneratorTransformInfoData__clinit()
    GeneratorTransformInfoData__sv_NAME = v
    Return v
    Return 0
End Function
Function GeneratorTransformInfoData__clinit%()
    If (GeneratorTransformInfoData__sinit <> 0) Then
        Return 0
    EndIf
    GeneratorTransformInfoData__sinit = 1
    Object__clinit()
    GeneratorTransformInfoData__sv_NAME = jr_str(jls_3a4f0c74b10555f4)
    Return 0
    Return 0
End Function
Function GeneratorTransformInfoData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GeneratorTransformInfoData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeneratorTransformInfoData__initFields(this)
    Return 0
    Return 0
End Function
Function GeneratorTransformInfoData__new_0%()
    Local this%
    GeneratorTransformInfoData__clinit()
    this = jnew(jcid_GeneratorTransformInfoData, jsize_GeneratorTransformInfoData)
    GeneratorTransformInfoData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_3a4f0c74b10555f4 "GENERATOR_TRANSFORM_INFO_NAME"

