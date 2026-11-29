; jpackage org.allbinary.data.tree.dom
; jclass BasicErrorNodeUtil extends Object
Global BasicErrorNodeUtil__sinit% = 0
Function BasicErrorNodeUtil__clinit%()
    If (BasicErrorNodeUtil__sinit <> 0) Then
        Return 0
    EndIf
    BasicErrorNodeUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicErrorNodeUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicErrorNodeUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicErrorNodeUtil__initFields(this)
    Return 0
    Return 0
End Function
Function BasicErrorNodeUtil__new_0%()
    Local this%
    BasicErrorNodeUtil__clinit()
    this = jnew(jcid_BasicErrorNodeUtil, jsize_BasicErrorNodeUtil)
    BasicErrorNodeUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicErrorNodeUtil__s_get_2__pOS%(p_document%, p_errorText%)
    Local l_document%, l_errorText%, l_node%, jt_0%, l_e%
    BasicErrorNodeUtil__clinit()
    l_document = p_document
    l_errorText = p_errorText
    Repeat
        l_node = jm_createElement_1__hS(l_document, jgetf_NAME(ErrorData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_TEXT(ErrorData__s_getInstance_0()), l_errorText))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_node
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(Exception__new_1(jr_str(jls_b4a0f0c3ea200336)))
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
; jstr jls_b4a0f0c3ea200336 "Error Node Creation Failure"

