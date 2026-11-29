; jpackage org.allbinary.logic.communication.http.file.upload
; jclass AbFileItem extends Object implements FileItem
; jfield AbFileItem logUtil commonStrings name fieldName byteArray
Global AbFileItem__sinit% = 0
Function AbFileItem__clinit%()
    If (AbFileItem__sinit <> 0) Then
        Return 0
    EndIf
    AbFileItem__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbFileItem__initFields%(this%)
    AbFileItem__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFileItem__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileItem__init_3%(this%, p_name%, p_fieldName%, p_byteArray%)
    Local l_name%, l_fieldName%, l_byteArray%
    l_name = p_name
    l_fieldName = p_fieldName
    l_byteArray = p_byteArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFileItem__initFields(this)
    AbFileItem__uset_name(this, l_name)
    AbFileItem__uset_fieldName(this, l_fieldName)
    AbFileItem__uset_byteArray(this, l_byteArray)
    Return 0
    Return 0
End Function
Function AbFileItem__new_3%(p_name%, p_fieldName%, p_byteArray%)
    Local this%
    AbFileItem__clinit()
    this = jnew(jcid_AbFileItem, jsize_AbFileItem)
    AbFileItem__init_3(this, p_name, p_fieldName, p_byteArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbFileItem__m_getInputStream_0%(this%)
    jthrow(IOException__new_1(jgetf_NOT_IMPLEMENTED(AbFileItem__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileItem__m_getContentType_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AbFileItem__m_getName_0%(this%)
    Return AbFileItem__uget_name(this)
    Return 0
    Return 0
End Function
Function AbFileItem__m_isInMemory_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function AbFileItem__m_getSize_0%(this%)
    Return jr_alen(AbFileItem__uget_byteArray(this))
    Return 0
    Return 0
End Function
Function AbFileItem__m_get_0%(this%)
    Return AbFileItem__uget_byteArray(this)
    Return 0
    Return 0
End Function
Function AbFileItem__m_getString_1__pS%(this%, p_encoding%)
    Local l_encoding%
    l_encoding = p_encoding
    Return jr_newString1(AbFileItem__uget_byteArray(this))
    Return 0
    Return 0
End Function
Function AbFileItem__m_getString_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return jm_getString_1__hA(FileItemUtil__s_getInstance_0(), AbFileItem__uget_byteArray(this))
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
            jm_put_4__hSOSU(AbFileItem__uget_logUtil(this), jgetf_EXCEPTION(AbFileItem__uget_commonStrings(this)), this, jr_str(jls_6dcf13197d7a5901), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileItem__m_write_1__pO%(this%, p_file%)
    Local l_file%
    l_file = p_file
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(AbFileItem__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileItem__m_write_1__pO%(this%, p_file%)
    Local l_file%
    l_file = p_file
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(AbFileItem__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileItem__m_delete_0%(this%)
    ForcedLogUtil__s_log_2__hSS(jgetf_NOT_IMPLEMENTED(AbFileItem__uget_commonStrings(this)), jr_str(jls_8afcdafdfdcc2862))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileItem__m_getFieldName_0%(this%)
    Return AbFileItem__uget_fieldName(this)
    Return 0
    Return 0
End Function
Function AbFileItem__m_setFieldName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    AbFileItem__uset_fieldName(this, l_name)
    Return 0
    Return 0
End Function
Function AbFileItem__m_isFormField_0%(this%)
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), AbFileItem__uget_fieldName(this)) <> 0) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function AbFileItem__m_setFormField_1__pZ%(this%, p_state%)
    Local l_state%
    l_state = p_state
    Return 0
    Return 0
End Function
Function AbFileItem__m_getOutputStream_0%(this%)
    jthrow(IOException__new_1(jgetf_NOT_IMPLEMENTED(AbFileItem__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileItem__m_getHeaders_0%(this%)
    jthrow(RuntimeException__new_1(jgetf_NOT_IMPLEMENTED(AbFileItem__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileItem__m_setHeaders_1__pO%(this%, p_fih%)
    Local l_fih%
    l_fih = p_fih
    jthrow(RuntimeException__new_1(jgetf_NOT_IMPLEMENTED(AbFileItem__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_6dcf13197d7a5901 "getString"
; jstr jls_8afcdafdfdcc2862 "delete()"

