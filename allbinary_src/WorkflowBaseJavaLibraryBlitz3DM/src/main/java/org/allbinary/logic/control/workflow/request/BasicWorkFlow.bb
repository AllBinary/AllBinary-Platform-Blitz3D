; jpackage org.allbinary.logic.control.workflow.request
; jclass BasicWorkFlow extends Object
; jfield BasicWorkFlow logUtil commonStrings workFlowDoc workFlowName storeName
Global BasicWorkFlow__sinit% = 0
Function BasicWorkFlow__clinit%()
    If (BasicWorkFlow__sinit <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicWorkFlow__initFields%(this%)
    BasicWorkFlow__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlow__init_0%(this%)
    Local l_workFlowNode%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__initFields(this)
    BasicWorkFlow__uset_workFlowName(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__uset_workFlowDoc(this, DomDocumentHelper__s_create_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_workFlowNode = jm_createElement_1__hS(BasicWorkFlow__uget_workFlowDoc(this), jgetf_WORKFLOW(WorkFlowData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(BasicWorkFlow__uget_workFlowDoc(this), l_workFlowNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlow__new_0%()
    Local this%
    BasicWorkFlow__clinit()
    this = jnew(jcid_BasicWorkFlow, jsize_BasicWorkFlow)
    BasicWorkFlow__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicWorkFlow__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, l_weblisketSession%, l_requestHashMap%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__initFields(this)
    l_weblisketSession = WeblisketSession__new_2(l_hashMap, l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__uset_storeName(this, jm_getStoreName_0(l_weblisketSession))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_requestHashMap = jm_toHashMap_0(RequestParams__new_1(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__uset_workFlowName(this, jm_get_1__hS(l_requestHashMap, jgetf_NAME(WorkFlowData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__uset_workFlowDoc(this, DomDocumentHelper__s_create_1__hO(jm_get_1__hS(l_requestHashMap, jgetf_DATA(WorkFlowData__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlow__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    BasicWorkFlow__clinit()
    this = jnew(jcid_BasicWorkFlow, jsize_BasicWorkFlow)
    BasicWorkFlow__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicWorkFlow__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__initFields(this)
    BasicWorkFlow__uset_workFlowName(this, jm_get_1__hS(l_hashMap, jgetf_NAME(WorkFlowData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__uset_storeName(this, jm_get_1__hS(l_hashMap, jgetf_NAME(StoreFrontData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWorkFlow__uset_workFlowDoc(this, DomDocumentHelper__s_create_1__hO(jm_get_1__hS(l_hashMap, jgetf_DATA(WorkFlowData__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlow__new_1%(p_hashMap%)
    Local this%
    BasicWorkFlow__clinit()
    this = jnew(jcid_BasicWorkFlow, jsize_BasicWorkFlow)
    BasicWorkFlow__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicWorkFlow__m_getName_0%(this%)
    Return BasicWorkFlow__uget_workFlowName(this)
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_getStoreName_0%(this%)
    Return BasicWorkFlow__uget_storeName(this)
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_getKey_0%(this%)
    Return jm_getName_0(this)
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_toVector_0%(this%)
    Local l_values%, l_calendar%, l_time%
    l_values = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, BasicWorkFlow__uget_workFlowName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, BasicWorkFlow__uget_storeName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, XmlDocumentHelper__s_toString_1__hO(BasicWorkFlow__uget_workFlowDoc(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_values
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_toHashMap_0%(this%)
    Local l_hashMap%, l_calendar%, l_time%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_NAME(WorkFlowData__s_getInstance_0()), BasicWorkFlow__uget_workFlowName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()), BasicWorkFlow__uget_storeName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_DATA(WorkFlowData__s_getInstance_0()), XmlDocumentHelper__s_toString_1__hO(BasicWorkFlow__uget_workFlowDoc(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_LASTMODIFIED(EntryData__s_getInstance_0()), l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_keySet%, l_node%, l_nameArray%, l_size%, l_index%, jfirst_N74795%
    Local l_name%, l_value%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_hashMap = jm_toHashMap_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keySet = jm_keySet_0(l_hashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_node = jm_createElement_1__hS(l_document, jgetf_WORKFLOW(WorkFlowData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nameArray = jm_toArray_0(l_keySet)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_nameArray)
        l_index = 0
        jfirst_N74795 = 1
        Repeat
            If (Not jfirst_N74795) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N74795 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_name = jr_aget(l_nameArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_value = jm_get_1__hS(l_hashMap, l_name)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, l_name, l_value))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicWorkFlow__uget_logUtil(this), jgetf_EXCEPTION(BasicWorkFlow__uget_commonStrings(this)), this, jr_str(jls_22e5e39834359c16), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_toXmlDoc_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return BasicWorkFlow__uget_workFlowDoc(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicWorkFlow__uget_logUtil(this), jgetf_EXCEPTION(BasicWorkFlow__uget_commonStrings(this)), this, jr_str(jls_d9e43321ef33f9bd), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_isValid_0%(this%)
    Local l_returnBoolean%, jt_0%, l_e%
    Repeat
        l_returnBoolean = 1
        If (BasicWorkFlow__uget_workFlowName(this) = 0) Then
            l_returnBoolean = 0
        EndIf
        Return l_returnBoolean
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicWorkFlow__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(BasicWorkFlow__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (BasicWorkFlow__uget_workFlowName(this) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_483ee951c03aff5b))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicWorkFlow__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_159b8b9cf207cd12)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function BasicWorkFlow__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_22e5e39834359c16 "toXmlNode()"
; jstr jls_483ee951c03aff5b "No WorkFlow name specified."
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_d9e43321ef33f9bd "toXmlDoc()"
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

