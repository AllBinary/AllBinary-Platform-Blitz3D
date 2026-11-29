; jpackage org.allbinary.logic.communication.smtp
; jclass AbEmail extends Object implements EmailInterface
; jfield AbEmail email
Global AbEmail__sinit% = 0
Function AbEmail__clinit%()
    If (AbEmail__sinit <> 0) Then
        Return 0
    EndIf
    AbEmail__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbEmail__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbEmail__init_7%(this%, p_server%, p_from%, p_to%, p_subject%, p_textBody%, p_htmlAttachment%, p_contentBase%)
    Local l_server%, l_from%, l_to%, l_subject%, l_textBody%, l_htmlAttachment%, l_contentBase%
    l_server = p_server
    l_from = p_from
    l_to = p_to
    l_subject = p_subject
    l_textBody = p_textBody
    l_htmlAttachment = p_htmlAttachment
    l_contentBase = p_contentBase
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbEmail__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        AbEmail__uset_email(this, Email__new_8(l_from, l_to, l_subject, l_server, l_textBody, l_htmlAttachment, l_contentBase, 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        AbEmail__uset_email(this, Email__new_7(l_from, l_to, l_subject, l_server, l_textBody, l_htmlAttachment, l_contentBase))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AbEmail__new_7%(p_server%, p_from%, p_to%, p_subject%, p_textBody%, p_htmlAttachment%, p_contentBase%)
    Local this%
    AbEmail__clinit()
    this = jnew(jcid_AbEmail, jsize_AbEmail)
    AbEmail__init_7(this, p_server, p_from, p_to, p_subject, p_textBody, p_htmlAttachment, p_contentBase)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbEmail__m_getMimeMessage_0%(this%)
    Return jm_getMimeMessage_0(AbEmail__uget_email(this))
    Return 0
    Return 0
End Function
Function AbEmail__m_getDebugInfo_0%(this%)
    Return jm_getDebugInfo_0(AbEmail__uget_email(this))
    Return 0
    Return 0
End Function
Function AbEmail__m_log_0%(this%)
    Return jm_log_0(AbEmail__uget_email(this))
    Return 0
    Return 0
End Function
Function AbEmail__m_toHashMap_0%(this%)
    Return jm_toHashMap_0(AbEmail__uget_email(this))
    Return 0
    Return 0
End Function
Function AbEmail__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return jm_toXmlNode_1__hO(AbEmail__uget_email(this), l_document)
    Return 0
    Return 0
End Function
Function AbEmail__m_getEmail_0%(this%)
    Return AbEmail__uget_email(this)
    Return 0
    Return 0
End Function
Function AbEmail__m_toXmlDoc_0%(this%)
    Return jm_toXmlDoc_0(AbEmail__uget_email(this))
    Return 0
    Return 0
End Function

