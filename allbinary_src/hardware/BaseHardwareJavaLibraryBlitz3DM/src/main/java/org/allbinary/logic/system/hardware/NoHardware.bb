; jpackage org.allbinary.logic.system.hardware
; jclass NoHardware extends Object implements HardwareInterface
Global NoHardware__sinit% = 0
Global NoHardware__sv_instance% = 0
Function NoHardware__sget_instance%()
    NoHardware__clinit()
    Return NoHardware__sv_instance
    Return 0
End Function
Function NoHardware__sset_instance%(v%)
    NoHardware__clinit()
    NoHardware__sv_instance = v
    Return v
    Return 0
End Function
Function NoHardware__clinit%()
    If (NoHardware__sinit <> 0) Then
        Return 0
    EndIf
    NoHardware__sinit = 1
    Object__clinit()
    NoHardware__sv_instance = NoHardware__new_0()
    Return 0
    Return 0
End Function
Function NoHardware__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoHardware__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoHardware__initFields(this)
    Return 0
End Function
Function NoHardware__new_0%()
    Local this%
    NoHardware__clinit()
    this = jnew(jcid_NoHardware, jsize_NoHardware)
    NoHardware__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoHardware__s_getInstance_0%()
    NoHardware__clinit()
    Return NoHardware__sget_instance()
    Return 0
    Return 0
End Function
Function NoHardware__m_getComponent_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return NoHardwareComponent__s_getInstance_0()
    Return 0
    Return 0
End Function
Function NoHardware__m_toString_0%(this%)
    Return jr_str(jls_751b97ec88266669)
    Return 0
    Return 0
End Function
Function NoHardware__m_compareTo_1__pO%(this%, p_hardwareInterface%)
    Local l_hardwareInterface%
    l_hardwareInterface = p_hardwareInterface
    Return 1
    Return 0
    Return 0
End Function
Function NoHardware__m_difference_1__pO%(this%, p_hardwareInterface%)
    Local l_hardwareInterface%
    l_hardwareInterface = p_hardwareInterface
    Return jgetf_NULL_TABLE(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
; jstr jls_751b97ec88266669 "No Hardware"

