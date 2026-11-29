; jpackage org.allbinary.input.motion
; jclass CompleteMotionGestureInputToGameMotionGestureInput extends Object
; jfield CompleteMotionGestureInputToGameMotionGestureInput commonStrings
Global CompleteMotionGestureInputToGameMotionGestureInput__sinit% = 0
Global CompleteMotionGestureInputToGameMotionGestureInput__sv_instance% = 0
Function CompleteMotionGestureInputToGameMotionGestureInput__sget_instance%()
    CompleteMotionGestureInputToGameMotionGestureInput__clinit()
    Return CompleteMotionGestureInputToGameMotionGestureInput__sv_instance
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__sset_instance%(v%)
    CompleteMotionGestureInputToGameMotionGestureInput__clinit()
    CompleteMotionGestureInputToGameMotionGestureInput__sv_instance = v
    Return v
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__clinit%()
    If (CompleteMotionGestureInputToGameMotionGestureInput__sinit <> 0) Then
        Return 0
    EndIf
    CompleteMotionGestureInputToGameMotionGestureInput__sinit = 1
    Object__clinit()
    CompleteMotionGestureInputToGameMotionGestureInput__sv_instance = CompleteMotionGestureInputToGameMotionGestureInput__new_0()
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__initFields%(this%)
    CompleteMotionGestureInputToGameMotionGestureInput__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CompleteMotionGestureInputToGameMotionGestureInput__initFields(this)
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__new_0%()
    Local this%
    CompleteMotionGestureInputToGameMotionGestureInput__clinit()
    this = jnew(jcid_CompleteMotionGestureInputToGameMotionGestureInput, jsize_CompleteMotionGestureInputToGameMotionGestureInput)
    CompleteMotionGestureInputToGameMotionGestureInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__s_getInstance_0%()
    CompleteMotionGestureInputToGameMotionGestureInput__clinit()
    Return CompleteMotionGestureInputToGameMotionGestureInput__sget_instance()
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__m_init_0%(this%)
    PreLogUtil__s_put_3__hSOS(jr_str(jls_e1cbab6163f14b32), this, jgetf_INIT(CompleteMotionGestureInputToGameMotionGestureInput__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_e1cbab6163f14b32 "No Touch Button = No Compound Motion Gestures"

