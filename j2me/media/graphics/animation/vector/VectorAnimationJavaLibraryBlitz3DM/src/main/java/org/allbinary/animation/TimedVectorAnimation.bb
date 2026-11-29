; jpackage org.allbinary.animation
; jclass TimedVectorAnimation extends VectorAnimation
; jfield TimedVectorAnimation timeElapsedHelper
Global TimedVectorAnimation__sinit% = 0
Function TimedVectorAnimation__clinit%()
    If (TimedVectorAnimation__sinit <> 0) Then
        Return 0
    EndIf
    TimedVectorAnimation__sinit = 1
    VectorAnimation__clinit()
    Return 0
    Return 0
End Function
Function TimedVectorAnimation__initFields%(this%)
    TimedVectorAnimation__uset_timeElapsedHelper(this, TimeDelayHelper__new_1(200))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimedVectorAnimation__init_3%(this%, p_currentPoints%, p_basicColor%, p_animationBehavior%)
    Local l_currentPoints%, l_basicColor%, l_animationBehavior%
    l_currentPoints = p_currentPoints
    l_basicColor = p_basicColor
    l_animationBehavior = p_animationBehavior
    VectorAnimation__init_3(this, l_currentPoints, l_basicColor, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimedVectorAnimation__initFields(this)
    Return 0
    Return 0
End Function
Function TimedVectorAnimation__new_3%(p_currentPoints%, p_basicColor%, p_animationBehavior%)
    Local this%
    TimedVectorAnimation__clinit()
    this = jnew(jcid_TimedVectorAnimation, jsize_TimedVectorAnimation)
    TimedVectorAnimation__init_3(this, p_currentPoints, p_basicColor, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimedVectorAnimation__m_nextFrame_0%(this%)
    If (jm_isTime_1__hL(TimedVectorAnimation__uget_timeElapsedHelper(this), jgetf_startTime(GameTickTimeDelayHelperFactory__s_getInstance_0())) <> 0) Then
        VectorAnimation__m_nextFrame_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

