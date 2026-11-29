; jpackage org.allbinary.data.tree.dom
; jclass SimpleTransform extends Object
; jfield SimpleTransform xsltFilePath dataFilePath
Global SimpleTransform__sinit% = 0
Function SimpleTransform__clinit%()
    If (SimpleTransform__sinit <> 0) Then
        Return 0
    EndIf
    SimpleTransform__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SimpleTransform__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimpleTransform__init_2%(this%, p_xsltFilePath%, p_dataFilePath%)
    Local l_xsltFilePath%, l_dataFilePath%
    l_xsltFilePath = p_xsltFilePath
    l_dataFilePath = p_dataFilePath
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleTransform__initFields(this)
    SimpleTransform__uset_xsltFilePath(this, l_xsltFilePath)
    SimpleTransform__uset_dataFilePath(this, l_dataFilePath)
    Return 0
    Return 0
End Function
Function SimpleTransform__new_2%(p_xsltFilePath%, p_dataFilePath%)
    Local this%
    SimpleTransform__clinit()
    this = jnew(jcid_SimpleTransform, jsize_SimpleTransform)
    SimpleTransform__init_2(this, p_xsltFilePath, p_dataFilePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimpleTransform__m_transform_0%(this%)
    Local l_inputStream%, l_document%, l_result%
    l_inputStream = AbFileLocalInputStream__new_1(AbFile__s_createAbFileFromAbPath_1__hO(SimpleTransform__uget_xsltFilePath(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = DomDocumentHelper__s_create_1__hO(AbFileLocalInputStream__new_1(AbFile__s_createAbFileFromAbPath_1__hO(SimpleTransform__uget_dataFilePath(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jm_translate_2__hOO(XslHelper__s_getInstance_0(), StreamSource__new_1(l_inputStream), StreamSource__new_1(StringBufferInputStream__new_1(XmlDocumentHelper__s_toString_1__hO(l_document))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_result
    Return 0
    Return 0
End Function

