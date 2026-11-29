; jpackage org.allbinary.logic.system.security.licensing
; jclass InputAutomationClientInformation extends AbeClientInformation
Global InputAutomationClientInformation__sinit% = 0
Function InputAutomationClientInformation__clinit%()
    If (InputAutomationClientInformation__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationClientInformation__sinit = 1
    AbeClientInformation__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationClientInformation__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationClientInformation__init_0%(this%)
    AbeClientInformation__init_4(this, jr_str(jls_08f42260e3dd3cf2), jr_str(jls_25e64aa754c310d4), jr_str(jls_ab65ceec82680c96), jr_str(jls_b97267fa7855e044))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationClientInformation__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationClientInformation__new_0%()
    Local this%
    InputAutomationClientInformation__clinit()
    this = jnew(jcid_InputAutomationClientInformation, jsize_InputAutomationClientInformation)
    InputAutomationClientInformation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_08f42260e3dd3cf2 "InputAutomationTool"
; jstr jls_25e64aa754c310d4 "0.0.1"
; jstr jls_ab65ceec82680c96 "InputAutomationTool 0.0.1"
; jstr jls_b97267fa7855e044 "IA"

