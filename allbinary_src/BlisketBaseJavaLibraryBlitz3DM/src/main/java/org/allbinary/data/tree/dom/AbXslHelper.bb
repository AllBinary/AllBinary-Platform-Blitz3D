; jpackage org.allbinary.data.tree.dom
; jclass AbXslHelper extends Object
Global AbXslHelper__sinit% = 0
Global AbXslHelper__sv_instance% = 0
Function AbXslHelper__sget_instance%()
    AbXslHelper__clinit()
    Return AbXslHelper__sv_instance
    Return 0
End Function
Function AbXslHelper__sset_instance%(v%)
    AbXslHelper__clinit()
    AbXslHelper__sv_instance = v
    Return v
    Return 0
End Function
Function AbXslHelper__clinit%()
    If (AbXslHelper__sinit <> 0) Then
        Return 0
    EndIf
    AbXslHelper__sinit = 1
    Object__clinit()
    AbXslHelper__sv_instance = AbXslHelper__new_0()
    Return 0
    Return 0
End Function
Function AbXslHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbXslHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AbXslHelper__initFields(this)
    Return 0
End Function
Function AbXslHelper__new_0%()
    Local this%
    AbXslHelper__clinit()
    this = jnew(jcid_AbXslHelper, jsize_AbXslHelper)
    AbXslHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbXslHelper__s_getInstance_0%()
    AbXslHelper__clinit()
    Return AbXslHelper__sget_instance()
    Return 0
    Return 0
End Function
Function AbXslHelper__m_translate_2__pOO%(this%, p_xslFile%, p_xmlFile%)
    Local l_xslFile%, l_xmlFile%
    l_xslFile = p_xslFile
    l_xmlFile = p_xmlFile
    Return jm_translate_2__hSS(this, jm_getAbsolutePath_0(l_xslFile), jm_getAbsolutePath_0(l_xmlFile))
    Return 0
    Return 0
End Function
Function AbXslHelper__m_translate_2__pOO%(this%, p_xslPath%, p_xmlPath%)
    Local l_xslPath%, l_xmlPath%
    l_xslPath = p_xslPath
    l_xmlPath = p_xmlPath
    Return jm_translate_2__hSS(this, jm_getPath_0(l_xslPath), jm_getPath_0(l_xmlPath))
    Return 0
    Return 0
End Function
Function AbXslHelper__m_translate_2__pSS%(this%, p_xsltFilePath%, p_xmlFilePath%)
    Local l_xsltFilePath%, l_xmlFilePath%, l_outputStream%, jt_0%, l_e%
    l_xsltFilePath = p_xsltFilePath
    l_xmlFilePath = p_xmlFilePath
    Repeat
        l_outputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(jm_translate_3__hOOO(XslHelper__s_getInstance_0(), StreamSource__new_1(l_xsltFilePath), StreamSource__new_1(l_xmlFilePath), StreamResult__new_1(l_outputStream)))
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

