; jpackage org.allbinary.business.context.configuration
; jclass ContextConfigurationData extends Object
; jfield ContextConfigurationData NAME UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
Global ContextConfigurationData__sinit% = 0
Global ContextConfigurationData__sv_instance% = 0
Function ContextConfigurationData__sget_instance%()
    ContextConfigurationData__clinit()
    Return ContextConfigurationData__sv_instance
    Return 0
End Function
Function ContextConfigurationData__sset_instance%(v%)
    ContextConfigurationData__clinit()
    ContextConfigurationData__sv_instance = v
    Return v
    Return 0
End Function
Function ContextConfigurationData__clinit%()
    If (ContextConfigurationData__sinit <> 0) Then
        Return 0
    EndIf
    ContextConfigurationData__sinit = 1
    Object__clinit()
    ContextConfigurationData__sv_instance = ContextConfigurationData__new_0()
    Return 0
    Return 0
End Function
Function ContextConfigurationData__initFields%(this%)
    ContextConfigurationData__uset_NAME(this, jr_str(jls_c18456aab3a51c3b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfigurationData__uset_UNCRYPTED_EXTENSION(this, jgetf_UNCRYPTED_EXTENSION(CommonDataFileStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfigurationData__uset_ENCRYPTED_EXTENSION(this, jgetf_ENCRYPTED_EXTENSION(CommonDataFileStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ContextConfigurationData__s_getInstance_0%()
    ContextConfigurationData__clinit()
    Return ContextConfigurationData__sget_instance()
    Return 0
    Return 0
End Function
Function ContextConfigurationData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfigurationData__initFields(this)
    Return 0
    Return 0
End Function
Function ContextConfigurationData__new_0%()
    Local this%
    ContextConfigurationData__clinit()
    this = jnew(jcid_ContextConfigurationData, jsize_ContextConfigurationData)
    ContextConfigurationData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_c18456aab3a51c3b "CONTEXT_CONFIGURATION_NAME"

