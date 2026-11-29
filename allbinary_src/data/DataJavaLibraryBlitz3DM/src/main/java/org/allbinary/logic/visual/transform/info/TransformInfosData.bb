; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfosData extends Object
; jfield TransformInfosData NAME GROUP ALL PREVIEW SMALL_PREVIEW
Global TransformInfosData__sinit% = 0
Global TransformInfosData__sv_instance% = 0
Function TransformInfosData__sget_instance%()
    TransformInfosData__clinit()
    Return TransformInfosData__sv_instance
    Return 0
End Function
Function TransformInfosData__sset_instance%(v%)
    TransformInfosData__clinit()
    TransformInfosData__sv_instance = v
    Return v
    Return 0
End Function
Function TransformInfosData__clinit%()
    If (TransformInfosData__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfosData__sinit = 1
    Object__clinit()
    TransformInfosData__sv_instance = TransformInfosData__new_0()
    Return 0
    Return 0
End Function
Function TransformInfosData__initFields%(this%)
    TransformInfosData__uset_NAME(this, jr_str(jls_233f46e56a477fd0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfosData__uset_GROUP(this, jr_str(jls_1448c140e21d03e2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfosData__uset_ALL(this, jr_str(jls_e7c34f666c5bee63))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfosData__uset_PREVIEW(this, jr_str(jls_2d0eda9b4b7f2f7f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfosData__uset_SMALL_PREVIEW(this, jr_str(jls_27c1bf994c2355ed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfosData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfosData__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfosData__new_0%()
    Local this%
    TransformInfosData__clinit()
    this = jnew(jcid_TransformInfosData, jsize_TransformInfosData)
    TransformInfosData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfosData__s_getInstance_0%()
    TransformInfosData__clinit()
    Return TransformInfosData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_1448c140e21d03e2 "TRANSFORM_INFOS_GROUP"
; jstr jls_233f46e56a477fd0 "TRANSFORM_INFOS_NAME"
; jstr jls_27c1bf994c2355ed "TRANSFORM_INFOS_SMALL_PREVIEW"
; jstr jls_2d0eda9b4b7f2f7f "TRANSFORM_INFOS_PREVIEW"
; jstr jls_e7c34f666c5bee63 "TRANSFORM_INFOS_ALL"

