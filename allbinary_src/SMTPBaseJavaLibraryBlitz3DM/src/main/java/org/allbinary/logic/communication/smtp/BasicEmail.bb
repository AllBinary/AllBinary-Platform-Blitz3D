; jpackage org.allbinary.logic.communication.smtp
; jclass BasicEmail extends Object implements EmailInterface
; jfield BasicEmail email
Global BasicEmail__sinit% = 0
Function BasicEmail__clinit%()
    If (BasicEmail__sinit <> 0) Then
        Return 0
    EndIf
    BasicEmail__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicEmail__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicEmail__init_2%(this%, p_emailInfo%, p_to%)
    Local l_emailInfo%, l_to%, l_basicEmailInfo%
    l_emailInfo = p_emailInfo
    l_to = p_to
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEmail__initFields(this)
    l_basicEmailInfo = jm_getBasicEmailInfo_0(l_emailInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEmail__uset_email(this, AbEmail__new_7(jm_getSmtpServer_0(jm_getEmailServerConfigurationInterface_0(l_basicEmailInfo)), jm_getAccountName_0(jm_getEmailServerConfigurationInterface_0(l_basicEmailInfo)), l_to, jm_getSubject_0(l_basicEmailInfo), jm_getTextBody_0(l_basicEmailInfo), jm_getHtmlAttachment_0(l_emailInfo), jm_getContentBase_0(l_emailInfo)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicEmail__new_2%(p_emailInfo%, p_to%)
    Local this%
    BasicEmail__clinit()
    this = jnew(jcid_BasicEmail, jsize_BasicEmail)
    BasicEmail__init_2(this, p_emailInfo, p_to)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicEmail__m_getEmail_0%(this%)
    Return jm_getEmail_0(BasicEmail__uget_email(this))
    Return 0
    Return 0
End Function
Function BasicEmail__m_getMimeMessage_0%(this%)
    Return jm_getMimeMessage_0(BasicEmail__uget_email(this))
    Return 0
    Return 0
End Function
Function BasicEmail__m_getDebugInfo_0%(this%)
    Return jm_getDebugInfo_0(BasicEmail__uget_email(this))
    Return 0
    Return 0
End Function
Function BasicEmail__m_log_0%(this%)
    Return jm_log_0(BasicEmail__uget_email(this))
    Return 0
    Return 0
End Function
Function BasicEmail__m_toHashMap_0%(this%)
    Return jm_toHashMap_0(BasicEmail__uget_email(this))
    Return 0
    Return 0
End Function
Function BasicEmail__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return jm_toXmlNode_1__hO(BasicEmail__uget_email(this), l_document)
    Return 0
    Return 0
End Function
Function BasicEmail__m_toXmlDoc_0%(this%)
    Return jm_toXmlDoc_0(BasicEmail__uget_email(this))
    Return 0
    Return 0
End Function

