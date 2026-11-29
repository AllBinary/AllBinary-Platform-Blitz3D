; jpackage bundle.input.automation.module.generic
; jclass InputAutomationGenericModuleBundleActivator extends InputAutomationModuleBundleActivator
Global InputAutomationGenericModuleBundleActivator__sinit% = 0
Function InputAutomationGenericModuleBundleActivator__clinit%()
    If (InputAutomationGenericModuleBundleActivator__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationGenericModuleBundleActivator__sinit = 1
    InputAutomationModuleBundleActivator__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationGenericModuleBundleActivator__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationGenericModuleBundleActivator__init_0%(this%)
    InputAutomationModuleBundleActivator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationGenericModuleBundleActivator__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationGenericModuleBundleActivator__new_0%()
    Local this%
    InputAutomationGenericModuleBundleActivator__clinit()
    this = jnew(jcid_InputAutomationGenericModuleBundleActivator, jsize_InputAutomationGenericModuleBundleActivator)
    InputAutomationGenericModuleBundleActivator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationGenericModuleBundleActivator__m_init_0%(this%)
    Local l_inputAutomationGenericModuleServiceFactory%
    l_inputAutomationGenericModuleServiceFactory = InputAutomationGenericModuleServiceFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setInputAutomationModuleInterface_1__hU(this, jm_getInputAutomationModuleInterfaceArray_0(l_inputAutomationGenericModuleServiceFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setServiceFactory_1__hO(this, l_inputAutomationGenericModuleServiceFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

