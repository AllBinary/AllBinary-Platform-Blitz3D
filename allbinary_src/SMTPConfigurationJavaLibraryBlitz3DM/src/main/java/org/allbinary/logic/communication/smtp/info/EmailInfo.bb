; jpackage org.allbinary.logic.communication.smtp.info
; jclass EmailInfo extends Object
; jfield EmailInfo logUtil basicEmailInfo htmlAttachment contentBase
Global EmailInfo__sinit% = 0
Function EmailInfo__clinit%()
    If (EmailInfo__sinit <> 0) Then
        Return 0
    EndIf
    EmailInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function EmailInfo__initFields%(this%)
    EmailInfo__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmailInfo__init_1%(this%, p_basicEmailInfo%)
    Local l_basicEmailInfo%, l_commonStrings%
    l_basicEmailInfo = p_basicEmailInfo
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailInfo__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(EmailInfo__uget_logUtil(this), jgetf_START(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_init_3__hONN(this, l_basicEmailInfo, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmailInfo__new_1%(p_basicEmailInfo%)
    Local this%
    EmailInfo__clinit()
    this = jnew(jcid_EmailInfo, jsize_EmailInfo)
    EmailInfo__init_1(this, p_basicEmailInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailInfo__init_3%(this%, p_basicEmailInfo%, p_htmlAttachment%, p_contentBase%)
    Local l_basicEmailInfo%, l_htmlAttachment%, l_contentBase%, l_commonStrings%
    l_basicEmailInfo = p_basicEmailInfo
    l_htmlAttachment = p_htmlAttachment
    l_contentBase = p_contentBase
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailInfo__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(EmailInfo__uget_logUtil(this), jgetf_START(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_init_3__hONN(this, l_basicEmailInfo, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmailInfo__new_3%(p_basicEmailInfo%, p_htmlAttachment%, p_contentBase%)
    Local this%
    EmailInfo__clinit()
    this = jnew(jcid_EmailInfo, jsize_EmailInfo)
    EmailInfo__init_3(this, p_basicEmailInfo, p_htmlAttachment, p_contentBase)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailInfo__m_init_3__pOSS%(this%, p_basicEmailInfo%, p_htmlAttachment%, p_contentBase%)
    Local l_basicEmailInfo%, l_htmlAttachment%, l_contentBase%
    l_basicEmailInfo = p_basicEmailInfo
    l_htmlAttachment = p_htmlAttachment
    l_contentBase = p_contentBase
    EmailInfo__uset_basicEmailInfo(this, l_basicEmailInfo)
    EmailInfo__uset_htmlAttachment(this, l_htmlAttachment)
    EmailInfo__uset_contentBase(this, l_contentBase)
    Return 0
    Return 0
End Function
Function EmailInfo__m_getBasicEmailInfo_0%(this%)
    Return EmailInfo__uget_basicEmailInfo(this)
    Return 0
    Return 0
End Function
Function EmailInfo__m_getHtmlAttachment_0%(this%)
    Return EmailInfo__uget_htmlAttachment(this)
    Return 0
    Return 0
End Function
Function EmailInfo__m_getContentBase_0%(this%)
    Return EmailInfo__uget_contentBase(this)
    Return 0
    Return 0
End Function
Function EmailInfo__m_toString_0%(this%)
    Return jr_concat(jr_str(jls_93bb754a83e91b08), jm_toString_0(jm_getBasicEmailInfo_0(this)))
    Return 0
    Return 0
End Function
; jstr jls_93bb754a83e91b08 "Email Info: ~000A "

