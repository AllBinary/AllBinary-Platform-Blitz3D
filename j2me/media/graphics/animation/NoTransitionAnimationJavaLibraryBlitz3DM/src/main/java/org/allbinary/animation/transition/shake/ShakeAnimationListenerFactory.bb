; jpackage org.allbinary.animation.transition.shake
; jclass ShakeAnimationListenerFactory extends Object
Global ShakeAnimationListenerFactory__sinit% = 0
Function ShakeAnimationListenerFactory__clinit%()
    If (ShakeAnimationListenerFactory__sinit <> 0) Then
        Return 0
    EndIf
    ShakeAnimationListenerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ShakeAnimationListenerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShakeAnimationListenerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ShakeAnimationListenerFactory__initFields(this)
    Return 0
End Function
Function ShakeAnimationListenerFactory__new_0%()
    Local this%
    ShakeAnimationListenerFactory__clinit()
    this = jnew(jcid_ShakeAnimationListenerFactory, jsize_ShakeAnimationListenerFactory)
    ShakeAnimationListenerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShakeAnimationListenerFactory__s_getInstance_0%()
    ShakeAnimationListenerFactory__clinit()
    Return NoShakeAnimationListener__new_0()
    Return 0
    Return 0
End Function

