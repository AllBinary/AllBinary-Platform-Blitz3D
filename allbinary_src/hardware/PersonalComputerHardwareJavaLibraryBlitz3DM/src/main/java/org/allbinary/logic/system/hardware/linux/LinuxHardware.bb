; jpackage org.allbinary.logic.system.hardware.linux
; jclass LinuxHardware extends Object implements HardwareInterface
; jfield LinuxHardware logUtil commonStrings componentInterfaceVector videoInterfaceVector hardDriveControllerInterfaceVector cpuInterfaceVector usbInterfaceVector ethernetInterfaceVector multimediaInterfaceVector fireWireInterfaceVector bridgeInterfaceVector hardDriveInterfaceVector macInterfaceVector monitorInterfaceVector NAME MINHARDWARE
Global LinuxHardware__sinit% = 0
Global LinuxHardware__sv_PCIFILE% = 0
Function LinuxHardware__sget_PCIFILE%()
    LinuxHardware__clinit()
    Return LinuxHardware__sv_PCIFILE
    Return 0
End Function
Function LinuxHardware__sset_PCIFILE%(v%)
    LinuxHardware__clinit()
    LinuxHardware__sv_PCIFILE = v
    Return v
    Return 0
End Function
Function LinuxHardware__clinit%()
    If (LinuxHardware__sinit <> 0) Then
        Return 0
    EndIf
    LinuxHardware__sinit = 1
    Object__clinit()
    LinuxHardware__sv_PCIFILE = jr_str(jls_4cd8b8ca83a60b65)
    Return 0
    Return 0
End Function
Function LinuxHardware__initFields%(this%)
    LinuxHardware__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinuxHardware__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinuxHardware__uset_NAME(this, jr_str(jls_9795f8e5c280d78a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinuxHardware__uset_MINHARDWARE(this, 5)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__init_1%(this%, p_path%)
    Local l_path%
    l_path = p_path
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinuxHardware__initFields(this)
    jm_init_1__hS(this, l_path)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__new_1%(p_path%)
    Local this%
    LinuxHardware__clinit()
    this = jnew(jcid_LinuxHardware, jsize_LinuxHardware)
    LinuxHardware__init_1(this, p_path)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LinuxHardware__init_0%(this%)
    Local l_cpu%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinuxHardware__initFields(this)
    jm_init_1__hS(this, LinuxHardware__uget_PCIFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(LinuxHardware__uget_componentInterfaceVector(this)) < LinuxHardware__uget_MINHARDWARE(this)) Then
        jthrow(Exception__new_1(jr_str(jls_87f3eb5d9920372a)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_cpu = Cpu__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_cpu <> 0) Then
        jm_add_1__hO(LinuxHardware__uget_cpuInterfaceVector(this), l_cpu)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(LinuxHardware__uget_componentInterfaceVector(this), l_cpu)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(LinuxHardware__uget_logUtil(this), jr_concat(jr_str(jls_44fa317a6221cf25), jm_toString_0(this)), this, jgetf_CONSTRUCTOR(LinuxHardware__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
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
Function LinuxHardware__m_init_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_lineNumberReader%, jt_0%, l_e%
    l_filePath = p_filePath
    l_lineNumberReader = 0
    Repeat
        jm_init_2__hOS(this, l_lineNumberReader, l_filePath)
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(LinuxHardware__uget_logUtil(this), jr_concat(jr_str(jls_44fa317a6221cf25), jm_toString_0(this)), this, jgetf_CONSTRUCTOR(LinuxHardware__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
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
Function LinuxHardware__m_init_2__pOS%(this%, p_lineNumberReader%, p_filePath%)
    Local l_lineNumberReader%, l_filePath%, l_pciFile%, l_fileVector%, l_file%, l_nextLine%
    Local l_componentData%, l_componentType%, jt_0%, l_componentInterface%, jsave_N91296%
    l_lineNumberReader = p_lineNumberReader
    l_filePath = p_filePath
    Repeat
        LinuxHardware__uset_componentInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        LinuxHardware__uset_videoInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        LinuxHardware__uset_hardDriveControllerInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        LinuxHardware__uset_cpuInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        LinuxHardware__uset_usbInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        LinuxHardware__uset_ethernetInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        LinuxHardware__uset_multimediaInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        LinuxHardware__uset_fireWireInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        LinuxHardware__uset_bridgeInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        LinuxHardware__uset_hardDriveInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        LinuxHardware__uset_macInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        LinuxHardware__uset_monitorInterfaceVector(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pciFile = FileReader__new_1(l_filePath)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_lineNumberReader = LineNumberReader__new_1(l_pciFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_lineNumberReader = 0) Then
            l_fileVector = jm_search_2__hSU(SubDirectory__s_getInstance_0(), l_filePath, AbFile__s_createAbFile_1__hS(jgetf_PATH_START(FilePathData__s_getInstance_0())))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isEmpty_0(l_fileVector) = 0) Then
                l_file = jm_get_1__hI(l_fileVector, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_lineNumberReader = LineNumberReader__new_1(FileReader__new_1(jm_getPath_0(l_file)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (l_lineNumberReader = 0) Then
                jthrow(Exception__new_1(jr_str(jls_7b40c591df293d44)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        If (l_lineNumberReader <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(LinuxHardware__uget_logUtil(this), jr_str(jls_9fb28e6e4129b457), this, jgetf_CONSTRUCTOR(LinuxHardware__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_nextLine = jm_readLine_0(l_lineNumberReader)
            If (jexc <> 0) Then
                Exit
            EndIf
            While (l_nextLine <> 0)
                If (jm_isNextHardware_1__hS(this, l_nextLine) <> 0) Then
                    Exit
                EndIf
                l_nextLine = jm_readLine_0(l_lineNumberReader)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Wend
            If (jexc <> 0) Then
                Exit
            EndIf
            While (jm_isNextHardware_1__hS(this, l_nextLine) <> 0)
                l_componentData = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(LinuxHardware__uget_logUtil(this), jr_concat(jr_str(jls_e202b33487327ebd), jr_strOfLong(jm_size_0(LinuxHardware__uget_componentInterfaceVector(this)))), this, jgetf_CONSTRUCTOR(LinuxHardware__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_append_1__hS(l_componentData, l_nextLine)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_componentData, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_nextLine = jm_readLine_0(l_lineNumberReader)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_componentType = jm_getComponentType_1__hS(PCComponentFactory__s_getInstance_0(), l_nextLine)
                If (jexc <> 0) Then
                    Exit
                EndIf
                While (1 <> 0)
                    jm_append_1__hS(l_componentData, l_nextLine)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_componentData, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_nextLine = jm_readLine_0(l_lineNumberReader)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jt_0 = (l_nextLine = 0)
                    If Not jt_0 Then
                        jt_0 = (jm_isNextHardware_1__hS(this, l_nextLine) <> 0)
                    EndIf
                    If jt_0 Then
                        Exit
                    EndIf
                Wend
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_componentInterface = jm_getInstance_2__hSS(PCComponentFactory__s_getInstance_0(), l_componentType, jm_toString_0(l_componentData))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_componentInterface <> 0) Then
                    jm_add_1__hO(LinuxHardware__uget_componentInterfaceVector(this), l_componentInterface)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Wend
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(LinuxHardware__uget_logUtil(this), jr_str(jls_5010476e3e4647fc), this, jgetf_CONSTRUCTOR(LinuxHardware__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        jm_close_0(l_lineNumberReader)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jsave_N91296 = jexc
    jexc = 0
    If (l_lineNumberReader <> 0) Then
        jm_close_0(l_lineNumberReader)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N91296
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getMultimedia_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_multimediaInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getBridge_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_bridgeInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getCpu_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_cpuInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getEthernet_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_ethernetInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getFireWire_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_fireWireInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getHardDriveController_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_hardDriveControllerInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getHardDrive_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_hardDriveInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getMachineAccessControlAddress_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_macInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getMonitor_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_monitorInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getUsb_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_usbInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getVideo_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_videoInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_getComponent_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(LinuxHardware__uget_componentInterfaceVector(this), l_index)
    Return 0
    Return 0
End Function
Function LinuxHardware__m_toString_0%(this%)
    Local l_hardwareBuffer%, l_size%, l_index%, jfirst_N94618%, l_componentInterface%
    l_hardwareBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(LinuxHardware__uget_componentInterfaceVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N94618 = 1
    Repeat
        If (Not jfirst_N94618) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N94618 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_componentInterface = jm_get_1__hI(LinuxHardware__uget_componentInterfaceVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_hardwareBuffer, jr_str(jls_00a593f867342511))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_hardwareBuffer, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_hardwareBuffer, jr_str(jls_e10b7542dc9ab2d6))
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
    Local l_nextLine%, l_index%
    l_nextLine = p_nextLine
    If (l_nextLine <> 0) Then
        l_index = jm_indexOf_1__hS(l_nextLine, jr_str(jls_6e4b38bfd57741ac))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If ((l_index >= 0) And (l_index < 4)) Then
            Return 1
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_00a593f867342511 "Component "
; jstr jls_44fa317a6221cf25 "Hardware Data: "
; jstr jls_4cd8b8ca83a60b65 "/proc/pci"
; jstr jls_5010476e3e4647fc "Could not load PCI File"
; jstr jls_6e4b38bfd57741ac "Bus"
; jstr jls_7b40c591df293d44 "No Linux File Data"
; jstr jls_87f3eb5d9920372a "Not Enough Data For A Valid License On Linux"
; jstr jls_9795f8e5c280d78a "Linux Hardware Profile"
; jstr jls_9fb28e6e4129b457 "PCI File Found"
; jstr jls_e10b7542dc9ab2d6 ": ~000A"
; jstr jls_e202b33487327ebd "Found Hardware Device: "

