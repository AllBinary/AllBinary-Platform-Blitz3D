; jpackage org.allbinary.data.tree.dom.document
; jclass DomDocumentHelper extends Object
Global DomDocumentHelper__sinit% = 0
Function DomDocumentHelper__clinit%()
    If (DomDocumentHelper__sinit <> 0) Then
        Return 0
    EndIf
    DomDocumentHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DomDocumentHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function DomDocumentHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DomDocumentHelper__initFields(this)
    Return 0
    Return 0
End Function
Function DomDocumentHelper__new_0%()
    Local this%
    DomDocumentHelper__clinit()
    this = jnew(jcid_DomDocumentHelper, jsize_DomDocumentHelper)
    DomDocumentHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DomDocumentHelper__s_init_0%()
    Local l_commonPhoneStrings%, l_LIMIT%
    DomDocumentHelper__clinit()
    l_commonPhoneStrings = CommonPhoneStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    System__s_setProperty_2__hSS(jr_str(jls_4959b8ac455ba6f8), jgetf_ZERO(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    System__s_setProperty_2__hSS(jr_str(jls_114b68d372e88491), jgetf_ZERO(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    System__s_setProperty_2__hSS(jr_str(jls_6c84498bd2ea452a), jgetf_ZERO(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_LIMIT = jr_str(jls_c9077732a294f90a)
    System__s_setProperty_2__hSS(jr_str(jls_b7c5f8496b11e5b1), l_LIMIT)
    If (jexc <> 0) Then
        Return 0
    EndIf
    System__s_setProperty_2__hSS(jr_str(jls_c01f016c86d20abc), l_LIMIT)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DomDocumentHelper__s_create_0%()
    Local l_factory%, l_builder%, l_document%, jt_0%, l_e%
    DomDocumentHelper__clinit()
    Repeat
        l_factory = DocumentBuilderFactory__s_newInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_builder = jm_newDocumentBuilder_0(l_factory)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_document = jm_newDocument_0(l_builder)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_document
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DomDocumentHelper__s_create_1__pO%(p_inputStream%)
    Local l_inputStream%, l_factory%, l_builder%, l_document%, jt_0%, l_e%
    DomDocumentHelper__clinit()
    l_inputStream = p_inputStream
    Repeat
        l_factory = DocumentBuilderFactory__s_newInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_builder = jm_newDocumentBuilder_0(l_factory)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_document = jm_parse_1__hO(l_builder, l_inputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_document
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
Function DomDocumentHelper__s_create_1__pS%(p_xmlString%)
    Local l_xmlString%, l_factory%, l_builder%, l_document%, jt_0%, l_e%
    DomDocumentHelper__clinit()
    l_xmlString = p_xmlString
    Repeat
        l_factory = DocumentBuilderFactory__s_newInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_builder = jm_newDocumentBuilder_0(l_factory)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_document = jm_parse_1__hO(l_builder, StringBufferInputStream__new_1(l_xmlString))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_document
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
; jstr jls_114b68d372e88491 "jdk.xml.xpathExprOpLimit"
; jstr jls_4959b8ac455ba6f8 "jdk.xml.maxElementDepth"
; jstr jls_6c84498bd2ea452a "jdk.xml.xpathTotalOpLimit"
; jstr jls_b7c5f8496b11e5b1 "jdk.xml.maxGeneralEntitySizeLimit"
; jstr jls_c01f016c86d20abc "jdk.xml.totalEntitySizeLimit"
; jstr jls_c9077732a294f90a "500000"

