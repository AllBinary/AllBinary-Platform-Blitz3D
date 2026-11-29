; jpackage org.allbinary.android.input.motion
; jclass AnalogControllerConfigurationFactory extends Object
; jfield AnalogControllerConfigurationFactory SCALE_FACTOR SCALE_VALUE available analogControllerConfigurationEvent
Global AnalogControllerConfigurationFactory__sinit% = 0
Global AnalogControllerConfigurationFactory__sv_instance% = 0
Function AnalogControllerConfigurationFactory__sget_instance%()
    AnalogControllerConfigurationFactory__clinit()
    Return AnalogControllerConfigurationFactory__sv_instance
    Return 0
End Function
Function AnalogControllerConfigurationFactory__sset_instance%(v%)
    AnalogControllerConfigurationFactory__clinit()
    AnalogControllerConfigurationFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AnalogControllerConfigurationFactory__clinit%()
    If (AnalogControllerConfigurationFactory__sinit <> 0) Then
        Return 0
    EndIf
    AnalogControllerConfigurationFactory__sinit = 1
    Object__clinit()
    AnalogControllerConfigurationFactory__sv_instance = AnalogControllerConfigurationFactory__new_0()
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationFactory__initFields%(this%)
    AnalogControllerConfigurationFactory__uset_SCALE_FACTOR(this, jgetf_DEFAULT_SCALE_FACTOR(ScaleFactorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogControllerConfigurationFactory__uset_SCALE_VALUE(this, jgetf_DEFAULT_SCALE_VALUE(ScaleFactorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogControllerConfigurationFactory__uset_analogControllerConfigurationEvent(this, AnalogControllerConfigurationEvent__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationFactory__s_getInstance_0%()
    AnalogControllerConfigurationFactory__clinit()
    Return AnalogControllerConfigurationFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogControllerConfigurationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationFactory__new_0%()
    Local this%
    AnalogControllerConfigurationFactory__clinit()
    this = jnew(jcid_AnalogControllerConfigurationFactory, jsize_AnalogControllerConfigurationFactory)
    AnalogControllerConfigurationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnalogControllerConfigurationFactory__m_isAvailable_0%(this%)
    Return AnalogControllerConfigurationFactory__uget_available(this)
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationFactory__m_setAvailable_1__pZ%(this%, p_available%)
    Local l_available%
    l_available = p_available
    AnalogControllerConfigurationFactory__uset_available(this, l_available)
    jm_fireEvent_1__hO(AnalogControllerConfigurationEventHandler__s_getInstance_0(), AnalogControllerConfigurationFactory__uget_analogControllerConfigurationEvent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

