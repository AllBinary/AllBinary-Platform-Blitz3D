; jpackage org.allbinary.logic.communication.smtp.info
; jclass StoreEmailInfo extends BasicEmailInfo
; jfield StoreEmailInfo logUtil storeFrontInterface
Global StoreEmailInfo__sinit% = 0
Function StoreEmailInfo__clinit%()
    If (StoreEmailInfo__sinit <> 0) Then
        Return 0
    EndIf
    StoreEmailInfo__sinit = 1
    BasicEmailInfo__clinit()
    Return 0
    Return 0
End Function
Function StoreEmailInfo__initFields%(this%)
    StoreEmailInfo__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreEmailInfo__init_3%(this%, p_storeFrontInterface%, p_subject%, p_textBody%)
    Local l_storeFrontInterface%, l_subject%, l_textBody%, l_commonStrings%
    l_storeFrontInterface = p_storeFrontInterface
    l_subject = p_subject
    l_textBody = p_textBody
    BasicEmailInfo__init_2(this, l_subject, l_textBody)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreEmailInfo__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(StoreEmailInfo__uget_logUtil(this), jgetf_START(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    StoreEmailInfo__uset_storeFrontInterface(this, l_storeFrontInterface)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreEmailInfo__new_3%(p_storeFrontInterface%, p_subject%, p_textBody%)
    Local this%
    StoreEmailInfo__clinit()
    this = jnew(jcid_StoreEmailInfo, jsize_StoreEmailInfo)
    StoreEmailInfo__init_3(this, p_storeFrontInterface, p_subject, p_textBody)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreEmailInfo__m_init_0%(this%)
    Local l_contextConfigurationInterface%, l_emailServerConfigurationInterface%
    l_contextConfigurationInterface = jm_getContextConfigurationInterface_0(StoreEmailInfo__uget_storeFrontInterface(this))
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

