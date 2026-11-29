; jpackage org.allbinary.data.tree.dom.document
; jclass XmlDocumentHelper extends Object
; jfield XmlDocumentHelper logUtil INDENT_NUMBER indent ignoreDeclaration
Global XmlDocumentHelper__sinit% = 0
Global XmlDocumentHelper__sv_instance% = 0
Function XmlDocumentHelper__sget_instance%()
    XmlDocumentHelper__clinit()
    Return XmlDocumentHelper__sv_instance
    Return 0
End Function
Function XmlDocumentHelper__sset_instance%(v%)
    XmlDocumentHelper__clinit()
    XmlDocumentHelper__sv_instance = v
    Return v
    Return 0
End Function
Function XmlDocumentHelper__clinit%()
    If (XmlDocumentHelper__sinit <> 0) Then
        Return 0
    EndIf
    XmlDocumentHelper__sinit = 1
    Object__clinit()
    XmlDocumentHelper__sv_instance = XmlDocumentHelper__new_0()
    Return 0
    Return 0
End Function
Function XmlDocumentHelper__initFields%(this%)
    XmlDocumentHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlDocumentHelper__uset_INDENT_NUMBER(this, jr_str(jls_5d971d2969b9b236))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlDocumentHelper__s_getInstance_0%()
    XmlDocumentHelper__clinit()
    Return XmlDocumentHelper__sget_instance()
    Return 0
    Return 0
End Function
Function XmlDocumentHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlDocumentHelper__initFields(this)
    jm_init_2__hIZ(this, 4, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlDocumentHelper__new_0%()
    Local this%
    XmlDocumentHelper__clinit()
    this = jnew(jcid_XmlDocumentHelper, jsize_XmlDocumentHelper)
    XmlDocumentHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XmlDocumentHelper__m_init_2__pIZ%(this%, p_indent%, p_ignoreDeclaration%)
    Local l_indent%, l_ignoreDeclaration%
    l_indent = p_indent
    l_ignoreDeclaration = p_ignoreDeclaration
    XmlDocumentHelper__uset_indent(this, l_indent)
    XmlDocumentHelper__uset_ignoreDeclaration(this, l_ignoreDeclaration)
    Return 0
    Return 0
End Function
Function XmlDocumentHelper__m_createTransformer_2__pIZ%(this%, p_indent%, p_ignoreDeclaration%)
    Local l_indent%, l_ignoreDeclaration%, l_booleanFactory%, l_transformerFactory%, l_transformer%
    Local jt_0%, jt_1%, jt_2%
    l_indent = p_indent
    l_ignoreDeclaration = p_ignoreDeclaration
    l_booleanFactory = BooleanFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_transformerFactory = TransformerFactory__s_newInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAttribute_2__hSI(l_transformerFactory, XmlDocumentHelper__uget_INDENT_NUMBER(this), l_indent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_transformer = jm_newTransformer_0(l_transformerFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setOutputProperty_2__hUS(l_transformer, OutputKeys__sget_ENCODING(), jgetf_UTF_8(CharacterSetData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = l_transformer
    jt_2 = OutputKeys__sget_OMIT_XML_DECLARATION()
    If (l_ignoreDeclaration <> 0) Then
        jt_0 = jgetf_YES(l_booleanFactory)
    Else
        jt_0 = jgetf_NO(l_booleanFactory)
    EndIf
    jm_setOutputProperty_2__hUU(jt_1, jt_2, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setOutputProperty_2__hSS(l_transformer, OutputKeys__sget_INDENT(), jgetf_YES(l_booleanFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_transformer
    Return 0
    Return 0
End Function
Function XmlDocumentHelper__m_createTransformer_0%(this%)
    Local l_currentIndent%, l_currentIgnoreDeclaration%
    l_currentIndent = 0
    l_currentIgnoreDeclaration = 0
    l_currentIndent = XmlDocumentHelper__uget_indent(this)
    l_currentIgnoreDeclaration = XmlDocumentHelper__uget_ignoreDeclaration(this)
    Return jm_createTransformer_2__hIZ(this, l_currentIndent, l_currentIgnoreDeclaration)
    Return 0
    Return 0
End Function
Function XmlDocumentHelper__m_format_1__pS%(this%, p_xmlString%)
    Local l_xmlString%
    l_xmlString = p_xmlString
    Return jm_formatWithTransformer_2__hSO(this, l_xmlString, jm_createTransformer_0(this))
    Return 0
    Return 0
End Function
Function XmlDocumentHelper__m_formatWithTransformer_2__pSO%(this%, p_xmlString%, p_transformer%)
    Local l_xmlString%, l_transformer%, l_src%, l_document%, l_out%
    l_xmlString = p_xmlString
    l_transformer = p_transformer
    l_src = InputSource__new_1(StringReader__new_1(l_xmlString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = jm_parse_1__hO(jm_newDocumentBuilder_0(DocumentBuilderFactory__s_newInstance_0()), l_src)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_out = StringWriter__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_transform_2__hOO(l_transformer, DOMSource__new_1(l_document), StreamResult__new_1(l_out))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_out)
    Return 0
    Return 0
End Function
Function XmlDocumentHelper__s_toString_1__pO%(p_document%)
    Local l_document%, l_domSource%, l_byteArrayOutputStream%, l_streamResult%, l_copyTransformerFactory%
    Local l_copyTransformer%, jt_0%, l_e%
    XmlDocumentHelper__clinit()
    l_document = p_document
    Repeat
        l_domSource = DOMSource__new_1(l_document)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_byteArrayOutputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_streamResult = StreamResult__new_1(l_byteArrayOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_copyTransformerFactory = TransformerFactory__s_newInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_copyTransformer = jm_newTransformer_0(l_copyTransformerFactory)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_transform_2__hOO(l_copyTransformer, l_domSource, l_streamResult)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_byteArrayOutputStream)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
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
; jstr jls_5d971d2969b9b236 "indent-number"

