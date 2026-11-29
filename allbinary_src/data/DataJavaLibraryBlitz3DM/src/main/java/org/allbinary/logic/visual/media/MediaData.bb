; jpackage org.allbinary.logic.visual.media
; jclass MediaData extends Object
; jfield MediaData name type extension
Global MediaData__sinit% = 0
Global MediaData__sv_hashMap% = 0
Function MediaData__sget_hashMap%()
    MediaData__clinit()
    Return MediaData__sv_hashMap
    Return 0
End Function
Function MediaData__sset_hashMap%(v%)
    MediaData__clinit()
    MediaData__sv_hashMap = v
    Return v
    Return 0
End Function
Function MediaData__clinit%()
    If (MediaData__sinit <> 0) Then
        Return 0
    EndIf
    MediaData__sinit = 1
    Object__clinit()
    MediaData__sv_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function MediaData__initFields%(this%)
    Return 0
    Return 0
End Function
Function MediaData__init_1%(this%, p_a_Name%)
    Local l_a_Name%
    l_a_Name = p_a_Name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaData__initFields(this)
    MediaData__uset_name(this, l_a_Name)
    MediaData__uset_extension(this, jr_concat(jr_str(jls_5058f1af8388633f), MediaData__uget_name(this)))
    MediaData__uset_type(this, jgetf_NOT_RESIZABLE_MEDIA(MediaTypeData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(MediaData__sget_hashMap(), l_a_Name, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MediaData__new_1%(p_a_Name%)
    Local this%
    MediaData__clinit()
    this = jnew(jcid_MediaData, jsize_MediaData)
    MediaData__init_1(this, p_a_Name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MediaData__m_getName_0%(this%)
    Return MediaData__uget_name(this)
    Return 0
    Return 0
End Function
Function MediaData__m_getType_0%(this%)
    Return MediaData__uget_type(this)
    Return 0
    Return 0
End Function
Function MediaData__m_getExtension_0%(this%)
    Return MediaData__uget_extension(this)
    Return 0
    Return 0
End Function
Function MediaData__m_isConvertableTo_1__pO%(this%, p_mediaData%)
    Local l_mediaData%, jt_0%
    l_mediaData = p_mediaData
    jt_0 = (this = jgetf_GIF(MediaDataFactory__s_getInstance_0()))
    If jt_0 Then
        jt_0 = (l_mediaData = jgetf_JPG(MediaDataFactory__s_getInstance_0()))
    EndIf
    If jt_0 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function MediaData__m_toString_0%(this%)
    Return jm_getName_0(this)
    Return 0
    Return 0
End Function
Function MediaData__s_get_1__pS%(p_a_Name%)
    Local l_a_Name%, l_mediaData%
    MediaData__clinit()
    l_a_Name = p_a_Name
    l_mediaData = jm_get_1__hS(MediaData__sget_hashMap(), l_a_Name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_mediaData <> 0) Then
        Return l_mediaData
    Else
        jthrow(Exception__new_1(jr_str(jls_180a053b960d6918)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MediaData__s_getDefault_0%()
    MediaData__clinit()
    Return jgetf_JPG(MediaDataFactory__s_getInstance_0())
    Return 0
    Return 0
End Function
Function MediaData__s_toHashMap_0%()
    MediaData__clinit()
    Return MediaData__sget_hashMap()
    Return 0
    Return 0
End Function
; jstr jls_180a053b960d6918 "No Such MediaData"
; jstr jls_5058f1af8388633f "."

