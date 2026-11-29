; jpackage org.allbinary.logic.system.hardware.components.linux
; jclass MachineAccessControlAddress extends Object implements HardwareComponentInterface MachineAccessControlAddressInterface
Global MachineAccessControlAddress__sinit% = 0
Function MachineAccessControlAddress__clinit%()
    If (MachineAccessControlAddress__sinit <> 0) Then
        Return 0
    EndIf
    MachineAccessControlAddress__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MachineAccessControlAddress__initFields%(this%)
    Return 0
    Return 0
End Function
Function MachineAccessControlAddress__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MachineAccessControlAddress__initFields(this)
    Return 0
    Return 0
End Function
Function MachineAccessControlAddress__new_0%()
    Local this%
    MachineAccessControlAddress__clinit()
    this = jnew(jcid_MachineAccessControlAddress, jsize_MachineAccessControlAddress)
    MachineAccessControlAddress__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MachineAccessControlAddress__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function MachineAccessControlAddress__m_toString_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

