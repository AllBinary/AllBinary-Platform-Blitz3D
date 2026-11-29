; jpackage org.allbinary.logic.system.hardware.windows
; jclass WindowsHardware extends Object implements HardwareInterface
Global WindowsHardware__sinit% = 0
Function WindowsHardware__clinit%()
    If (WindowsHardware__sinit <> 0) Then
        Return 0
    EndIf
    WindowsHardware__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function WindowsHardware__initFields%(this%)
    Return 0
    Return 0
End Function
Function WindowsHardware__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WindowsHardware__initFields(this)
    Return 0
    Return 0
End Function
Function WindowsHardware__new_0%()
    Local this%
    WindowsHardware__clinit()
    this = jnew(jcid_WindowsHardware, jsize_WindowsHardware)
    WindowsHardware__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WindowsHardware__m_getMultimedia_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getBridge_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getCpu_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getEthernet_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getFireWire_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getHardDriveController_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getHardDrive_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getMachineAccessControlAddress_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getMonitor_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getUsb_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getVideo_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getComponent_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_toString_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function WindowsHardware__m_compareTo_1__pO%(this%, p_hardwareInterface%)
    Local l_hardwareInterface%
    l_hardwareInterface = p_hardwareInterface
    Return 1
    Return 0
    Return 0
End Function
Function WindowsHardware__m_difference_1__pO%(this%, p_hardwareInterface%)
    Local l_hardwareInterface%
    l_hardwareInterface = p_hardwareInterface
    Return jgetf_NULL_TABLE(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

