; jpackage org.allbinary.logic.system.hardware.components.interfaces
; jclass NoHardwareComponent extends Object implements HardwareComponentInterface
Global NoHardwareComponent__sinit% = 0
Global NoHardwareComponent__sv_instance% = 0
Function NoHardwareComponent__sget_instance%()
    NoHardwareComponent__clinit()
    Return NoHardwareComponent__sv_instance
    Return 0
End Function
Function NoHardwareComponent__sset_instance%(v%)
    NoHardwareComponent__clinit()
    NoHardwareComponent__sv_instance = v
    Return v
    Return 0
End Function
Function NoHardwareComponent__clinit%()
    If (NoHardwareComponent__sinit <> 0) Then
        Return 0
    EndIf
    NoHardwareComponent__sinit = 1
    Object__clinit()
    NoHardwareComponent__sv_instance = NoHardwareComponent__new_0()
    Return 0
    Return 0
End Function
Function NoHardwareComponent__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoHardwareComponent__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoHardwareComponent__initFields(this)
    Return 0
End Function
Function NoHardwareComponent__new_0%()
    Local this%
    NoHardwareComponent__clinit()
    this = jnew(jcid_NoHardwareComponent, jsize_NoHardwareComponent)
    NoHardwareComponent__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoHardwareComponent__s_getInstance_0%()
    NoHardwareComponent__clinit()
    Return NoHardwareComponent__sget_instance()
    Return 0
    Return 0
End Function
Function NoHardwareComponent__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    If (this = l_componentInterface) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function NoHardwareComponent__m_toString_0%(this%)
    Return jgetf_NULL_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

