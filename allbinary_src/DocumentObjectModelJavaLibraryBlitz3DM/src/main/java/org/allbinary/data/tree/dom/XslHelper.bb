; jpackage org.allbinary.data.tree.dom
; jclass XslHelper extends Object
Global XslHelper__sinit% = 0
Global XslHelper__sv_instance% = 0
Function XslHelper__sget_instance%()
    XslHelper__clinit()
    Return XslHelper__sv_instance
    Return 0
End Function
Function XslHelper__sset_instance%(v%)
    XslHelper__clinit()
    XslHelper__sv_instance = v
    Return v
    Return 0
End Function
Function XslHelper__clinit%()
    If (XslHelper__sinit <> 0) Then
        Return 0
    EndIf
    XslHelper__sinit = 1
    Object__clinit()
    XslHelper__sv_instance = XslHelper__new_0()
    Return 0
    Return 0
End Function
Function XslHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function XslHelper__s_getInstance_0%()
    XslHelper__clinit()
    Return XslHelper__sget_instance()
    Return 0
    Return 0
End Function
Function XslHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XslHelper__initFields(this)
    Return 0
    Return 0
End Function
Function XslHelper__new_0%()
    Local this%
    XslHelper__clinit()
    this = jnew(jcid_XslHelper, jsize_XslHelper)
    XslHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XslHelper__m_translate_3__pOOO%(this%, p_xsltStreamSource%, p_xmlStreamSource%, p_streamResult%)
    Local l_xsltStreamSource%, l_xmlStreamSource%, l_streamResult%, l_transformerFactory%, l_transformer%
    Local jt_0%, l_e%
    l_xsltStreamSource = p_xsltStreamSource
    l_xmlStreamSource = p_xmlStreamSource
    l_streamResult = p_streamResult
    Repeat
        l_transformerFactory = TransformerFactory__s_newInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformer = jm_newTransformer_1__hO(l_transformerFactory, l_xsltStreamSource)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_transform_2__hOO(l_transformer, l_xmlStreamSource, l_streamResult)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getOutputStream_0(l_streamResult)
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
Function XslHelper__m_translate_4__pOOOO%(this%, p_resolver%, p_xsltStreamSource%, p_xmlStreamSource%, p_streamResult%)
    Local l_resolver%, l_xsltStreamSource%, l_xmlStreamSource%, l_streamResult%, l_tFactory%
    Local l_transformer%, jt_0%, l_e%
    l_resolver = p_resolver
    l_xsltStreamSource = p_xsltStreamSource
    l_xmlStreamSource = p_xmlStreamSource
    l_streamResult = p_streamResult
    Repeat
        l_tFactory = TransformerFactory__s_newInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setURIResolver_1__hO(l_tFactory, l_resolver)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformer = jm_newTransformer_1__hO(l_tFactory, l_xsltStreamSource)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_transform_2__hOO(l_transformer, l_xmlStreamSource, l_streamResult)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getOutputStream_0(l_streamResult)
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
Function XslHelper__m_translateTemplate_2__pOO%(this%, p_templates%, p_xmlStreamSource%)
    Local l_templates%, l_xmlStreamSource%, l_outputStream%, l_streamResult%, jt_0%, l_e%
    l_templates = p_templates
    l_xmlStreamSource = p_xmlStreamSource
    Repeat
        l_outputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_streamResult = StreamResult__new_1(l_outputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_transform_2__hOO(jm_newTransformer_0(l_templates), l_xmlStreamSource, l_streamResult)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(jm_getOutputStream_0(l_streamResult))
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
Function XslHelper__m_translate_2__pOO%(this%, p_xsltStreamSource%, p_xmlDocument%)
    Local l_xsltStreamSource%, l_xmlDocument%, l_outputStream%, jt_0%, l_e%
    l_xsltStreamSource = p_xsltStreamSource
    l_xmlDocument = p_xmlDocument
    Repeat
        l_outputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(jm_translate_3__hOOO(this, l_xsltStreamSource, StreamSource__new_1(StringBufferInputStream__new_1(XmlDocumentHelper__s_toString_1__hO(l_xmlDocument))), StreamResult__new_1(l_outputStream)))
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
Function XslHelper__m_translate_2__pOO%(this%, p_xsltStreamSource%, p_xmlStreamSource%)
    Local l_xsltStreamSource%, l_xmlStreamSource%, l_outputStream%, jt_0%, l_e%
    l_xsltStreamSource = p_xsltStreamSource
    l_xmlStreamSource = p_xmlStreamSource
    Repeat
        l_outputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(jm_translate_3__hOOO(this, l_xsltStreamSource, l_xmlStreamSource, StreamResult__new_1(l_outputStream)))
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
Function XslHelper__m_translate_3__pOOO%(this%, p_resolver%, p_xsltStreamSource%, p_xmlStreamSource%)
    Local l_resolver%, l_xsltStreamSource%, l_xmlStreamSource%, l_outputStream%, jt_0%, l_e%
    l_resolver = p_resolver
    l_xsltStreamSource = p_xsltStreamSource
    l_xmlStreamSource = p_xmlStreamSource
    Repeat
        l_outputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(jm_translate_4__hOOOO(this, l_resolver, l_xsltStreamSource, l_xmlStreamSource, StreamResult__new_1(l_outputStream)))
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
Function XslHelper__m_export_3__pOSO%(this%, p_outputFile%, p_xsltFilePath%, p_xmlDocument%)
    Local l_outputFile%, l_xsltFilePath%, l_xmlDocument%, jt_0%, l_e%
    l_outputFile = p_outputFile
    l_xsltFilePath = p_xsltFilePath
    l_xmlDocument = p_xmlDocument
    Repeat
        jm_createNewFile_0(l_outputFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_translate_3__hOOO(this, StreamSource__new_1(l_xsltFilePath), StreamSource__new_1(StringBufferInputStream__new_1(XmlDocumentHelper__s_toString_1__hO(l_xmlDocument))), StreamResult__new_1(l_outputFile))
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

