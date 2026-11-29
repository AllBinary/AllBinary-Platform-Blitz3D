; jpackage org.allbinary.logic.communication.http.request
; jclass MultipartRequestParams extends RequestParams
; jfield MultipartRequestParams logUtil special
Global MultipartRequestParams__sinit% = 0
Function MultipartRequestParams__clinit%()
    If (MultipartRequestParams__sinit <> 0) Then
        Return 0
    EndIf
    MultipartRequestParams__sinit = 1
    RequestParams__clinit()
    Return 0
    Return 0
End Function
Function MultipartRequestParams__initFields%(this%)
    MultipartRequestParams__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipartRequestParams__uset_special(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipartRequestParams__init_1%(this%, p_request%)
    Local l_request%
    l_request = p_request
    RequestParams__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipartRequestParams__initFields(this)
    jm_processMultipartRequest_1__hO(this, l_request)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipartRequestParams__new_1%(p_request%)
    Local this%
    MultipartRequestParams__clinit()
    this = jnew(jcid_MultipartRequestParams, jsize_MultipartRequestParams)
    MultipartRequestParams__init_1(this, p_request)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipartRequestParams__init_b_1%(this%, p_pageContext%)
    Local l_pageContext%
    l_pageContext = p_pageContext
    RequestParams__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipartRequestParams__initFields(this)
    jm_processMultipartRequest_1__hO(this, jm_getRequest_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipartRequestParams__new_b_1%(p_pageContext%)
    Local this%
    MultipartRequestParams__clinit()
    this = jnew(jcid_MultipartRequestParams, jsize_MultipartRequestParams)
    MultipartRequestParams__init_b_1(this, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipartRequestParams__m_setSpecial_0%(this%)
    MultipartRequestParams__uset_special(this, 1)
    Return 0
    Return 0
End Function
Function MultipartRequestParams__m_processMultipartRequest_1__pO%(this%, p_request%)
    Local l_request%, l_specialRequest%, l_multipartRequestList%, l_fileItemArray%, l_size%
    Local l_index%, jfirst_N79135%, l_fileItem%, l_name%, jt_0%, l_e%, jt_1%
    l_request = p_request
    Repeat
        l_specialRequest = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_multipartRequestList = jm_getFileItemStreamList_1__hO(AbFileUploadFactory__s_getInstance_0(), l_request)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_multipartRequestList <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(MultipartRequestParams__uget_logUtil(this), jr_concat(jr_str(jls_9ce989743b32e910), jr_strOfLong(jm_size_0(l_multipartRequestList))), this, jr_str(jls_aeefecff6eda20b0))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_fileItemArray = jm_toArray_0(l_multipartRequestList)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jr_alen(l_fileItemArray)
            l_index = 0
            jfirst_N79135 = 1
            Repeat
                If (Not jfirst_N79135) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N79135 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_fileItem = jr_aget(l_fileItemArray, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_name = jm_getName_0(l_fileItem)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_name) <> 0) Then
                    jm_put_2__hUS(l_specialRequest, jm_getFieldName_0(l_fileItem), jm_getString_0(l_fileItem))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jm_put_2__hUO(l_specialRequest, jm_getFieldName_0(l_fileItem), l_fileItem)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(MultipartRequestParams__uget_logUtil(this), jr_concat(jr_str(jls_a5b67b050e7847b4), jm_toString_0(l_specialRequest)), this, jr_str(jls_aeefecff6eda20b0))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_setSpecial_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setMap_1__hO(this, l_specialRequest)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_InvalidContentTypeException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUEST(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(MultipartRequestParams__uget_logUtil(this), jr_str(jls_6e8599ef81b75bc7), this, jr_str(jls_aeefecff6eda20b0))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        RequestParams__m_setMap_1__hU(this, jm_getParameterMap_0(l_request))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_HTTPREQUESTERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(MultipartRequestParams__uget_logUtil(this), jr_str(jls_ec3a7309b70c2144), this, jr_str(jls_aeefecff6eda20b0))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            RequestParams__m_setMap_1__hU(this, jm_getParameterMap_0(l_request))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipartRequestParams__m_toHashMap_0%(this%)
    If (MultipartRequestParams__uget_special(this) <> 0) Then
        Return jm_getMap_0(this)
    Else
        Return RequestParams__m_toHashMap_0(this)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_6e8599ef81b75bc7 "Using Normal RequestParams"
; jstr jls_9ce989743b32e910 "FileItem List Size: "
; jstr jls_a5b67b050e7847b4 "Special Request Data: "
; jstr jls_aeefecff6eda20b0 "processMultipartRequest()"
; jstr jls_ec3a7309b70c2144 "Should Not Occur"

