; jpackage org.allbinary.input.automation.configuration
; jclass InputAutomationConfigurationModuleChangeEvent extends Object
; jfield InputAutomationConfigurationModuleChangeEvent inputAutomationModuleConfiguration
Global InputAutomationConfigurationModuleChangeEvent__sinit% = 0
Function InputAutomationConfigurationModuleChangeEvent__clinit%()
    If (InputAutomationConfigurationModuleChangeEvent__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationConfigurationModuleChangeEvent__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationConfigurationModuleChangeEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationConfigurationModuleChangeEvent__init_1%(this%, p_inputAutomationModuleConfiguration%)
    Local l_inputAutomationModuleConfiguration%
    l_inputAutomationModuleConfiguration = p_inputAutomationModuleConfiguration
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationConfigurationModuleChangeEvent__initFields(this)
    jm_setInputAutomationModuleConfiguration_1__hO(this, l_inputAutomationModuleConfiguration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationConfigurationModuleChangeEvent__new_1%(p_inputAutomationModuleConfiguration%)
    Local this%
    InputAutomationConfigurationModuleChangeEvent__clinit()
    this = jnew(jcid_InputAutomationConfigurationModuleChangeEvent, jsize_InputAutomationConfigurationModuleChangeEvent)
    InputAutomationConfigurationModuleChangeEvent__init_1(this, p_inputAutomationModuleConfiguration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationConfigurationModuleChangeEvent__m_getInputAutomationModuleConfiguration_0%(this%)
    Return InputAutomationConfigurationModuleChangeEvent__uget_inputAutomationModuleConfiguration(this)
    Return 0
    Return 0
End Function
Function InputAutomationConfigurationModuleChangeEvent__m_setInputAutomationModuleConfiguration_1__pO%(this%, p_inputAutomationModuleConfiguration%)
    Local l_inputAutomationModuleConfiguration%
    l_inputAutomationModuleConfiguration = p_inputAutomationModuleConfiguration
    InputAutomationConfigurationModuleChangeEvent__uset_inputAutomationModuleConfiguration(this, l_inputAutomationModuleConfiguration)
    Return 0
    Return 0
End Function

