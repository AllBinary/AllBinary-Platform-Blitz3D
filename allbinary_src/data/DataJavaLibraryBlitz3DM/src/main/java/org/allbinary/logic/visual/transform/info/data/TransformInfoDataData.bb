; jpackage org.allbinary.logic.visual.transform.info.data
; jclass TransformInfoDataData extends Object
; jfield TransformInfoDataData UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
Global TransformInfoDataData__sinit% = 0
Global TransformInfoDataData__sv_instance% = 0
Function TransformInfoDataData__sget_instance%()
    TransformInfoDataData__clinit()
    Return TransformInfoDataData__sv_instance
    Return 0
End Function
Function TransformInfoDataData__sset_instance%(v%)
    TransformInfoDataData__clinit()
    TransformInfoDataData__sv_instance = v
    Return v
    Return 0
End Function
Function TransformInfoDataData__clinit%()
    If (TransformInfoDataData__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoDataData__sinit = 1
    Object__clinit()
    TransformInfoDataData__sv_instance = TransformInfoDataData__new_0()
    Return 0
    Return 0
End Function
Function TransformInfoDataData__initFields%(this%)
    TransformInfoDataData__uset_UNCRYPTED_EXTENSION(this, jgetf_UNCRYPTED_EXTENSION(CommonDataFileStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoDataData__uset_ENCRYPTED_EXTENSION(this, jgetf_ENCRYPTED_EXTENSION(CommonDataFileStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoDataData__s_getInstance_0%()
    TransformInfoDataData__clinit()
    Return TransformInfoDataData__sget_instance()
    Return 0
    Return 0
End Function
Function TransformInfoDataData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoDataData__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoDataData__new_0%()
    Local this%
    TransformInfoDataData__clinit()
    this = jnew(jcid_TransformInfoDataData, jsize_TransformInfoDataData)
    TransformInfoDataData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

