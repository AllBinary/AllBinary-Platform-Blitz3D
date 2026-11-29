; jpackage org.allbinary.animation.transition
; jclass RunAtEndAnimationListener extends Object implements AnimationListenerInterface
; jfield RunAtEndAnimationListener runnable
Global RunAtEndAnimationListener__sinit% = 0
Function RunAtEndAnimationListener__clinit%()
    If (RunAtEndAnimationListener__sinit <> 0) Then
        Return 0
    EndIf
    RunAtEndAnimationListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RunAtEndAnimationListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function RunAtEndAnimationListener__init_1%(this%, p_runnable%)
    Local l_runnable%
    l_runnable = p_runnable
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunAtEndAnimationListener__initFields(this)
    RunAtEndAnimationListener__uset_runnable(this, l_runnable)
    Return 0
    Return 0
End Function
Function RunAtEndAnimationListener__new_1%(p_runnable%)
    Local this%
    RunAtEndAnimationListener__clinit()
    this = jnew(jcid_RunAtEndAnimationListener, jsize_RunAtEndAnimationListener)
    RunAtEndAnimationListener__init_1(this, p_runnable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RunAtEndAnimationListener__m_onPlatformAnimationStart_0%(this%)
    Return 0
    Return 0
End Function
Function RunAtEndAnimationListener__m_onPlatformAnimationEnd_0%(this%)
    Return 0
    Return 0
End Function
Function RunAtEndAnimationListener__m_onPlatformAnimationRepeat_0%(this%)
    Return 0
    Return 0
End Function

