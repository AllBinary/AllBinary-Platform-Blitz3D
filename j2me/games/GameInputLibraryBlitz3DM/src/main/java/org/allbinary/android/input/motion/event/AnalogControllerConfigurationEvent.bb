; jpackage org.allbinary.android.input.motion.event
; jclass AnalogControllerConfigurationEvent extends AllBinaryEventObject
Global AnalogControllerConfigurationEvent__sinit% = 0
Function AnalogControllerConfigurationEvent__clinit%()
    If (AnalogControllerConfigurationEvent__sinit <> 0) Then
        Return 0
    EndIf
    AnalogControllerConfigurationEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationEvent__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogControllerConfigurationEvent__initFields(this)
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationEvent__new_1%(p_anyType%)
    Local this%
    AnalogControllerConfigurationEvent__clinit()
    this = jnew(jcid_AnalogControllerConfigurationEvent, jsize_AnalogControllerConfigurationEvent)
    AnalogControllerConfigurationEvent__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

