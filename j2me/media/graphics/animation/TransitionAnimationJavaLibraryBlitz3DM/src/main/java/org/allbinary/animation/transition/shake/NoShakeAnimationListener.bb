; jpackage org.allbinary.animation.transition.shake
; jclass NoShakeAnimationListener extends ShakeAnimationListener
Global NoShakeAnimationListener__sinit% = 0
Global NoShakeAnimationListener__sv_NO_SHAKE_ANIMATION_LISTENER% = 0
Function NoShakeAnimationListener__sget_NO_SHAKE_ANIMATION_LISTENER%()
    NoShakeAnimationListener__clinit()
    Return NoShakeAnimationListener__sv_NO_SHAKE_ANIMATION_LISTENER
    Return 0
End Function
Function NoShakeAnimationListener__sset_NO_SHAKE_ANIMATION_LISTENER%(v%)
    NoShakeAnimationListener__clinit()
    NoShakeAnimationListener__sv_NO_SHAKE_ANIMATION_LISTENER = v
    Return v
    Return 0
End Function
Function NoShakeAnimationListener__clinit%()
    If (NoShakeAnimationListener__sinit <> 0) Then
        Return 0
    EndIf
    NoShakeAnimationListener__sinit = 1
    ShakeAnimationListener__clinit()
    NoShakeAnimationListener__sv_NO_SHAKE_ANIMATION_LISTENER = NoShakeAnimationListener__new_0()
    Return 0
    Return 0
End Function
Function NoShakeAnimationListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoShakeAnimationListener__init_0%(this%)
    ShakeAnimationListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoShakeAnimationListener__initFields(this)
    Return 0
End Function
Function NoShakeAnimationListener__new_0%()
    Local this%
    NoShakeAnimationListener__clinit()
    this = jnew(jcid_NoShakeAnimationListener, jsize_NoShakeAnimationListener)
    NoShakeAnimationListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

