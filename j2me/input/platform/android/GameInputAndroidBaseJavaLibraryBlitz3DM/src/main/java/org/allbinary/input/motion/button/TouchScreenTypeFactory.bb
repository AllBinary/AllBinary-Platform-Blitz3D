; jpackage org.allbinary.input.motion.button
; jclass TouchScreenTypeFactory extends Object
Global TouchScreenTypeFactory__sinit% = 0
Global TouchScreenTypeFactory__sv_instance% = 0
Function TouchScreenTypeFactory__sget_instance%()
    TouchScreenTypeFactory__clinit()
    Return TouchScreenTypeFactory__sv_instance
    Return 0
End Function
Function TouchScreenTypeFactory__sset_instance%(v%)
    TouchScreenTypeFactory__clinit()
    TouchScreenTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TouchScreenTypeFactory__clinit%()
    If (TouchScreenTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchScreenTypeFactory__sinit = 1
    Object__clinit()
    TouchScreenTypeFactory__sv_instance = TouchScreenTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function TouchScreenTypeFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchScreenTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TouchScreenTypeFactory__initFields(this)
    Return 0
End Function
Function TouchScreenTypeFactory__new_0%()
    Local this%
    TouchScreenTypeFactory__clinit()
    this = jnew(jcid_TouchScreenTypeFactory, jsize_TouchScreenTypeFactory)
    TouchScreenTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchScreenTypeFactory__s_getInstance_0%()
    TouchScreenTypeFactory__clinit()
    Return TouchScreenTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TouchScreenTypeFactory__m_update_1__pO%(this%, p_activity%)
    Local l_activity%, l_commonStrings%, l_touchScreenFactory%, l_touchScreenTypesFactory%, l_configuration%
    Local l_touchScreen%
    l_activity = p_activity
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchScreenFactory = TouchScreenFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchScreenTypesFactory = TouchScreenTypesFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_configuration = jm_getConfiguration_0(jm_getResources_0(l_activity))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchScreen = jgetf_touchscreen(l_configuration)
    If (l_touchScreen = Configuration__sget_TOUCHSCREEN_FINGER()) Then
        jm_setTouchScreenType_1__hU(l_touchScreenFactory, jgetf_FINGER(l_touchScreenTypesFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isTouch_0(l_touchScreenFactory) = 0) Then
            PreLogUtil__s_put_3__hSOS(jr_str(jls_bddd7a745aa51bf5), this, jgetf_PROCESS(l_commonStrings))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setTouch_1__hZ(l_touchScreenFactory, 1)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    ElseIf (l_touchScreen = Configuration__sget_TOUCHSCREEN_STYLUS()) Then
        jm_setTouchScreenType_1__hU(l_touchScreenFactory, jgetf_STYLUS(l_touchScreenTypesFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isTouch_0(l_touchScreenFactory) = 0) Then
            PreLogUtil__s_put_3__hSOS(jr_str(jls_bddd7a745aa51bf5), this, jgetf_PROCESS(l_commonStrings))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setTouch_1__hZ(l_touchScreenFactory, 1)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    ElseIf (l_touchScreen = Configuration__sget_TOUCHSCREEN_NOTOUCH()) Then
        jm_setTouchScreenType_1__hU(l_touchScreenFactory, jgetf_NOTOUCH(l_touchScreenTypesFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_touchScreen = Configuration__sget_TOUCHSCREEN_UNDEFINED()) Then
        jm_setTouchScreenType_1__hU(l_touchScreenFactory, jgetf_UNDEFINED(l_touchScreenTypesFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_bddd7a745aa51bf5 "Not Really Exception: This indicates that a touch screen does exist but is not API8 so we will try it"

