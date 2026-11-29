; jpackage org.allbinary.logic.communication.smtp
; jclass EmailsNotUsed extends Object implements DomNodeInterface
; jfield EmailsNotUsed logUtil commonStrings emailInfoVector
Global EmailsNotUsed__sinit% = 0
Function EmailsNotUsed__clinit%()
    If (EmailsNotUsed__sinit <> 0) Then
        Return 0
    EndIf
    EmailsNotUsed__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function EmailsNotUsed__initFields%(this%)
    EmailsNotUsed__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailsNotUsed__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmailsNotUsed__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailsNotUsed__initFields(this)
    EmailsNotUsed__uset_emailInfoVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmailsNotUsed__new_0%()
    Local this%
    EmailsNotUsed__clinit()
    this = jnew(jcid_EmailsNotUsed, jsize_EmailsNotUsed)
    EmailsNotUsed__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailsNotUsed__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_size%, l_index%, jfirst_N70765%, l_email%, l_emailNode%, jt_0%
    Local l_e%, l_error%
    l_document = p_document
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(EmailsNotUsed__uget_logUtil(this), jgetf_START(EmailsNotUsed__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_node = jm_createElement_1__hS(l_document, EmailData__sget_NAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(EmailsNotUsed__uget_emailInfoVector(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N70765 = 1
        Repeat
            If (Not jfirst_N70765) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70765 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_email = jm_get_1__hI(EmailsNotUsed__uget_emailInfoVector(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_emailNode = jm_toXmlNode_1__hO(l_email, l_document)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_emailNode <> 0) Then
                jm_appendChild_1__hO(l_node, l_emailNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(EmailsNotUsed__uget_logUtil(this), jgetf_END(EmailsNotUsed__uget_commonStrings(this)), this, jr_str(jls_22e5e39834359c16))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(EmailsNotUsed__uget_logUtil(this), jgetf_EXCEPTION(EmailsNotUsed__uget_commonStrings(this)), this, jr_str(jls_22e5e39834359c16), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_error = jr_str(jls_de8db8dd677b38e1)
        Return BasicErrorNodeUtil__s_get_2__hOS(l_document, l_error)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_22e5e39834359c16 "toXmlNode()"
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_de8db8dd677b38e1 "Error Processing Order.  Please contact us if error persists.<p/>"

