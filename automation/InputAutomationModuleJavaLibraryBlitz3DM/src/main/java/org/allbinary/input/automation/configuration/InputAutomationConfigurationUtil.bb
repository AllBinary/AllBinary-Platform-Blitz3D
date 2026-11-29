; jpackage org.allbinary.input.automation.configuration
; jclass InputAutomationConfigurationUtil extends Object
Global InputAutomationConfigurationUtil__sinit% = 0
Function InputAutomationConfigurationUtil__clinit%()
    If (InputAutomationConfigurationUtil__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationConfigurationUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationConfigurationUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationConfigurationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationConfigurationUtil__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationConfigurationUtil__new_0%()
    Local this%
    InputAutomationConfigurationUtil__clinit()
    this = jnew(jcid_InputAutomationConfigurationUtil, jsize_InputAutomationConfigurationUtil)
    InputAutomationConfigurationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationConfigurationUtil__s_getChangeEvent_1__pO%(p_inputAutomationModuleInterface%)
    Local l_inputAutomationModuleInterface%, l_inputAutomationModuleConfiguration%, l_inputAutomationConfigurationModuleChangeEvent%
    InputAutomationConfigurationUtil__clinit()
    l_inputAutomationModuleInterface = p_inputAutomationModuleInterface
    l_inputAutomationModuleConfiguration = InputAutomationModuleConfiguration__new_1(l_inputAutomationModuleInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputAutomationConfigurationModuleChangeEvent = InputAutomationConfigurationModuleChangeEvent__new_1(l_inputAutomationModuleConfiguration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_inputAutomationConfigurationModuleChangeEvent
    Return 0
    Return 0
End Function

