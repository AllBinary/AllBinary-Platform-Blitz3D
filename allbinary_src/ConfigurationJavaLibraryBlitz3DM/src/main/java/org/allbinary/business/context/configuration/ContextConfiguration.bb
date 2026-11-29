; jpackage org.allbinary.business.context.configuration
; jclass ContextConfiguration extends Object implements ContextConfigurationInterface
; jfield ContextConfiguration logUtil commonStrings emailServerConfigurationInterface
Global ContextConfiguration__sinit% = 0
Function ContextConfiguration__clinit%()
    If (ContextConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    ContextConfiguration__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ContextConfiguration__initFields%(this%)
    ContextConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfiguration__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ContextConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfiguration__initFields(this)
    jm_putF_3__hSOS(ContextConfiguration__uget_logUtil(this), jgetf_START(ContextConfiguration__uget_commonStrings(this)), this, jr_str(jls_5594eeb2e845a752))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEmailServerConfigurationInterface_1__hO(this, EmailServerConfiguration__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ContextConfiguration__new_0%()
    Local this%
    ContextConfiguration__clinit()
    this = jnew(jcid_ContextConfiguration, jsize_ContextConfiguration)
    ContextConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ContextConfiguration__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfiguration__initFields(this)
    jm_putF_3__hSOS(ContextConfiguration__uget_logUtil(this), jgetf_START(ContextConfiguration__uget_commonStrings(this)), this, jr_str(jls_80a27ba7c5c7a12f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEmailServerConfigurationInterface_1__hO(this, EmailServerConfiguration__new_1(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ContextConfiguration__new_1%(p_hashMap%)
    Local this%
    ContextConfiguration__clinit()
    this = jnew(jcid_ContextConfiguration, jsize_ContextConfiguration)
    ContextConfiguration__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ContextConfiguration__m_getEmailServerConfigurationInterface_0%(this%)
    Return ContextConfiguration__uget_emailServerConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function ContextConfiguration__m_setEmailServerConfigurationInterface_1__pO%(this%, p_emailServerConfigurationInterface%)
    Local l_emailServerConfigurationInterface%
    l_emailServerConfigurationInterface = p_emailServerConfigurationInterface
    ContextConfiguration__uset_emailServerConfigurationInterface(this, l_emailServerConfigurationInterface)
    Return 0
    Return 0
End Function
; jstr jls_5594eeb2e845a752 "ContextConfiguration"
; jstr jls_80a27ba7c5c7a12f "ContextConfiguration(HashMap)"

