; jpackage org.allbinary.media.audio
; jclass EarlySoundsFactory extends BaseSoundsFactory
Global EarlySoundsFactory__sinit% = 0
Global EarlySoundsFactory__sv_instance% = 0
Function EarlySoundsFactory__sget_instance%()
    EarlySoundsFactory__clinit()
    Return EarlySoundsFactory__sv_instance
    Return 0
End Function
Function EarlySoundsFactory__sset_instance%(v%)
    EarlySoundsFactory__clinit()
    EarlySoundsFactory__sv_instance = v
    Return v
    Return 0
End Function
Function EarlySoundsFactory__clinit%()
    If (EarlySoundsFactory__sinit <> 0) Then
        Return 0
    EndIf
    EarlySoundsFactory__sinit = 1
    BaseSoundsFactory__clinit()
    EarlySoundsFactory__sv_instance = EarlySoundsFactory__new_0()
    Return 0
    Return 0
End Function
Function EarlySoundsFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function EarlySoundsFactory__init_0%(this%)
    BaseSoundsFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return EarlySoundsFactory__initFields(this)
    Return 0
End Function
Function EarlySoundsFactory__new_0%()
    Local this%
    EarlySoundsFactory__clinit()
    this = jnew(jcid_EarlySoundsFactory, jsize_EarlySoundsFactory)
    EarlySoundsFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EarlySoundsFactory__m_getSoundInterfaceArray_0%(this%)
    Local l_soundInterfaceArray%, l_index%, jt_0%, jt_1%, jt_2%, jt_3%
    l_soundInterfaceArray = jr_newArray(2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jt_1 = l_soundInterfaceArray
    jt_0 = l_index
    l_index = l_index + 1
    jr_aset(jt_1, jt_0, SelectSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_3 = l_soundInterfaceArray
    jt_2 = l_index
    l_index = l_index + 1
    jr_aset(jt_3, jt_2, ErrorSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_soundInterfaceArray
    Return 0
    Return 0
End Function
Function EarlySoundsFactory__s_getInstance_0%()
    EarlySoundsFactory__clinit()
    Return EarlySoundsFactory__sget_instance()
    Return 0
    Return 0
End Function

