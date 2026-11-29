; jpackage org.allbinary.data.tree.dom.document
; jclass DocumentToNode extends Object
Global DocumentToNode__sinit% = 0
Global DocumentToNode__sv_XMLROOT% = 0
Function DocumentToNode__sget_XMLROOT%()
    DocumentToNode__clinit()
    Return DocumentToNode__sv_XMLROOT
    Return 0
End Function
Function DocumentToNode__sset_XMLROOT%(v%)
    DocumentToNode__clinit()
    DocumentToNode__sv_XMLROOT = v
    Return v
    Return 0
End Function
Global DocumentToNode__sv_XMLROOTSTART% = 0
Function DocumentToNode__sget_XMLROOTSTART%()
    DocumentToNode__clinit()
    Return DocumentToNode__sv_XMLROOTSTART
    Return 0
End Function
Function DocumentToNode__sset_XMLROOTSTART%(v%)
    DocumentToNode__clinit()
    DocumentToNode__sv_XMLROOTSTART = v
    Return v
    Return 0
End Function
Global DocumentToNode__sv_XMLROOTEND% = 0
Function DocumentToNode__sget_XMLROOTEND%()
    DocumentToNode__clinit()
    Return DocumentToNode__sv_XMLROOTEND
    Return 0
End Function
Function DocumentToNode__sset_XMLROOTEND%(v%)
    DocumentToNode__clinit()
    DocumentToNode__sv_XMLROOTEND = v
    Return v
    Return 0
End Function
Global DocumentToNode__sv_XMLJSPROOTSTART% = 0
Function DocumentToNode__sget_XMLJSPROOTSTART%()
    DocumentToNode__clinit()
    Return DocumentToNode__sv_XMLJSPROOTSTART
    Return 0
End Function
Function DocumentToNode__sset_XMLJSPROOTSTART%(v%)
    DocumentToNode__clinit()
    DocumentToNode__sv_XMLJSPROOTSTART = v
    Return v
    Return 0
End Function
Global DocumentToNode__sv_XMLEND% = 0
Function DocumentToNode__sget_XMLEND%()
    DocumentToNode__clinit()
    Return DocumentToNode__sv_XMLEND
    Return 0
End Function
Function DocumentToNode__sset_XMLEND%(v%)
    DocumentToNode__clinit()
    DocumentToNode__sv_XMLEND = v
    Return v
    Return 0
End Function
Global DocumentToNode__sv_XMLJSPROOTENDSTART% = 0
Function DocumentToNode__sget_XMLJSPROOTENDSTART%()
    DocumentToNode__clinit()
    Return DocumentToNode__sv_XMLJSPROOTENDSTART
    Return 0
End Function
Function DocumentToNode__sset_XMLJSPROOTENDSTART%(v%)
    DocumentToNode__clinit()
    DocumentToNode__sv_XMLJSPROOTENDSTART = v
    Return v
    Return 0
End Function
Function DocumentToNode__clinit%()
    If (DocumentToNode__sinit <> 0) Then
        Return 0
    EndIf
    DocumentToNode__sinit = 1
    Object__clinit()
    DocumentToNode__sv_XMLROOT = jr_str(jls_447d423b62bc6692)
    DocumentToNode__sv_XMLROOTSTART = jr_str(jls_000ae1066d31559d)
    DocumentToNode__sv_XMLROOTEND = jr_str(jls_6ec256c8a7669df5)
    DocumentToNode__sv_XMLJSPROOTSTART = jr_str(jls_bfe01c51f8407e90)
    DocumentToNode__sv_XMLEND = jr_str(jls_cedf8da05466bb54)
    DocumentToNode__sv_XMLJSPROOTENDSTART = jr_str(jls_6edf1d3e89583aca)
    Return 0
    Return 0
End Function
Function DocumentToNode__initFields%(this%)
    Return 0
    Return 0
End Function
Function DocumentToNode__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DocumentToNode__initFields(this)
    Return 0
    Return 0
End Function
Function DocumentToNode__new_0%()
    Local this%
    DocumentToNode__clinit()
    this = jnew(jcid_DocumentToNode, jsize_DocumentToNode)
    DocumentToNode__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DocumentToNode__s_convertDocumentToNodeString_1__pS%(p_documentString%)
    Local l_documentString%, l_replaceXmlRoot%
    DocumentToNode__clinit()
    l_documentString = p_documentString
    l_documentString = DocumentToNode__s_remove_3__hSSS(l_documentString, DocumentToNode__sget_XMLJSPROOTSTART(), DocumentToNode__sget_XMLEND())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_documentString = DocumentToNode__s_remove_3__hSSS(l_documentString, DocumentToNode__sget_XMLJSPROOTENDSTART(), DocumentToNode__sget_XMLEND())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_replaceXmlRoot = Replace__new_2(DocumentToNode__uget_XMLROOT(0), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_all_1__hS(l_replaceXmlRoot, l_documentString)
    Return 0
    Return 0
End Function
Function DocumentToNode__s_removeXmlDefinitionFromDocumentString_1__pS%(p_documentString%)
    Local l_documentString%
    DocumentToNode__clinit()
    l_documentString = p_documentString
    Return DocumentToNode__s_remove_3__hSSS(l_documentString, DocumentToNode__uget_XMLROOTSTART(0), DocumentToNode__uget_XMLROOTEND(0))
    Return 0
    Return 0
End Function
Function DocumentToNode__s_remove_3__pSSS%(p_documentString%, p_start%, p_end%)
    Local l_documentString%, l_start%, l_end%, l_startIndex%, l_endIndex%, l_startString%, l_resultString%
    DocumentToNode__clinit()
    l_documentString = p_documentString
    l_start = p_start
    l_end = p_end
    l_startIndex = 0
    Repeat
        l_startIndex = jm_indexOf_1__hS(l_documentString, l_start)
        If Not ((l_startIndex) <> ($FFFFFFFF)) Then Exit
        If (l_startIndex >= 0) Then
            l_endIndex = jm_indexOf_2__hSI(l_documentString, l_end, l_startIndex)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_endIndex >= 0) Then
                l_startString = jm_substring_2__hII(l_documentString, 0, l_startIndex)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_resultString = jm_substring_1__hI(l_documentString, (l_endIndex + 1))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return jr_concat(l_startString, l_resultString)
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_documentString
    Return 0
    Return 0
End Function
; jstr jls_000ae1066d31559d "<?xml"
; jstr jls_447d423b62bc6692 "<?xml version=~00221.0~0022 encoding=~0022UTF-8~0022?>"
; jstr jls_6ec256c8a7669df5 "?>"
; jstr jls_6edf1d3e89583aca "</jsp:root"
; jstr jls_bfe01c51f8407e90 "<jsp:root"
; jstr jls_cedf8da05466bb54 ">"

