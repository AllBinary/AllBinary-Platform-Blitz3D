; jpackage org.allbinary.logic.visual.transform.data
; jclass TransformHttpRequestDocument extends Object implements TransformDocumentInterface
; jfield TransformHttpRequestDocument logUtil commonStrings baseNode document
Global TransformHttpRequestDocument__sinit% = 0
Global TransformHttpRequestDocument__sv_language% = 0
Function TransformHttpRequestDocument__sget_language%()
    TransformHttpRequestDocument__clinit()
    Return TransformHttpRequestDocument__sv_language
    Return 0
End Function
Function TransformHttpRequestDocument__sset_language%(v%)
    TransformHttpRequestDocument__clinit()
    TransformHttpRequestDocument__sv_language = v
    Return v
    Return 0
End Function
Global TransformHttpRequestDocument__sv_local% = 0
Function TransformHttpRequestDocument__sget_local%()
    TransformHttpRequestDocument__clinit()
    Return TransformHttpRequestDocument__sv_local
    Return 0
End Function
Function TransformHttpRequestDocument__sset_local%(v%)
    TransformHttpRequestDocument__clinit()
    TransformHttpRequestDocument__sv_local = v
    Return v
    Return 0
End Function
Function TransformHttpRequestDocument__clinit%()
    If (TransformHttpRequestDocument__sinit <> 0) Then
        Return 0
    EndIf
    TransformHttpRequestDocument__sinit = 1
    Object__clinit()
    TransformHttpRequestDocument__sv_language = jr_str(jls_9cfefed8fb9497ba)
    TransformHttpRequestDocument__sv_local = jr_str(jls_7516fd43adaa5e0b)
    Return 0
    Return 0
End Function
Function TransformHttpRequestDocument__initFields%(this%)
    TransformHttpRequestDocument__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformHttpRequestDocument__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformHttpRequestDocument__init_2%(this%, p_pageContext%, p_weblisketSession%)
    Local l_pageContext%, l_weblisketSession%, l_contentType%, l_contentTypeNode%, l_languageTypeNode%
    Local l_localTypeNode%, jt_0%, l_e%
    l_pageContext = p_pageContext
    l_weblisketSession = p_weblisketSession
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformHttpRequestDocument__initFields(this)
    Repeat
        l_contentType = jm_get_1__hO(AcceptableResponseGenerator__s_getInstance_0(), jm_getRequest_0(l_pageContext))
        If (jexc <> 0) Then
            Exit
        EndIf
        TransformHttpRequestDocument__uset_document(this, DomDocumentHelper__s_create_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_contentTypeNode = jm_createElement_1__hS(TransformHttpRequestDocument__uget_document(this), l_contentType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_languageTypeNode = jm_createElement_1__hS(TransformHttpRequestDocument__uget_document(this), TransformHttpRequestDocument__uget_language(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_localTypeNode = jm_createElement_1__hS(TransformHttpRequestDocument__uget_document(this), TransformHttpRequestDocument__uget_local(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        TransformHttpRequestDocument__uset_baseNode(this, l_localTypeNode)
        jm_appendChild_1__hO(l_languageTypeNode, l_localTypeNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_contentTypeNode, l_languageTypeNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(TransformHttpRequestDocument__uget_document(this), l_contentTypeNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hOOS(TransformHttpRequestDocument__uget_logUtil(this), jm_log_0(this), this, jgetf_CONSTRUCTOR(TransformHttpRequestDocument__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformHttpRequestDocument__uget_logUtil(this), jgetf_EXCEPTION(TransformHttpRequestDocument__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(TransformHttpRequestDocument__uget_commonStrings(this)), l_e)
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
Function TransformHttpRequestDocument__new_2%(p_pageContext%, p_weblisketSession%)
    Local this%
    TransformHttpRequestDocument__clinit()
    this = jnew(jcid_TransformHttpRequestDocument, jsize_TransformHttpRequestDocument)
    TransformHttpRequestDocument__init_2(this, p_pageContext, p_weblisketSession)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformHttpRequestDocument__init_1%(this%, p_searchRequest%)
    Local l_searchRequest%, l_contentType%, l_contentTypeNode%, l_languageTypeNode%, l_localTypeNode%
    Local jt_0%, l_e%
    l_searchRequest = p_searchRequest
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformHttpRequestDocument__initFields(this)
    Repeat
        l_contentType = jm_getContentType_0(l_searchRequest)
        If (jexc <> 0) Then
            Exit
        EndIf
        TransformHttpRequestDocument__uset_document(this, DomDocumentHelper__s_create_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_contentTypeNode = jm_createElement_1__hS(TransformHttpRequestDocument__uget_document(this), l_contentType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_languageTypeNode = jm_createElement_1__hS(TransformHttpRequestDocument__uget_document(this), TransformHttpRequestDocument__uget_language(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_localTypeNode = jm_createElement_1__hS(TransformHttpRequestDocument__uget_document(this), TransformHttpRequestDocument__uget_local(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        TransformHttpRequestDocument__uset_baseNode(this, l_localTypeNode)
        jm_appendChild_1__hO(l_languageTypeNode, l_localTypeNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_contentTypeNode, l_languageTypeNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(TransformHttpRequestDocument__uget_document(this), l_contentTypeNode)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformHttpRequestDocument__uget_logUtil(this), jgetf_EXCEPTION(TransformHttpRequestDocument__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(TransformHttpRequestDocument__uget_commonStrings(this)), l_e)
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
Function TransformHttpRequestDocument__new_1%(p_searchRequest%)
    Local this%
    TransformHttpRequestDocument__clinit()
    this = jnew(jcid_TransformHttpRequestDocument, jsize_TransformHttpRequestDocument)
    TransformHttpRequestDocument__init_1(this, p_searchRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformHttpRequestDocument__m_getBaseNode_0%(this%)
    Return TransformHttpRequestDocument__uget_baseNode(this)
    Return 0
    Return 0
End Function
Function TransformHttpRequestDocument__m_getDoc_0%(this%)
    Return TransformHttpRequestDocument__uget_document(this)
    Return 0
    Return 0
End Function
Function TransformHttpRequestDocument__m_log_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (TransformHttpRequestDocument__uget_baseNode(this) <> 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_c55984b56771c227))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hU(l_stringBuffer, jm_getNodeName_0(TransformHttpRequestDocument__uget_baseNode(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_append_1__hS(l_stringBuffer, jr_str(jls_2dc02f977551005c))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_65c48f08d43c78bc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, XmlDocumentHelper__s_toString_1__hO(TransformHttpRequestDocument__uget_document(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_2dc02f977551005c "Log-Error: BaseNode is Null"
; jstr jls_65c48f08d43c78bc "~000ADocument: "
; jstr jls_7516fd43adaa5e0b "US"
; jstr jls_9cfefed8fb9497ba "en"
; jstr jls_c55984b56771c227 "BaseNode: "

