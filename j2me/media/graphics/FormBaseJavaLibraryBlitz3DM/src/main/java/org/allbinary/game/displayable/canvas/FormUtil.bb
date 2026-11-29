; jpackage org.allbinary.game.displayable.canvas
; jclass FormUtil extends Object
Global FormUtil__sinit% = 0
Global FormUtil__sv_instance% = 0
Function FormUtil__sget_instance%()
    FormUtil__clinit()
    Return FormUtil__sv_instance
    Return 0
End Function
Function FormUtil__sset_instance%(v%)
    FormUtil__clinit()
    FormUtil__sv_instance = v
    Return v
    Return 0
End Function
Function FormUtil__clinit%()
    If (FormUtil__sinit <> 0) Then
        Return 0
    EndIf
    FormUtil__sinit = 1
    Object__clinit()
    FormUtil__sv_instance = FormUtil__new_0()
    Return 0
    Return 0
End Function
Function FormUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function FormUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FormUtil__initFields(this)
    Return 0
End Function
Function FormUtil__new_0%()
    Local this%
    FormUtil__clinit()
    this = jnew(jcid_FormUtil, jsize_FormUtil)
    FormUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FormUtil__s_getInstance_0%()
    FormUtil__clinit()
    Return FormUtil__sget_instance()
    Return 0
    Return 0
End Function
Function FormUtil__m_createFormRectangle_0%(this%)
    Local l_displayInfo%, l_pointFactory%, l_rectangle%
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pointFactory = PointFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectangle = Rectangle__new_3(jm_createXY_2__hII(l_pointFactory, 30, 10), (jm_getLastWidth_0(l_displayInfo) - 30), (jm_getLastHeight_0(l_displayInfo) - 35))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_rectangle
    Return 0
    Return 0
End Function

