; jpackage org.allbinary.logic.system.hardware
; jclass SystemHardwareFactory extends Object
; jfield SystemHardwareFactory logUtil commonStrings hardwareInterface
Global SystemHardwareFactory__sinit% = 0
Global SystemHardwareFactory__sv_instance% = 0
Function SystemHardwareFactory__sget_instance%()
    SystemHardwareFactory__clinit()
    Return SystemHardwareFactory__sv_instance
    Return 0
End Function
Function SystemHardwareFactory__sset_instance%(v%)
    SystemHardwareFactory__clinit()
    SystemHardwareFactory__sv_instance = v
    Return v
    Return 0
End Function
Function SystemHardwareFactory__clinit%()
    If (SystemHardwareFactory__sinit <> 0) Then
        Return 0
    EndIf
    SystemHardwareFactory__sinit = 1
    Object__clinit()
    SystemHardwareFactory__sv_instance = SystemHardwareFactory__new_0()
    Return 0
    Return 0
End Function
Function SystemHardwareFactory__initFields%(this%)
    SystemHardwareFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemHardwareFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemHardwareFactory__uset_hardwareInterface(this, NoHardware__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemHardwareFactory__s_getInstance_0%()
    SystemHardwareFactory__clinit()
    Return SystemHardwareFactory__sget_instance()
    Return 0
    Return 0
End Function
Function SystemHardwareFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemHardwareFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SystemHardwareFactory__new_0%()
    Local this%
    SystemHardwareFactory__clinit()
    this = jnew(jcid_SystemHardwareFactory, jsize_SystemHardwareFactory)
    SystemHardwareFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SystemHardwareFactory__m_getInstance_1__pO%(this%, p_operatingSystemInterface%)
    Local l_operatingSystemInterface%, jt_0%, l_e%
    l_operatingSystemInterface = p_operatingSystemInterface
    Repeat
        If (SystemHardwareFactory__uget_hardwareInterface(this) = NoHardware__s_getInstance_0()) Then
            SystemHardwareFactory__uset_hardwareInterface(this, jm_getInstance_1__hO__xGenericOperatingSystem(HardwareFactory__s_getInstance_0(), l_operatingSystemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_putF_3__hSOS(SystemHardwareFactory__uget_logUtil(this), jr_str(jls_d93cf0ddf0db83b9), this, jgetf_CONSTRUCTOR(SystemHardwareFactory__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(SystemHardwareFactory__uget_logUtil(this), jgetf_EXCEPTION(SystemHardwareFactory__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(SystemHardwareFactory__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SystemHardwareFactory__uget_hardwareInterface(this)
    Return 0
    Return 0
End Function
Function SystemHardwareFactory__s_static_toString_0%()
    Local l_systemHardwareFactory%, l_osBuffer%
    SystemHardwareFactory__clinit()
    l_systemHardwareFactory = SystemHardwareFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_osBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, jr_str(jls_6bee7fc3bd0a1d74))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jgetf_hardwareInterface(l_systemHardwareFactory) <> 0) Then
        jm_append_1__hS(l_osBuffer, jm_toString_0(jgetf_hardwareInterface(l_systemHardwareFactory)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_append_1__hS(l_osBuffer, jgetf_NULL_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_osBuffer)
    Return 0
    Return 0
End Function
; jstr jls_6bee7fc3bd0a1d74 "Hardware Info: ~000A"
; jstr jls_d93cf0ddf0db83b9 "Found Hardware"

