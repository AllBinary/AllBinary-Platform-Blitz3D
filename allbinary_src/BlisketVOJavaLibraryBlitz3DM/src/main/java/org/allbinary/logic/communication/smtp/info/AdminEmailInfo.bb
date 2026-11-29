; jpackage org.allbinary.logic.communication.smtp.info
; jclass AdminEmailInfo extends BasicEmailInfo
; jfield AdminEmailInfo logUtil
Global AdminEmailInfo__sinit% = 0
Function AdminEmailInfo__clinit%()
    If (AdminEmailInfo__sinit <> 0) Then
        Return 0
    EndIf
    AdminEmailInfo__sinit = 1
    BasicEmailInfo__clinit()
    Return 0
    Return 0
End Function
Function AdminEmailInfo__initFields%(this%)
    AdminEmailInfo__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminEmailInfo__init_2%(this%, p_subject%, p_textBody%)
    Local l_subject%, l_textBody%, l_commonStrings%
    l_subject = p_subject
    l_textBody = p_textBody
    BasicEmailInfo__init_2(this, l_subject, l_textBody)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminEmailInfo__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(AdminEmailInfo__uget_logUtil(this), jgetf_START(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminEmailInfo__new_2%(p_subject%, p_textBody%)
    Local this%
    AdminEmailInfo__clinit()
    this = jnew(jcid_AdminEmailInfo, jsize_AdminEmailInfo)
    AdminEmailInfo__init_2(this, p_subject, p_textBody)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdminEmailInfo__m_init_0%(this%)
    Local l_adminConfigurationInterface%, l_contextConfigurationInterface%, l_emailServerConfigurationInterface%
    l_adminConfigurationInterface = AdminConfiguration__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_contextConfigurationInterface = jm_getContextConfigurationInterface_0(l_adminConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_emailServerConfigurationInterface = jm_getEmailServerConfigurationInterface_0(l_contextConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEmailServerConfigurationInterface_1__hO(this, l_emailServerConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

