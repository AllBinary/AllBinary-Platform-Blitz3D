; jpackage org.allbinary.business.user.modules.configuration
; jclass UserConfigurationData extends Object
Global UserConfigurationData__sinit% = 0
Global UserConfigurationData__sv_NAME% = 0
Function UserConfigurationData__sget_NAME%()
    UserConfigurationData__clinit()
    Return UserConfigurationData__sv_NAME
    Return 0
End Function
Function UserConfigurationData__sset_NAME%(v%)
    UserConfigurationData__clinit()
    UserConfigurationData__sv_NAME = v
    Return v
    Return 0
End Function
Global UserConfigurationData__sv_UNCRYPTED_EXTENSION% = 0
Function UserConfigurationData__sget_UNCRYPTED_EXTENSION%()
    UserConfigurationData__clinit()
    Return UserConfigurationData__sv_UNCRYPTED_EXTENSION
    Return 0
End Function
Function UserConfigurationData__sset_UNCRYPTED_EXTENSION%(v%)
    UserConfigurationData__clinit()
    UserConfigurationData__sv_UNCRYPTED_EXTENSION = v
    Return v
    Return 0
End Function
Global UserConfigurationData__sv_ENCRYPTED_EXTENSION% = 0
Function UserConfigurationData__sget_ENCRYPTED_EXTENSION%()
    UserConfigurationData__clinit()
    Return UserConfigurationData__sv_ENCRYPTED_EXTENSION
    Return 0
End Function
Function UserConfigurationData__sset_ENCRYPTED_EXTENSION%(v%)
    UserConfigurationData__clinit()
    UserConfigurationData__sv_ENCRYPTED_EXTENSION = v
    Return v
    Return 0
End Function
Function UserConfigurationData__clinit%()
    If (UserConfigurationData__sinit <> 0) Then
        Return 0
    EndIf
    UserConfigurationData__sinit = 1
    Object__clinit()
    UserConfigurationData__sv_NAME = jr_str(jls_4657f0b7178f595c)
    UserConfigurationData__sv_UNCRYPTED_EXTENSION = jgetf_UNCRYPTED_EXTENSION(CommonDataFileStrings__s_getInstance_0())
    UserConfigurationData__sv_ENCRYPTED_EXTENSION = jgetf_ENCRYPTED_EXTENSION(CommonDataFileStrings__s_getInstance_0())
    Return 0
    Return 0
End Function
Function UserConfigurationData__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserConfigurationData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserConfigurationData__initFields(this)
    Return 0
    Return 0
End Function
Function UserConfigurationData__new_0%()
    Local this%
    UserConfigurationData__clinit()
    this = jnew(jcid_UserConfigurationData, jsize_UserConfigurationData)
    UserConfigurationData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_4657f0b7178f595c "USER_CONFIGURATION_NAME"

