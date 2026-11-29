; jpackage org.allbinary.logic.visual.transform.info.viewObject
; jclass TransformInfoObjectData extends Object
; jfield TransformInfoObjectData UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
Global TransformInfoObjectData__sinit% = 0
Global TransformInfoObjectData__sv_instance% = 0
Function TransformInfoObjectData__sget_instance%()
    TransformInfoObjectData__clinit()
    Return TransformInfoObjectData__sv_instance
    Return 0
End Function
Function TransformInfoObjectData__sset_instance%(v%)
    TransformInfoObjectData__clinit()
    TransformInfoObjectData__sv_instance = v
    Return v
    Return 0
End Function
Function TransformInfoObjectData__clinit%()
    If (TransformInfoObjectData__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectData__sinit = 1
    Object__clinit()
    TransformInfoObjectData__sv_instance = TransformInfoObjectData__new_0()
    Return 0
    Return 0
End Function
Function TransformInfoObjectData__initFields%(this%)
    TransformInfoObjectData__uset_UNCRYPTED_EXTENSION(this, jr_str(jls_a2f2ed4f8ebc2cbb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectData__uset_ENCRYPTED_EXTENSION(this, jr_str(jls_8fe07056d5ef1e6a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectData__s_getInstance_0%()
    TransformInfoObjectData__clinit()
    Return TransformInfoObjectData__sget_instance()
    Return 0
    Return 0
End Function
Function TransformInfoObjectData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectData__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoObjectData__new_0%()
    Local this%
    TransformInfoObjectData__clinit()
    this = jnew(jcid_TransformInfoObjectData, jsize_TransformInfoObjectData)
    TransformInfoObjectData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_8fe07056d5ef1e6a "abw"
; jstr jls_a2f2ed4f8ebc2cbb "class"

