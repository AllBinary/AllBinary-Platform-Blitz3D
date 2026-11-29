; jpackage org.allbinary.logic.visual.transform.data
; jclass TransformStoreDocument extends TransformHttpRequestDocument
; jfield TransformStoreDocument logUtil
Global TransformStoreDocument__sinit% = 0
Function TransformStoreDocument__clinit%()
    If (TransformStoreDocument__sinit <> 0) Then
        Return 0
    EndIf
    TransformStoreDocument__sinit = 1
    TransformHttpRequestDocument__clinit()
    Return 0
    Return 0
End Function
Function TransformStoreDocument__initFields%(this%)
    TransformStoreDocument__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformStoreDocument__init_2%(this%, p_pageContext%, p_weblisketSession%)
    Local l_pageContext%, l_weblisketSession%, l_storeName%, jt_0%, l_e%
    l_pageContext = p_pageContext
    l_weblisketSession = p_weblisketSession
    TransformHttpRequestDocument__init_2(this, l_pageContext, l_weblisketSession)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformStoreDocument__initFields(this)
    Repeat
        l_storeName = jm_getStoreName_0(l_weblisketSession)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformStoreDocument__uget_logUtil(this), jr_concat(jr_str(jls_6d5434bb967abade), l_storeName), this, jgetf_CONSTRUCTOR(TransformStoreDocument__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_appendChild_1__hU(jm_getBaseNode_0(this), jm_toXmlNode_1__hU(StoreFrontViewFactory__s_getInstance_1__hS(l_storeName), jm_getDoc_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(jm_getBaseNode_0(this), jm_toXmlNode_1__hU(RequestParams__new_1(jm_getRequest_0(l_pageContext)), jm_getDoc_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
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
            jm_put_4__hSOSU(TransformStoreDocument__uget_logUtil(this), jgetf_EXCEPTION(TransformStoreDocument__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(TransformStoreDocument__uget_commonStrings(this)), l_e)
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
Function TransformStoreDocument__new_2%(p_pageContext%, p_weblisketSession%)
    Local this%
    TransformStoreDocument__clinit()
    this = jnew(jcid_TransformStoreDocument, jsize_TransformStoreDocument)
    TransformStoreDocument__init_2(this, p_pageContext, p_weblisketSession)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformStoreDocument__init_1%(this%, p_searchRequest%)
    Local l_searchRequest%, jt_0%, l_e%
    l_searchRequest = p_searchRequest
    TransformHttpRequestDocument__init_1(this, l_searchRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformStoreDocument__initFields(this)
    Repeat
        jm_appendChild_1__hU(jm_getBaseNode_0(this), jm_toXmlNode_1__hU(StoreFrontViewFactory__s_getInstance_1__hS(jm_getName_0(jm_getStoreFront_0(l_searchRequest))), jm_getDoc_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(jm_getBaseNode_0(this), jm_getParamsNode_1__hU(jm_getParams_0(l_searchRequest), jm_getDoc_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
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
            jm_put_4__hSOSU(TransformStoreDocument__uget_logUtil(this), jgetf_EXCEPTION(TransformStoreDocument__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(TransformStoreDocument__uget_commonStrings(this)), l_e)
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
Function TransformStoreDocument__new_1%(p_searchRequest%)
    Local this%
    TransformStoreDocument__clinit()
    this = jnew(jcid_TransformStoreDocument, jsize_TransformStoreDocument)
    TransformStoreDocument__init_1(this, p_searchRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_6d5434bb967abade "Using Session StoreName: "

