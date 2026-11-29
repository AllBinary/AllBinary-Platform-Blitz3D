; jpackage org.allbinary.input.motion.button
; jclass TouchScreenFactory extends Object
; jfield TouchScreenFactory multiTouch touch touchScreenType
Global TouchScreenFactory__sinit% = 0
Global TouchScreenFactory__sv_SINGLETON% = 0
Function TouchScreenFactory__sget_SINGLETON%()
    TouchScreenFactory__clinit()
    Return TouchScreenFactory__sv_SINGLETON
    Return 0
End Function
Function TouchScreenFactory__sset_SINGLETON%(v%)
    TouchScreenFactory__clinit()
    TouchScreenFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function TouchScreenFactory__clinit%()
    If (TouchScreenFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchScreenFactory__sinit = 1
    Object__clinit()
    TouchScreenFactory__sv_SINGLETON = TouchScreenFactory__new_0()
    Return 0
    Return 0
End Function
Function TouchScreenFactory__initFields%(this%)
    TouchScreenFactory__uset_touchScreenType(this, jgetf_NOTOUCH(TouchScreenTypesFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchScreenFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchScreenFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TouchScreenFactory__new_0%()
    Local this%
    TouchScreenFactory__clinit()
    this = jnew(jcid_TouchScreenFactory, jsize_TouchScreenFactory)
    TouchScreenFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchScreenFactory__s_getInstance_0%()
    TouchScreenFactory__clinit()
    Return TouchScreenFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_isMultiTouch_0%(this%)
    Return TouchScreenFactory__uget_multiTouch(this)
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_setTouch_1__pZ%(this%, p_touch%)
    Local l_touch%
    l_touch = p_touch
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_isTouch_0%(this%)
    Return TouchScreenFactory__uget_touch(this)
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_getTouchScreenType_0%(this%)
    Return TouchScreenFactory__uget_touchScreenType(this)
    Return 0
    Return 0
End Function

