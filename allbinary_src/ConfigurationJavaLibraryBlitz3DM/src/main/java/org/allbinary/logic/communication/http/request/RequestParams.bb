; jpackage org.allbinary.logic.communication.http.request
; jclass RequestParams extends Object
; jfield RequestParams logUtil commonStrings map KEY VALUE
Global RequestParams__sinit% = 0
Function RequestParams__clinit%()
    If (RequestParams__sinit <> 0) Then
        Return 0
    EndIf
    RequestParams__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RequestParams__initFields%(this%)
    RequestParams__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RequestParams__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RequestParams__uset_KEY(this, jr_str(jls_a5232f806fa249f2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RequestParams__uset_VALUE(this, jr_str(jls_fd76f8f0567c8829))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RequestParams__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RequestParams__initFields(this)
    jm_putF_3__hSOS(RequestParams__uget_logUtil(this), jr_str(jls_4ca4d20000aaddd7), this, jgetf_CONSTRUCTOR(RequestParams__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RequestParams__new_0%()
    Local this%
    RequestParams__clinit()
    this = jnew(jcid_RequestParams, jsize_RequestParams)
    RequestParams__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RequestParams__init_1%(this%, p_request%)
    Local l_request%
    l_request = p_request
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RequestParams__initFields(this)
    RequestParams__uset_map(this, jm_getParameterMap_0(l_request))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(RequestParams__uget_logUtil(this), jr_concat(jr_str(jls_fc3f3d3a328daa57), jr_strOfLong(jm_size_0(jm_keySet_0(jm_getMap_0(this))))), this, jgetf_CONSTRUCTOR(RequestParams__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RequestParams__new_1%(p_request%)
    Local this%
    RequestParams__clinit()
    this = jnew(jcid_RequestParams, jsize_RequestParams)
    RequestParams__init_1(this, p_request)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RequestParams__init_b_1%(this%, p_pageContext%)
    Local l_pageContext%
    l_pageContext = p_pageContext
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RequestParams__initFields(this)
    RequestParams__uset_map(this, jm_getParameterMap_0(jm_getRequest_0(l_pageContext)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(RequestParams__uget_logUtil(this), jr_concat(jr_str(jls_e240560146ab6665), jr_strOfLong(jm_size_0(jm_keySet_0(jm_getMap_0(this))))), this, jgetf_CONSTRUCTOR(RequestParams__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RequestParams__new_b_1%(p_pageContext%)
    Local this%
    RequestParams__clinit()
    this = jnew(jcid_RequestParams, jsize_RequestParams)
    RequestParams__init_b_1(this, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RequestParams__m_setMap_1__pO%(this%, p_map%)
    Local l_map%
    l_map = p_map
    RequestParams__uset_map(this, l_map)
    Return 0
    Return 0
End Function
Function RequestParams__m_getMap_0%(this%)
    Return RequestParams__uget_map(this)
    Return 0
    Return 0
End Function
Function RequestParams__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_stringBuffer%, l_keys%, l_keyArray%, l_size%, l_i%, jfirst_N70374%
    Local l_key%, l_values%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_node = jm_createElement_1__hS(l_document, RequestData__sget_REQUEST())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keys = jm_keySet_0(RequestParams__uget_map(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyArray = jm_toArray_0(l_keys)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_keyArray)
        l_i = 0
        jfirst_N70374 = 1
        Repeat
            If (Not jfirst_N70374) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N70374 = 0
            If (Not (l_i < l_size)) Then
                Exit
            EndIf
            l_key = jr_aget(l_keyArray, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_values = jm_get_1__hS(RequestParams__uget_map(this), l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, RequestParams__uget_KEY(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, RequestParams__uget_VALUE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_aget(l_values, 0))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(RequestParams__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_6c85aec770558aea))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_4__hOSOO(l_document, RequestData__sget_PARAMETER(), jr_newString1(l_key), jr_newString1(jr_aget(l_values, 0))))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_node
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(RequestParams__uget_logUtil(this), jgetf_EXCEPTION(RequestParams__uget_commonStrings(this)), this, jr_str(jls_6c85aec770558aea), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RequestParams__m_toHashMap_0%(this%)
    Local l_hashMap%, l_keys%, l_keyArray%, l_size%, l_stringBuffer%, l_i%, jfirst_N71326%, l_key%
    Local l_values%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keys = jm_keySet_0(RequestParams__uget_map(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyArray = jm_toArray_0(l_keys)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_keyArray)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N71326 = 1
    Repeat
        If (Not jfirst_N71326) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N71326 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_key = jr_aget(l_keyArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_values = jm_get_1__hS(RequestParams__uget_map(this), l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hOO(l_hashMap, jr_newString1(l_key), jr_newString1(jr_aget(l_values, 0)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_56012a961e731391))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(RequestParams__uget_map(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_79d2f5e16d321ce5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(RequestParams__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_dbbcf098f17cc70c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
; jstr jls_4ca4d20000aaddd7 "New RequestParams Size: 0"
; jstr jls_56012a961e731391 "RequestParams: "
; jstr jls_6c85aec770558aea "toXmlNode(document)"
; jstr jls_79d2f5e16d321ce5 "~000AtoHashMap: "
; jstr jls_a5232f806fa249f2 "Key: "
; jstr jls_dbbcf098f17cc70c "toHashMap()"
; jstr jls_e240560146ab6665 "Request Params Size: "
; jstr jls_fc3f3d3a328daa57 "RequestParams Size: "
; jstr jls_fd76f8f0567c8829 " Value: "

