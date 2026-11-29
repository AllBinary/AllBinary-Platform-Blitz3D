; jpackage org.allbinary.logic.communication.http.file.upload
; jclass HttpFileUploadUtil extends Object
; jfield HttpFileUploadUtil logUtil
Global HttpFileUploadUtil__sinit% = 0
Global HttpFileUploadUtil__sv_instance% = 0
Function HttpFileUploadUtil__sget_instance%()
    HttpFileUploadUtil__clinit()
    Return HttpFileUploadUtil__sv_instance
    Return 0
End Function
Function HttpFileUploadUtil__sset_instance%(v%)
    HttpFileUploadUtil__clinit()
    HttpFileUploadUtil__sv_instance = v
    Return v
    Return 0
End Function
Function HttpFileUploadUtil__clinit%()
    If (HttpFileUploadUtil__sinit <> 0) Then
        Return 0
    EndIf
    HttpFileUploadUtil__sinit = 1
    Object__clinit()
    HttpFileUploadUtil__sv_instance = HttpFileUploadUtil__new_0()
    Return 0
    Return 0
End Function
Function HttpFileUploadUtil__initFields%(this%)
    HttpFileUploadUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HttpFileUploadUtil__s_getInstance_0%()
    HttpFileUploadUtil__clinit()
    Return HttpFileUploadUtil__sget_instance()
    Return 0
    Return 0
End Function
Function HttpFileUploadUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpFileUploadUtil__initFields(this)
    Return 0
    Return 0
End Function
Function HttpFileUploadUtil__new_0%()
    Local this%
    HttpFileUploadUtil__clinit()
    this = jnew(jcid_HttpFileUploadUtil, jsize_HttpFileUploadUtil)
    HttpFileUploadUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HttpFileUploadUtil__m_isValid_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    If ((l_anyType <> 0) And ((jisa(jclass(l_anyType), jcid_String)) = 0)) Then
        If jisa(jclass(l_anyType), jcid_FileItem) Then
            Return 1
        Else
            jthrow(Exception__new_1(jr_concat(jr_str(jls_825a564ec38ff66a), ClassUtil__s_viewAll_2__hOS(l_anyType, jgetf_NEW_LINE(CommonSeps__s_getInstance_0())))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function HttpFileUploadUtil__s_log_1__pO%(p_fileItem%)
    Local l_fileItem%, l_logUtil%, l_stringBuffer%, l_commonSeps%
    HttpFileUploadUtil__clinit()
    l_fileItem = p_fileItem
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9d1e139e82106e08))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_df0cf5d92e792bdb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getContentType_0(l_fileItem))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_41138204d02f8cfe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getFieldName_0(l_fileItem))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_4e140ba723a03baa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_fileItem))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_af645946859133f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_a3422c886d0fe18a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTP(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(l_logUtil, jm_toString_0(l_stringBuffer), HttpFileUploadUtil__s_getInstance_0(), jr_str(jls_459bf68e4b8292a4))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HttpFileUploadUtil__s_log_1__pO%(p_fileItem%)
    Local l_fileItem%, l_logUtil%, l_stringBuffer%, l_commonSeps%
    HttpFileUploadUtil__clinit()
    l_fileItem = p_fileItem
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9d1e139e82106e08))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_df0cf5d92e792bdb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getContentType_0(l_fileItem))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_41138204d02f8cfe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getFieldName_0(l_fileItem))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_4e140ba723a03baa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_fileItem))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_af645946859133f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hU(l_stringBuffer, jm_getSize_0(l_fileItem))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(l_logUtil, jm_toString_0(l_stringBuffer), HttpFileUploadUtil__s_getInstance_0(), jr_str(jls_459bf68e4b8292a4))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_41138204d02f8cfe "Field Name:"
; jstr jls_459bf68e4b8292a4 "log()"
; jstr jls_4e140ba723a03baa "Name:"
; jstr jls_825a564ec38ff66a "Object Not Instance Of FileItem but is: "
; jstr jls_9d1e139e82106e08 "FileItem Log:"
; jstr jls_a3422c886d0fe18a " Not Calculated Yet"
; jstr jls_af645946859133f0 "Size:"
; jstr jls_df0cf5d92e792bdb "Content Type:"

