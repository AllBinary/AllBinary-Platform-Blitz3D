; jpackage org.allbinary.logic.visual.media
; jclass MediaTypeData extends Object
; jfield MediaTypeData RESIZABLE_MEDIA NOT_RESIZABLE_MEDIA
Global MediaTypeData__sinit% = 0
Global MediaTypeData__sv_instance% = 0
Function MediaTypeData__sget_instance%()
    MediaTypeData__clinit()
    Return MediaTypeData__sv_instance
    Return 0
End Function
Function MediaTypeData__sset_instance%(v%)
    MediaTypeData__clinit()
    MediaTypeData__sv_instance = v
    Return v
    Return 0
End Function
Function MediaTypeData__clinit%()
    If (MediaTypeData__sinit <> 0) Then
        Return 0
    EndIf
    MediaTypeData__sinit = 1
    Object__clinit()
    MediaTypeData__sv_instance = MediaTypeData__new_0()
    Return 0
    Return 0
End Function
Function MediaTypeData__initFields%(this%)
    MediaTypeData__uset_RESIZABLE_MEDIA(this, jr_str(jls_f1d6144ca26eec64))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaTypeData__uset_NOT_RESIZABLE_MEDIA(this, jr_str(jls_ca4167e0d66da424))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MediaTypeData__s_getInstance_0%()
    MediaTypeData__clinit()
    Return MediaTypeData__sget_instance()
    Return 0
    Return 0
End Function
Function MediaTypeData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaTypeData__initFields(this)
    Return 0
    Return 0
End Function
Function MediaTypeData__new_0%()
    Local this%
    MediaTypeData__clinit()
    this = jnew(jcid_MediaTypeData, jsize_MediaTypeData)
    MediaTypeData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_ca4167e0d66da424 "NOT_RESIZABLE_MEDIA"
; jstr jls_f1d6144ca26eec64 "RESIZABLE_MEDIA"

