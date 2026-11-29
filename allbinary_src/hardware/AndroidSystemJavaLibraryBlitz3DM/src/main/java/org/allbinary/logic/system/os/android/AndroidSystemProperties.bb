; jpackage org.allbinary.logic.system.os.android
; jclass AndroidSystemProperties extends Object
; jfield AndroidSystemProperties commonStrings
Global AndroidSystemProperties__sinit% = 0
Global AndroidSystemProperties__sv_SINGLETON% = 0
Function AndroidSystemProperties__sget_SINGLETON%()
    AndroidSystemProperties__clinit()
    Return AndroidSystemProperties__sv_SINGLETON
    Return 0
End Function
Function AndroidSystemProperties__sset_SINGLETON%(v%)
    AndroidSystemProperties__clinit()
    AndroidSystemProperties__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function AndroidSystemProperties__clinit%()
    If (AndroidSystemProperties__sinit <> 0) Then
        Return 0
    EndIf
    AndroidSystemProperties__sinit = 1
    Object__clinit()
    AndroidSystemProperties__sv_SINGLETON = AndroidSystemProperties__new_1(jm_getContext_0(ResourceUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__initFields%(this%)
    AndroidSystemProperties__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__s_getInstance_0%()
    AndroidSystemProperties__clinit()
    Return AndroidSystemProperties__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__init_1%(this%, p_context%)
    Local l_context%
    l_context = p_context
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidSystemProperties__initFields(this)
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__new_1%(p_context%)
    Local this%
    AndroidSystemProperties__clinit()
    this = jnew(jcid_AndroidSystemProperties, jsize_AndroidSystemProperties)
    AndroidSystemProperties__init_1(this, p_context)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidSystemProperties__m_getDeviceId_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getDeviceSoftwareVersion_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getLine1Number_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getNetworkCountryIso_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getNetworkOperator_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getNetworkOperatorName_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getSimCountryIso_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getSimOperator_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getSimOperatorName_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getSimSerialNumber_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getSubscriberId_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getVoiceMailAlphaTag_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getVoiceMailNumber_0%(this%)
    Return jgetf_DISABLE(AndroidSystemProperties__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getNetworkType_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getPhoneType_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getBoard_0%(this%)
    Return Build__sget_BOARD()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getBrand_0%(this%)
    Return Build__sget_BRAND()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getDevice_0%(this%)
    Return Build__sget_DEVICE()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getFingerprint_0%(this%)
    Return Build__sget_FINGERPRINT()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getHost_0%(this%)
    Return Build__sget_HOST()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getId_0%(this%)
    Return Build__sget_ID()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getModel_0%(this%)
    Return Build__sget_MODEL()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getProduct_0%(this%)
    Return Build__sget_PRODUCT()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getTags_0%(this%)
    Return Build__sget_TAGS()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getTime_0%(this%)
    Return Build__sget_TIME()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getType_0%(this%)
    Return Build__sget_TYPE()
    Return 0
    Return 0
End Function
Function AndroidSystemProperties__m_getUser_0%(this%)
    Return Build__sget_USER()
    Return 0
    Return 0
End Function

