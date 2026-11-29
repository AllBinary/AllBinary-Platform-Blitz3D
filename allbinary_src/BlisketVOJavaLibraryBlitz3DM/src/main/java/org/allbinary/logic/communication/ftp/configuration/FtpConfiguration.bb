; jpackage org.allbinary.logic.communication.ftp.configuration
; jclass FtpConfiguration extends Object implements FtpConfigurationInterface
; jfield FtpConfiguration ftpServer ftpPath ftpUserName ftpPassword
Global FtpConfiguration__sinit% = 0
Function FtpConfiguration__clinit%()
    If (FtpConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    FtpConfiguration__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FtpConfiguration__initFields%(this%)
    Return 0
    Return 0
End Function
Function FtpConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FtpConfiguration__initFields(this)
    Return 0
    Return 0
End Function
Function FtpConfiguration__new_0%()
    Local this%
    FtpConfiguration__clinit()
    this = jnew(jcid_FtpConfiguration, jsize_FtpConfiguration)
    FtpConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FtpConfiguration__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FtpConfiguration__initFields(this)
    FtpConfiguration__uset_ftpServer(this, jm_get_1__hS(l_hashMap, FtpConfigurationData__sget_SERVER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FtpConfiguration__uset_ftpPath(this, jm_get_1__hS(l_hashMap, FtpConfigurationData__sget_PATH()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FtpConfiguration__uset_ftpUserName(this, jm_get_1__hS(l_hashMap, FtpConfigurationData__sget_USERNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FtpConfiguration__uset_ftpPassword(this, jm_get_1__hS(l_hashMap, FtpConfigurationData__sget_PASSWORD()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FtpConfiguration__new_1%(p_hashMap%)
    Local this%
    FtpConfiguration__clinit()
    this = jnew(jcid_FtpConfiguration, jsize_FtpConfiguration)
    FtpConfiguration__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FtpConfiguration__m_getServer_0%(this%)
    Return FtpConfiguration__uget_ftpServer(this)
    Return 0
    Return 0
End Function
Function FtpConfiguration__m_getPath_0%(this%)
    Return FtpConfiguration__uget_ftpPath(this)
    Return 0
    Return 0
End Function
Function FtpConfiguration__m_getUserName_0%(this%)
    Return FtpConfiguration__uget_ftpUserName(this)
    Return 0
    Return 0
End Function
Function FtpConfiguration__m_getPassword_0%(this%)
    Return FtpConfiguration__uget_ftpPassword(this)
    Return 0
    Return 0
End Function
Function FtpConfiguration__m_setServer_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    FtpConfiguration__uset_ftpServer(this, l_value)
    Return 0
    Return 0
End Function
Function FtpConfiguration__m_setPath_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    FtpConfiguration__uset_ftpPath(this, l_value)
    Return 0
    Return 0
End Function
Function FtpConfiguration__m_setUserName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    FtpConfiguration__uset_ftpUserName(this, l_value)
    Return 0
    Return 0
End Function
Function FtpConfiguration__m_setPassword_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    FtpConfiguration__uset_ftpPassword(this, l_value)
    Return 0
    Return 0
End Function

