; jpackage org.allbinary.logic.system.os.android
; jclass AndroidOS extends GenericOperatingSystem
; jfield AndroidOS stringBuffer DEVICE_ID DEVICE_SOFTWARE_VERSION LINE_1_NUMBER OUYA
Global AndroidOS__sinit% = 0
Function AndroidOS__clinit%()
    If (AndroidOS__sinit <> 0) Then
        Return 0
    EndIf
    AndroidOS__sinit = 1
    GenericOperatingSystem__clinit()
    Return 0
    Return 0
End Function
Function AndroidOS__initFields%(this%)
    AndroidOS__uset_stringBuffer(this, StringMaker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidOS__uset_DEVICE_ID(this, jr_str(jls_d0263c6cf0769cab))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidOS__uset_DEVICE_SOFTWARE_VERSION(this, jr_str(jls_23d36da8b4879d03))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidOS__uset_LINE_1_NUMBER(this, jr_str(jls_85a19917394f1b85))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidOS__uset_OUYA(this, jr_str(jls_3e96dd31537a58a3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidOS__init_0%(this%)
    Local l_SDK_VERSION%, l_properties%, l_commonStrings%
    GenericOperatingSystem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidOS__initFields(this)
    l_SDK_VERSION = jm_getVersion_0(AndroidInfoFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_SDK_VERSION > 10) Then
        AndroidOS__uset_scalable(this, 1)
    EndIf
    l_properties = AndroidSystemProperties__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), AndroidOS__uget_DEVICE_ID(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getDeviceId_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), AndroidOS__uget_DEVICE_SOFTWARE_VERSION(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getDeviceSoftwareVersion_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), AndroidOS__uget_LINE_1_NUMBER(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getLine1Number_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_2491229aff779620))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getNetworkCountryIso_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_a0d976ce1435902a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getNetworkOperator_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_8a7a79602f478845))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getNetworkOperatorName_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_c1e491f4da0785b1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(AndroidOS__uget_stringBuffer(this), jm_getNetworkType_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_e169eabbbecb39be))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(AndroidOS__uget_stringBuffer(this), jm_getPhoneType_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_6d8623aa3e011553))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getSimCountryIso_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_0d6a516414041781))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getSimOperator_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_d36945dd75210a33))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getSimOperatorName_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_b2de4e9fb17ea3d1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getSimSerialNumber_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_5369afa1f7fe3365))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getSubscriberId_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_5c83e4500c634545))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getVoiceMailAlphaTag_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jr_str(jls_cc9c24995c2ceedc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jm_getVoiceMailNumber_0(l_properties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AndroidOS__uget_stringBuffer(this), jgetf_SPACE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidOS__new_0%()
    Local this%
    AndroidOS__clinit()
    this = jnew(jcid_AndroidOS, jsize_AndroidOS)
    AndroidOS__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidOS__m_isOverScan_0%(this%)
    Local l_properties%
    l_properties = AndroidSystemProperties__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_indexOf_1__hS(jm_toLowerCase_0(jm_getDevice_0(l_properties)), AndroidOS__uget_OUYA(this)) >= 0) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AndroidOS__m_getOverScanXPercent_0%(this%)
    Return 90
    Return 0
    Return 0
End Function
Function AndroidOS__m_getOverScanYPercent_0%(this%)
    Return 90
    Return 0
    Return 0
End Function
Function AndroidOS__m_toString_0%(this%)
    Local l_osBuffer%
    l_osBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, GenericOperatingSystem__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, jr_str(jls_7a7e69bf03a5e56f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, jm_toString_0(AndroidOS__uget_stringBuffer(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_osBuffer)
    Return 0
    Return 0
End Function
; jstr jls_0d6a516414041781 "SimOperator"
; jstr jls_23d36da8b4879d03 "DeviceSoftwareVersion"
; jstr jls_2491229aff779620 "NetworkCountryIso"
; jstr jls_3e96dd31537a58a3 "ouya"
; jstr jls_5369afa1f7fe3365 "SubscriberId"
; jstr jls_5c83e4500c634545 "VoiceMailAlphaTag"
; jstr jls_6d8623aa3e011553 "SimCountryIso"
; jstr jls_7a7e69bf03a5e56f "Other System Info: ~000A"
; jstr jls_85a19917394f1b85 "Line1Number"
; jstr jls_8a7a79602f478845 "NetworkOperatorName"
; jstr jls_a0d976ce1435902a "NetworkOperator"
; jstr jls_b2de4e9fb17ea3d1 "SimSerialNumber"
; jstr jls_c1e491f4da0785b1 "NetworkType"
; jstr jls_cc9c24995c2ceedc "VoiceMailNumber"
; jstr jls_d0263c6cf0769cab "DeviceId"
; jstr jls_d36945dd75210a33 "SimOperatorName"
; jstr jls_e169eabbbecb39be "PhoneType"

