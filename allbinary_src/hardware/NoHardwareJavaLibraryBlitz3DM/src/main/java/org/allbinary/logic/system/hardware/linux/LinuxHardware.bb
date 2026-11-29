; jpackage org.allbinary.logic.system.hardware.linux
; jclass LinuxHardware extends Object implements HardwareInterface
Global LinuxHardware__sinit% = 0
Function LinuxHardware__clinit%()
    If (LinuxHardware__sinit <> 0) Then
        Return 0
    EndIf
    LinuxHardware__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LinuxHardware__initFields%(this%)
    Return 0
    Return 0
End Function
Function LinuxHardware__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinuxHardware__initFields(this)
    Return 0
    Return 0
End Function
Function LinuxHardware__new_0%()
    Local this%
    LinuxHardware__clinit()
    this = jnew(jcid_LinuxHardware, jsize_LinuxHardware)
    LinuxHardware__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LinuxHardware__m_getMultimedia_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getBridge_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getCpu_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getEthernet_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getFireWire_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getHardDriveController_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getHardDrive_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getMachineAccessControlAddress_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getMonitor_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getUsb_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getVideo_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getComponent_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_toString_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function LinuxHardware__m_compareTo_1__pO%(this%, p_hardwareInterface%)
    Local l_hardwareInterface%
    l_hardwareInterface = p_hardwareInterface
    Return 1
    Return 0
    Return 0
End Function
Function LinuxHardware__m_difference_1__pO%(this%, p_hardwareInterface%)
    Local l_hardwareInterface%
    l_hardwareInterface = p_hardwareInterface
    Return jgetf_NULL_TABLE(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function LinuxHardware__m_isNextHardware_1__pS%(this%, p_nextLine%)
    Local l_nextLine%
    l_nextLine = p_nextLine
    Return 0
    Return 0
    Return 0
End Function

