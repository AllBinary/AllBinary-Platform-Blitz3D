; jpackage org.allbinary.logic.visual.transform.info
; jclass RootTransformInfoData extends Object
Global RootTransformInfoData__sinit% = 0
Global RootTransformInfoData__sv_NAME% = 0
Function RootTransformInfoData__sget_NAME%()
    RootTransformInfoData__clinit()
    Return RootTransformInfoData__sv_NAME
    Return 0
End Function
Function RootTransformInfoData__sset_NAME%(v%)
    RootTransformInfoData__clinit()
    RootTransformInfoData__sv_NAME = v
    Return v
    Return 0
End Function
Function RootTransformInfoData__clinit%()
    If (RootTransformInfoData__sinit <> 0) Then
        Return 0
    EndIf
    RootTransformInfoData__sinit = 1
    Object__clinit()
    RootTransformInfoData__sv_NAME = jr_str(jls_308b35eec715f585)
    Return 0
    Return 0
End Function
Function RootTransformInfoData__initFields%(this%)
    Return 0
    Return 0
End Function
Function RootTransformInfoData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootTransformInfoData__initFields(this)
    Return 0
    Return 0
End Function
Function RootTransformInfoData__new_0%()
    Local this%
    RootTransformInfoData__clinit()
    this = jnew(jcid_RootTransformInfoData, jsize_RootTransformInfoData)
    RootTransformInfoData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_308b35eec715f585 "ROOT_TRANSFORM_INFO_NAME"

