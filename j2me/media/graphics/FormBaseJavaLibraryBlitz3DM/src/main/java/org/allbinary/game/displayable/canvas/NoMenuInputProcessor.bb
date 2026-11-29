; jpackage org.allbinary.game.displayable.canvas
; jclass NoMenuInputProcessor extends BasicMenuInputProcessor
Global NoMenuInputProcessor__sinit% = 0
Global NoMenuInputProcessor__sv_SINGLETON% = 0
Function NoMenuInputProcessor__sget_SINGLETON%()
    NoMenuInputProcessor__clinit()
    Return NoMenuInputProcessor__sv_SINGLETON
    Return 0
End Function
Function NoMenuInputProcessor__sset_SINGLETON%(v%)
    NoMenuInputProcessor__clinit()
    NoMenuInputProcessor__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NoMenuInputProcessor__clinit%()
    If (NoMenuInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    NoMenuInputProcessor__sinit = 1
    BasicMenuInputProcessor__clinit()
    NoMenuInputProcessor__sv_SINGLETON = NoMenuInputProcessor__new_0()
    Return 0
    Return 0
End Function
Function NoMenuInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoMenuInputProcessor__s_getInstance_0%()
    NoMenuInputProcessor__clinit()
    Return NoMenuInputProcessor__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function NoMenuInputProcessor__init_0%(this%)
    BasicMenuInputProcessor__init_3(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()), ($FFFFFFFF), NullCanvas__sget_NULL_CANVAS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoMenuInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function NoMenuInputProcessor__new_0%()
    Local this%
    NoMenuInputProcessor__clinit()
    this = jnew(jcid_NoMenuInputProcessor, jsize_NoMenuInputProcessor)
    NoMenuInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoMenuInputProcessor__m_onDownGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function NoMenuInputProcessor__m_onUpGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function NoMenuInputProcessor__m_onMotionGestureEvent_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%
    l_motionGestureEvent = p_motionGestureEvent
    Return 0
    Return 0
End Function

