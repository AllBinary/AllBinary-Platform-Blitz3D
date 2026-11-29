; jpackage org.allbinary.data.tree.dom.document
; jclass DomDocumentFileHelper extends Object
Global DomDocumentFileHelper__sinit% = 0
Function DomDocumentFileHelper__clinit%()
    If (DomDocumentFileHelper__sinit <> 0) Then
        Return 0
    EndIf
    DomDocumentFileHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DomDocumentFileHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function DomDocumentFileHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DomDocumentFileHelper__initFields(this)
    Return 0
    Return 0
End Function
Function DomDocumentFileHelper__new_0%()
    Local this%
    DomDocumentFileHelper__clinit()
    this = jnew(jcid_DomDocumentFileHelper, jsize_DomDocumentFileHelper)
    DomDocumentFileHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DomDocumentFileHelper__s_createDocument_1__pO%(p_xmlFile%)
    Local l_xmlFile%, jt_0%, l_e%
    DomDocumentFileHelper__clinit()
    l_xmlFile = p_xmlFile
    Repeat
        Return DomDocumentHelper__s_create_1__hU(AbFileInputStream__s_createFromAbFile_1__hO(l_xmlFile))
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
Function DomDocumentFileHelper__s_save_2__pOO%(p_file%, p_document%)
    Local l_file%, l_document%, l_dataOutputStream%, l_copyTransformerFactory%, l_copyTransformer%
    Local l_domSource%, l_streamResult%, jt_0%, l_e%, jsave_N70172%
    DomDocumentFileHelper__clinit()
    l_file = p_file
    l_document = p_document
    l_dataOutputStream = 0
    Repeat
        l_copyTransformerFactory = TransformerFactory__s_newInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_copyTransformer = jm_newTransformer_0(l_copyTransformerFactory)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_domSource = DOMSource__new_1(l_document)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isFile_0(l_file) <> 0) Then
            jm_delete_0(l_file)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_createNewFile_0(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_dataOutputStream = jm_getInstanceForAbFile_1__hO(DataOutputStreamFactory__s_getInstance_0(), l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_streamResult = StreamResult__new_1(l_dataOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_transform_2__hOO(l_copyTransformer, l_domSource, l_streamResult)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_flush_0(l_dataOutputStream)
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
    jsave_N70172 = jexc
    jexc = 0
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_dataOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N70172
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

