; jpackage org.allbinary.input.motion.gesture.configuration
; jclass MotionGestureConfigurationFactory extends Object
Global MotionGestureConfigurationFactory__sinit% = 0
Global MotionGestureConfigurationFactory__sv_config% = 0
Function MotionGestureConfigurationFactory__sget_config%()
    MotionGestureConfigurationFactory__clinit()
    Return MotionGestureConfigurationFactory__sv_config
    Return 0
End Function
Function MotionGestureConfigurationFactory__sset_config%(v%)
    MotionGestureConfigurationFactory__clinit()
    MotionGestureConfigurationFactory__sv_config = v
    Return v
    Return 0
End Function
Function MotionGestureConfigurationFactory__clinit%()
    If (MotionGestureConfigurationFactory__sinit <> 0) Then
        Return 0
    EndIf
    MotionGestureConfigurationFactory__sinit = 1
    Object__clinit()
    MotionGestureConfigurationFactory__sv_config = MotionGestureConfiguration__new_0()
    Return 0
    Return 0
End Function
Function MotionGestureConfigurationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionGestureConfigurationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureConfigurationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function MotionGestureConfigurationFactory__new_0%()
    Local this%
    MotionGestureConfigurationFactory__clinit()
    this = jnew(jcid_MotionGestureConfigurationFactory, jsize_MotionGestureConfigurationFactory)
    MotionGestureConfigurationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionGestureConfigurationFactory__s_getInstance_0%()
    MotionGestureConfigurationFactory__clinit()
    Return MotionGestureConfigurationFactory__sget_config()
    Return 0
    Return 0
End Function

