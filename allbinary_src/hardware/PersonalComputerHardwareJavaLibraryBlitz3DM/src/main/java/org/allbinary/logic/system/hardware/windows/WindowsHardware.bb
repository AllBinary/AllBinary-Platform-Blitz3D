; jpackage org.allbinary.logic.system.hardware.windows
; jclass WindowsHardware extends Object implements HardwareInterface
; jfield WindowsHardware componentInterfaceVector videoInterfaceVector hardDriveControllerInterfaceVector cpuInterfaceVector usbInterfaceVector ethernetInterfaceVector multimediaInterfaceVector fireWireInterfaceVector bridgeInterfaceVector hardDriveInterfaceVector macInterfaceVector monitorInterfaceVector NAME MINHARDWARE componentFactory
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
    WindowsHardware__uset_NAME(this, jr_str(jls_f571ffa4c58d0d70))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WindowsHardware__uset_MINHARDWARE(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WindowsHardware__uset_componentFactory(this, ComponentFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__init_0%(this%)
    Local jt_0%, l_e%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WindowsHardware__initFields(this)
    Repeat
        WindowsHardware__uset_componentInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        WindowsHardware__uset_videoInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        WindowsHardware__uset_hardDriveControllerInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        WindowsHardware__uset_cpuInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        WindowsHardware__uset_usbInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        WindowsHardware__uset_ethernetInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        WindowsHardware__uset_multimediaInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        WindowsHardware__uset_fireWireInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        WindowsHardware__uset_bridgeInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        WindowsHardware__uset_hardDriveInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        WindowsHardware__uset_macInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        WindowsHardware__uset_monitorInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_size_0(WindowsHardware__uget_componentInterfaceVector(this)) < WindowsHardware__uget_MINHARDWARE(this)) Then
            jthrow(Exception__new_1(jr_str(jls_d0d2c83b9322c3e5)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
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
Function WindowsHardware__m_getComponentType_1__pS%(this%, p_component%)
    Local l_component%
    l_component = p_component
    If (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_ETHERNET(WindowsHardware__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_ETHERNET(WindowsHardware__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_BRIDGE(WindowsHardware__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_BRIDGE(WindowsHardware__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_IDE(WindowsHardware__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_IDE(WindowsHardware__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_MULTIMEDIA(WindowsHardware__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_MULTIMEDIA(WindowsHardware__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_SCSI(WindowsHardware__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_SCSI(WindowsHardware__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_USB(WindowsHardware__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_USB(WindowsHardware__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_VGA(WindowsHardware__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_VGA(WindowsHardware__uget_componentFactory(this)))
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getMultimedia_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_multimediaInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getBridge_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_bridgeInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getCpu_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_cpuInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getEthernet_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_ethernetInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getFireWire_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_fireWireInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getHardDriveController_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_hardDriveControllerInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getHardDrive_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_hardDriveInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getMachineAccessControlAddress_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_macInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getMonitor_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_monitorInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getUsb_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_usbInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getVideo_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_videoInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_getComponent_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(WindowsHardware__uget_componentInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function WindowsHardware__m_toString_0%(this%)
    Local l_hardwareBuffer%, l_size%, l_index%, jfirst_N72061%, l_componentInterface%
    l_hardwareBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(WindowsHardware__uget_componentInterfaceVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72061 = 1
    Repeat
        If (Not jfirst_N72061) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72061 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_componentInterface = jm_get_1__hI(WindowsHardware__uget_componentInterfaceVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_hardwareBuffer, jm_toString_0(l_componentInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_hardwareBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_hardwareBuffer)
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
; jstr jls_d0d2c83b9322c3e5 "Not Enough Data For A Valid License On Windows"
; jstr jls_f571ffa4c58d0d70 "Windows Hardware Profile"

