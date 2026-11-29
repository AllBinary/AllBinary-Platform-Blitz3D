; jpackage org.allbinary.logic.communication.smtp.info
; jclass BasicEmailInfo extends Object
; jfield BasicEmailInfo logUtil subject textBody emailServerConfigurationInterface
Global BasicEmailInfo__sinit% = 0
Function BasicEmailInfo__clinit%()
    If (BasicEmailInfo__sinit <> 0) Then
        Return 0
    EndIf
    BasicEmailInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicEmailInfo__initFields%(this%)
    BasicEmailInfo__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicEmailInfo__init_2%(this%, p_subject%, p_textBody%)
    Local l_subject%, l_textBody%, l_commonStrings%
    l_subject = p_subject
    l_textBody = p_textBody
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEmailInfo__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(BasicEmailInfo__uget_logUtil(this), jgetf_START(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    BasicEmailInfo__uset_subject(this, l_subject)
    BasicEmailInfo__uset_textBody(this, l_textBody)
    Return 0
    Return 0
End Function
Function BasicEmailInfo__new_2%(p_subject%, p_textBody%)
    Local this%
    BasicEmailInfo__clinit()
    this = jnew(jcid_BasicEmailInfo, jsize_BasicEmailInfo)
    BasicEmailInfo__init_2(this, p_subject, p_textBody)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicEmailInfo__m_getSubject_0%(this%)
    Return BasicEmailInfo__uget_subject(this)
    Return 0
    Return 0
End Function
Function BasicEmailInfo__m_getTextBody_0%(this%)
    Return BasicEmailInfo__uget_textBody(this)
    Return 0
    Return 0
End Function
Function BasicEmailInfo__m_getEmailServerConfigurationInterface_0%(this%)
    Return BasicEmailInfo__uget_emailServerConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function BasicEmailInfo__m_setEmailServerConfigurationInterface_1__pO%(this%, p_emailServerConfigurationInterface%)
    Local l_emailServerConfigurationInterface%
    l_emailServerConfigurationInterface = p_emailServerConfigurationInterface
    BasicEmailInfo__uset_emailServerConfigurationInterface(this, l_emailServerConfigurationInterface)
    Return 0
    Return 0
End Function
Function BasicEmailInfo__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getEmailServerConfigurationInterface_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8acb071cf11b6ae5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getSubject_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_af9cc4130abfc730))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getTextBody_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function BasicEmailInfo__m_init_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_8acb071cf11b6ae5 "Subject: ~000A"
; jstr jls_af9cc4130abfc730 "~000AText Body: ~000A"

