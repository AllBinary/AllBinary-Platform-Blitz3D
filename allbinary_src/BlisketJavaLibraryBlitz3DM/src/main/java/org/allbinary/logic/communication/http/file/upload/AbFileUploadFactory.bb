; jpackage org.allbinary.logic.communication.http.file.upload
; jclass AbFileUploadFactory extends Object
; jfield AbFileUploadFactory logUtil
Global AbFileUploadFactory__sinit% = 0
Global AbFileUploadFactory__sv_instance% = 0
Function AbFileUploadFactory__sget_instance%()
    AbFileUploadFactory__clinit()
    Return AbFileUploadFactory__sv_instance
    Return 0
End Function
Function AbFileUploadFactory__sset_instance%(v%)
    AbFileUploadFactory__clinit()
    AbFileUploadFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AbFileUploadFactory__clinit%()
    If (AbFileUploadFactory__sinit <> 0) Then
        Return 0
    EndIf
    AbFileUploadFactory__sinit = 1
    Object__clinit()
    AbFileUploadFactory__sv_instance = AbFileUploadFactory__new_0()
    Return 0
    Return 0
End Function
Function AbFileUploadFactory__initFields%(this%)
    AbFileUploadFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileUploadFactory__s_getInstance_0%()
    AbFileUploadFactory__clinit()
    Return AbFileUploadFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AbFileUploadFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFileUploadFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AbFileUploadFactory__new_0%()
    Local this%
    AbFileUploadFactory__clinit()
    this = jnew(jcid_AbFileUploadFactory, jsize_AbFileUploadFactory)
    AbFileUploadFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbFileUploadFactory__m_getFileItemStreamList_1__pO%(this%, p_httpServletRequest%)
    Local l_httpServletRequest%, l_fileUpload%, l_iterator%, l_items%, l_fileItemStream%, l_fileItem%
    Local jt_0%, l_e%, l_commonStrings%
    l_httpServletRequest = p_httpServletRequest
    Repeat
        l_fileUpload = AbFileUpload__new_1(AbFileItemFactory__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_iterator = jm_getItemIterator_1__hO(l_fileUpload, l_httpServletRequest)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_items = ArrayList__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_hasNext_0(l_iterator) <> 0)
            l_fileItemStream = jm_next_0(l_iterator)
            If (jexc <> 0) Then
                Exit
            EndIf
            HttpFileUploadUtil__s_log_1__hO(l_fileItemStream)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_fileItem = AbFileItem__new_3(jm_getName_0(l_fileItemStream), jm_getFieldName_0(l_fileItemStream), jm_getBytes_1__hO(FileItemUtil__s_getInstance_0(), l_fileItemStream))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(l_items, l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_items
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(AbFileUploadFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_712109514c51d857), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileUploadFactory__m_getFileItemList_1__pO%(this%, p_httpServletRequest%)
    Local l_httpServletRequest%, l_abFileUpload%, jt_0%, l_e%, l_commonStrings%
    l_httpServletRequest = p_httpServletRequest
    Repeat
        l_abFileUpload = AbFileUpload__new_1(AbFileItemFactory__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_parseRequest_1__hO(l_abFileUpload, l_httpServletRequest)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbFileUploadFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_712109514c51d857), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_712109514c51d857 "get()"

