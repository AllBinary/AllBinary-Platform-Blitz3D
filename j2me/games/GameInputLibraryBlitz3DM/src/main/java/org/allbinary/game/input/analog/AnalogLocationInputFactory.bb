; jpackage org.allbinary.game.input.analog
; jclass AnalogLocationInputFactory extends Object
; jfield AnalogLocationInputFactory list
Global AnalogLocationInputFactory__sinit% = 0
Global AnalogLocationInputFactory__sv_instance% = 0
Function AnalogLocationInputFactory__sget_instance%()
    AnalogLocationInputFactory__clinit()
    Return AnalogLocationInputFactory__sv_instance
    Return 0
End Function
Function AnalogLocationInputFactory__sset_instance%(v%)
    AnalogLocationInputFactory__clinit()
    AnalogLocationInputFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AnalogLocationInputFactory__clinit%()
    If (AnalogLocationInputFactory__sinit <> 0) Then
        Return 0
    EndIf
    AnalogLocationInputFactory__sinit = 1
    Object__clinit()
    AnalogLocationInputFactory__sv_instance = AnalogLocationInputFactory__new_0()
    Return 0
    Return 0
End Function
Function AnalogLocationInputFactory__initFields%(this%)
    AnalogLocationInputFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnalogLocationInputFactory__s_getInstance_0%()
    AnalogLocationInputFactory__clinit()
    Return AnalogLocationInputFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AnalogLocationInputFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogLocationInputFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AnalogLocationInputFactory__new_0%()
    Local this%
    AnalogLocationInputFactory__clinit()
    this = jnew(jcid_AnalogLocationInputFactory, jsize_AnalogLocationInputFactory)
    AnalogLocationInputFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnalogLocationInputFactory__m_addPlayer_1__pI%(this%, p_playerInputId%)
    Local l_playerInputId%, l_analogLocationInput%
    l_playerInputId = p_playerInputId
    l_analogLocationInput = AnalogLocationInput__sget_NULL_ANALOG_LOCATION_INPUT()
    If (l_playerInputId < jm_size_0(AnalogLocationInputFactory__uget_list(this))) Then
        l_analogLocationInput = jm_get_1__hI(AnalogLocationInputFactory__uget_list(this), l_playerInputId)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_analogLocationInput = AnalogLocationInput__sget_NULL_ANALOG_LOCATION_INPUT()) Then
        l_analogLocationInput = AnalogLocationInput__new_1(l_playerInputId)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO__xAnalogLocationInput(AnalogLocationInputFactory__uget_list(this), l_analogLocationInput)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AnalogLocationInputFactory__m_getInstanceForPlayer_1__pI%(this%, p_playerInputId%)
    Local l_playerInputId%
    l_playerInputId = p_playerInputId
    Return jm_get_1__hI(AnalogLocationInputFactory__uget_list(this), l_playerInputId)
    Return 0
    Return 0
End Function
Function AnalogLocationInputFactory__m_getList_0%(this%)
    Return AnalogLocationInputFactory__uget_list(this)
    Return 0
    Return 0
End Function

