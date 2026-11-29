; jpackage org.allbinary.logic.visual.transform.data
; jclass TransformDocument extends Object implements TransformDocumentInterface
; jfield TransformDocument logUtil commonStrings baseNode document
Global TransformDocument__sinit% = 0
Function TransformDocument__clinit%()
    If (TransformDocument__sinit <> 0) Then
        Return 0
    EndIf
    TransformDocument__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformDocument__initFields%(this%)
    TransformDocument__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformDocument__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformDocument__init_0%(this%)
    Local l_allbinaryNode%, jt_0%, l_e%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformDocument__initFields(this)
    Repeat
        TransformDocument__uset_document(this, DomDocumentHelper__s_create_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_allbinaryNode = jm_createElement_1__hS(TransformDocument__uget_document(this), jr_str(jls_c798b03f6ef845c9))
        If (jexc <> 0) Then
            Exit
        EndIf
        TransformDocument__uset_baseNode(this, l_allbinaryNode)
        jm_appendChild_1__hO(TransformDocument__uget_document(this), TransformDocument__uget_baseNode(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hOOS(TransformDocument__uget_logUtil(this), jm_log_0(this), this, jgetf_CONSTRUCTOR(TransformDocument__uget_commonStrings(this)))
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
            jm_put_4__hSOSU(TransformDocument__uget_logUtil(this), jgetf_EXCEPTION(TransformDocument__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(TransformDocument__uget_commonStrings(this)), l_e)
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
Function TransformDocument__new_0%()
    Local this%
    TransformDocument__clinit()
    this = jnew(jcid_TransformDocument, jsize_TransformDocument)
    TransformDocument__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformDocument__m_getBaseNode_0%(this%)
    Return TransformDocument__uget_baseNode(this)
    Return 0
    Return 0
End Function
Function TransformDocument__m_getDoc_0%(this%)
    Return TransformDocument__uget_document(this)
    Return 0
    Return 0
End Function
Function TransformDocument__m_log_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (TransformDocument__uget_baseNode(this) <> 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_c55984b56771c227))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hU(l_stringBuffer, jm_getNodeName_0(TransformDocument__uget_baseNode(this)))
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
    jm_append_1__hS(l_stringBuffer, XmlDocumentHelper__s_toString_1__hO(TransformDocument__uget_document(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_2dc02f977551005c "Log-Error: BaseNode is Null"
; jstr jls_65c48f08d43c78bc "~000ADocument: "
; jstr jls_c55984b56771c227 "BaseNode: "
; jstr jls_c798b03f6ef845c9 "allbinary"

