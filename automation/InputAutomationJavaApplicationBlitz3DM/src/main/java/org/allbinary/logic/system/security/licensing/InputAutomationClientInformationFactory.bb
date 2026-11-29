; jpackage org.allbinary.logic.system.security.licensing
; jclass InputAutomationClientInformationFactory extends Object
Global InputAutomationClientInformationFactory__sinit% = 0
Global InputAutomationClientInformationFactory__sv_instance% = 0
Function InputAutomationClientInformationFactory__sget_instance%()
    InputAutomationClientInformationFactory__clinit()
    Return InputAutomationClientInformationFactory__sv_instance
    Return 0
End Function
Function InputAutomationClientInformationFactory__sset_instance%(v%)
    InputAutomationClientInformationFactory__clinit()
    InputAutomationClientInformationFactory__sv_instance = v
    Return v
    Return 0
End Function
Function InputAutomationClientInformationFactory__clinit%()
    If (InputAutomationClientInformationFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationClientInformationFactory__sinit = 1
    Object__clinit()
    InputAutomationClientInformationFactory__sv_instance = InputAutomationClientInformation__new_0()
    Return 0
    Return 0
End Function
Function InputAutomationClientInformationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationClientInformationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InputAutomationClientInformationFactory__initFields(this)
    Return 0
End Function
Function InputAutomationClientInformationFactory__new_0%()
    Local this%
    InputAutomationClientInformationFactory__clinit()
    this = jnew(jcid_InputAutomationClientInformationFactory, jsize_InputAutomationClientInformationFactory)
    InputAutomationClientInformationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationClientInformationFactory__s_getInstance_0%()
    InputAutomationClientInformationFactory__clinit()
    Return InputAutomationClientInformationFactory__sget_instance()
    Return 0
    Return 0
End Function

