; jpackage org.allbinary.logic.communication.http.file.upload.media
; jclass UploadMediaSingleton extends Object
; jfield UploadMediaSingleton logUtil commonStrings readerFileTypesHashMap writerFileTypesHashMap
Global UploadMediaSingleton__sinit% = 0
Global UploadMediaSingleton__sv_uploadMedia% = 0
Function UploadMediaSingleton__sget_uploadMedia%()
    UploadMediaSingleton__clinit()
    Return UploadMediaSingleton__sv_uploadMedia
    Return 0
End Function
Function UploadMediaSingleton__sset_uploadMedia%(v%)
    UploadMediaSingleton__clinit()
    UploadMediaSingleton__sv_uploadMedia = v
    Return v
    Return 0
End Function
Function UploadMediaSingleton__clinit%()
    If (UploadMediaSingleton__sinit <> 0) Then
        Return 0
    EndIf
    UploadMediaSingleton__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UploadMediaSingleton__initFields%(this%)
    UploadMediaSingleton__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UploadMediaSingleton__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UploadMediaSingleton__init_0%(this%)
    Local l_hashMap%, l_set%, l_mediaDataNameArray%, l_size%, l_index%, jfirst_N70017%, l_mediaDataName%
    Local l_mediaData%, l_mediaIOUtil%, l_RESIZABLE_MEDIA%, l_readerFileTypes%, jfirst_N70423%
    Local l_writerFileTypes%, jfirst_N70611%, l_stringBuffer%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UploadMediaSingleton__initFields(this)
    UploadMediaSingleton__uset_readerFileTypesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UploadMediaSingleton__uset_writerFileTypesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = MediaData__s_toHashMap_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_set = jm_keySet_0(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_mediaDataNameArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_mediaDataNameArray)
    l_index = 0
    jfirst_N70017 = 1
    Repeat
        If (Not jfirst_N70017) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70017 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_mediaDataName = jr_aget(l_mediaDataNameArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_mediaData = jm_get_1__hS(l_hashMap, l_mediaDataName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(UploadMediaSingleton__uget_readerFileTypesHashMap(this), jm_getName_0(l_mediaData), jm_getType_0(l_mediaData))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_mediaIOUtil = MediaIOUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_RESIZABLE_MEDIA = jgetf_RESIZABLE_MEDIA(MediaTypeData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_readerFileTypes = jm_getReaderFormatNames_0(l_mediaIOUtil)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70423 = 1
    Repeat
        If (Not jfirst_N70423) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70423 = 0
        If (Not (l_index < jr_alen(l_readerFileTypes))) Then
            Exit
        EndIf
        jm_put_2__hSS(UploadMediaSingleton__uget_readerFileTypesHashMap(this), jr_aget(l_readerFileTypes, l_index), l_RESIZABLE_MEDIA)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_writerFileTypes = jm_getWriterFormatNames_0(l_mediaIOUtil)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70611 = 1
    Repeat
        If (Not jfirst_N70611) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70611 = 0
        If (Not (l_index < jr_alen(l_writerFileTypes))) Then
            Exit
        EndIf
        jm_put_2__hSS(UploadMediaSingleton__uget_writerFileTypesHashMap(this), jr_aget(l_writerFileTypes, l_index), l_RESIZABLE_MEDIA)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_08eb6bafdf7eecc7))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(UploadMediaSingleton__uget_readerFileTypesHashMap(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_a040122eff9547ce))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(UploadMediaSingleton__uget_writerFileTypesHashMap(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(UploadMediaSingleton__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_CONSTRUCTOR(UploadMediaSingleton__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UploadMediaSingleton__new_0%()
    Local this%
    UploadMediaSingleton__clinit()
    this = jnew(jcid_UploadMediaSingleton, jsize_UploadMediaSingleton)
    UploadMediaSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UploadMediaSingleton__s_getInstance_0%()
    UploadMediaSingleton__clinit()
    If (UploadMediaSingleton__sget_uploadMedia() = 0) Then
        UploadMediaSingleton__sset_uploadMedia(UploadMediaSingleton__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return UploadMediaSingleton__sget_uploadMedia()
    Return 0
    Return 0
End Function
Function UploadMediaSingleton__m_isReaderSupported_1__pS%(this%, p_mediaFileType%)
    Local l_mediaFileType%
    l_mediaFileType = p_mediaFileType
    Return jm_containsKey_1__hS(UploadMediaSingleton__uget_readerFileTypesHashMap(this), l_mediaFileType)
    Return 0
    Return 0
End Function
Function UploadMediaSingleton__m_isWriterSupported_1__pS%(this%, p_mediaFileType%)
    Local l_mediaFileType%
    l_mediaFileType = p_mediaFileType
    Return jm_containsKey_1__hS(UploadMediaSingleton__uget_readerFileTypesHashMap(this), l_mediaFileType)
    Return 0
    Return 0
End Function
Function UploadMediaSingleton__m_isSupported_1__pS%(this%, p_mediaFileType%)
    Local l_mediaFileType%, jt_0%
    l_mediaFileType = p_mediaFileType
    jt_0 = (jm_isReaderSupported_1__hS(this, l_mediaFileType) <> 0)
    If jt_0 Then
        jt_0 = (jm_isWriterSupported_1__hS(this, l_mediaFileType) <> 0)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function UploadMediaSingleton__m_isMedia_2__pSS%(this%, p_mediaFileType%, p_aMediaType%)
    Local l_mediaFileType%, l_aMediaType%, jt_0%
    l_mediaFileType = p_mediaFileType
    l_aMediaType = p_aMediaType
    jt_0 = (jm_isReaderMedia_2__hSS(this, l_mediaFileType, l_aMediaType) <> 0)
    If jt_0 Then
        jt_0 = (jm_isWriterMedia_2__hSS(this, l_mediaFileType, l_aMediaType) <> 0)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function UploadMediaSingleton__m_isReaderMedia_2__pSS%(this%, p_mediaFileType%, p_aMediaType%)
    Local l_mediaFileType%, l_aMediaType%
    l_mediaFileType = p_mediaFileType
    l_aMediaType = p_aMediaType
    Return jm_isMedia_3__hSSO(this, l_mediaFileType, l_aMediaType, UploadMediaSingleton__uget_readerFileTypesHashMap(this))
    Return 0
    Return 0
End Function
Function UploadMediaSingleton__m_isWriterMedia_2__pSS%(this%, p_mediaFileType%, p_aMediaType%)
    Local l_mediaFileType%, l_aMediaType%
    l_mediaFileType = p_mediaFileType
    l_aMediaType = p_aMediaType
    Return jm_isMedia_3__hSSO(this, l_mediaFileType, l_aMediaType, UploadMediaSingleton__uget_writerFileTypesHashMap(this))
    Return 0
    Return 0
End Function
Function UploadMediaSingleton__m_isMedia_3__pSSO%(this%, p_mediaFileType%, p_aMediaType%, p_hashMap%)
    Local l_mediaFileType%, l_aMediaType%, l_hashMap%, l_mediaType%
    l_mediaFileType = p_mediaFileType
    l_aMediaType = p_aMediaType
    l_hashMap = p_hashMap
    If (jm_containsKey_1__hS(l_hashMap, l_mediaFileType) <> 0) Then
        l_mediaType = jm_get_1__hS(l_hashMap, l_mediaFileType)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_compareTo_1__hS(l_mediaType, l_aMediaType) = 0) Then
            Return 1
        Else
            Return 0
        EndIf
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_08eb6bafdf7eecc7 "Supported Media Readers: "
; jstr jls_a040122eff9547ce " Writers: "

