; jpackage org.allbinary.logic.visual.transform.info.objectConfig
; jclass TransformInfoObjectConfigData extends Object
; jfield TransformInfoObjectConfigData NAME VARKEY UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
Global TransformInfoObjectConfigData__sinit% = 0
Global TransformInfoObjectConfigData__sv_instance% = 0
Function TransformInfoObjectConfigData__sget_instance%()
    TransformInfoObjectConfigData__clinit()
    Return TransformInfoObjectConfigData__sv_instance
    Return 0
End Function
Function TransformInfoObjectConfigData__sset_instance%(v%)
    TransformInfoObjectConfigData__clinit()
    TransformInfoObjectConfigData__sv_instance = v
    Return v
    Return 0
End Function
Function TransformInfoObjectConfigData__clinit%()
    If (TransformInfoObjectConfigData__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigData__sinit = 1
    Object__clinit()
    TransformInfoObjectConfigData__sv_instance = TransformInfoObjectConfigData__new_0()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigData__initFields%(this%)
    TransformInfoObjectConfigData__uset_NAME(this, jr_str(jls_083289ee822a7bae))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigData__uset_VARKEY(this, jr_str(jls_c3e97dd6e97fb512))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigData__uset_UNCRYPTED_EXTENSION(this, jgetf_UNCRYPTED_EXTENSION(CommonDataFileStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigData__uset_ENCRYPTED_EXTENSION(this, jgetf_ENCRYPTED_EXTENSION(CommonDataFileStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigData__s_getInstance_0%()
    TransformInfoObjectConfigData__clinit()
    Return TransformInfoObjectConfigData__sget_instance()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigData__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigData__new_0%()
    Local this%
    TransformInfoObjectConfigData__clinit()
    this = jnew(jcid_TransformInfoObjectConfigData, jsize_TransformInfoObjectConfigData)
    TransformInfoObjectConfigData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_083289ee822a7bae "OBJECTCONFIG_NAME"
; jstr jls_c3e97dd6e97fb512 "$"

