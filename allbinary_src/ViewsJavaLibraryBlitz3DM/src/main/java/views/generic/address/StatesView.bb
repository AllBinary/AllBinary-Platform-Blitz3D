; jpackage views.generic.address
; jclass StatesView extends Object implements DomNodeInterface
; jfield StatesView logUtil commonStrings
Global StatesView__sinit% = 0
Function StatesView__clinit%()
    If (StatesView__sinit <> 0) Then
        Return 0
    EndIf
    StatesView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StatesView__initFields%(this%)
    StatesView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StatesView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StatesView__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StatesView__initFields(this)
    Return 0
    Return 0
End Function
Function StatesView__new_0%()
    Local this%
    StatesView__clinit()
    this = jnew(jcid_StatesView, jsize_StatesView)
    StatesView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StatesView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_statesFile%, l_lineReader%, l_option%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_node = jm_createElement_1__hS(l_document, StreetAddressData__sget_STATES())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_statesFile = jr_concat(jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_LINEDATAPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())), jr_str(jls_16d1b47df5b61fee))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_lineReader = LineReader__new_1(l_statesFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_hasNext_0(l_lineReader) <> 0)
            l_option = jm_next_0(l_lineReader)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, StreetAddressData__sget_STATE(), l_option))
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(StatesView__uget_logUtil(this), jgetf_FAILURE(StatesView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_16d1b47df5b61fee "states.txt"
; jstr jls_9bed7bde36131d90 "toXmlNode"

