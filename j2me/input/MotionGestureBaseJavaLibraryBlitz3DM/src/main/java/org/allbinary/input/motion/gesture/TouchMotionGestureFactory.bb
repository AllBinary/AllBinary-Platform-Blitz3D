; jpackage org.allbinary.input.motion.gesture
; jclass TouchMotionGestureFactory extends Object
; jfield TouchMotionGestureFactory LEFT RIGHT UP DOWN PRESSED RELEASED DIAGONAL_DOWN_RIGHT DIAGONAL_DOWN_LEFT DIAGONAL_UP_RIGHT DIAGONAL_UP_LEFT SCROLL_UP SCROLL_DOWN NO_MOTION LAST_MOTION
Global TouchMotionGestureFactory__sinit% = 0
Global TouchMotionGestureFactory__sv_instance% = 0
Function TouchMotionGestureFactory__sget_instance%()
    TouchMotionGestureFactory__clinit()
    Return TouchMotionGestureFactory__sv_instance
    Return 0
End Function
Function TouchMotionGestureFactory__sset_instance%(v%)
    TouchMotionGestureFactory__clinit()
    TouchMotionGestureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TouchMotionGestureFactory__clinit%()
    If (TouchMotionGestureFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__sinit = 1
    Object__clinit()
    TouchMotionGestureFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function TouchMotionGestureFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchMotionGestureFactory__s_getInstance_0%()
    TouchMotionGestureFactory__clinit()
    If (TouchMotionGestureFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        TouchMotionGestureFactory__sset_instance(TouchMotionGestureFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return TouchMotionGestureFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TouchMotionGestureFactory__init_0%(this%)
    Local l_MAX%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__initFields(this)
    l_MAX = jgetf_MAX(InputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_LEFT(this, MotionGestureInput__new_2((l_MAX - 3), jr_str(jls_6803a8563f576299)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_RIGHT(this, MotionGestureInput__new_2((l_MAX - 4), jr_str(jls_bf882931b806f61e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_UP(this, MotionGestureInput__new_2((l_MAX - 5), jr_str(jls_488b833b7f337828)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_DOWN(this, MotionGestureInput__new_2((l_MAX - 6), jr_str(jls_9128f9de881e6f18)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_PRESSED(this, MotionGestureInput__new_2((l_MAX - 7), jr_str(jls_5e4cf24ce0905831)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_RELEASED(this, MotionGestureInput__new_2((l_MAX - 8), jr_str(jls_ea1e34304a5d8ffa)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_DIAGONAL_DOWN_RIGHT(this, MotionGestureInput__new_2((l_MAX - 9), jr_str(jls_019a41673df027c8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_DIAGONAL_DOWN_LEFT(this, MotionGestureInput__new_2((l_MAX - 10), jr_str(jls_e5d76013c06dc9bd)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_DIAGONAL_UP_RIGHT(this, MotionGestureInput__new_2((l_MAX - 11), jr_str(jls_e10baffcc991ae3f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_DIAGONAL_UP_LEFT(this, MotionGestureInput__new_2((l_MAX - 12), jr_str(jls_50e39814ddf4d430)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_SCROLL_UP(this, MotionGestureInput__new_2((l_MAX - 13), jr_str(jls_739fe21361b62c49)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_SCROLL_DOWN(this, MotionGestureInput__new_2((l_MAX - 14), jr_str(jls_8b519611c1c14e94)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_NO_MOTION(this, MotionGestureInput__new_2((l_MAX - 2), jr_str(jls_3e1ce203e0d5aefc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchMotionGestureFactory__uset_LAST_MOTION(this, MotionGestureInput__new_2((l_MAX - 19), jr_str(jls_b54c0e4483883d04)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchMotionGestureFactory__new_0%()
    Local this%
    TouchMotionGestureFactory__clinit()
    this = jnew(jcid_TouchMotionGestureFactory, jsize_TouchMotionGestureFactory)
    TouchMotionGestureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_019a41673df027c8 "Diagonal Dn R"
; jstr jls_3e1ce203e0d5aefc "No Motion"
; jstr jls_488b833b7f337828 "Up Touch"
; jstr jls_50e39814ddf4d430 "Diagonal Up L"
; jstr jls_5e4cf24ce0905831 "Screen Press"
; jstr jls_6803a8563f576299 "Left Touch"
; jstr jls_739fe21361b62c49 "Scroll Up"
; jstr jls_8b519611c1c14e94 "Scroll Down"
; jstr jls_9128f9de881e6f18 "Down Touch"
; jstr jls_b54c0e4483883d04 "Last Motion"
; jstr jls_bf882931b806f61e "Right Touch"
; jstr jls_e10baffcc991ae3f "Diagonal Up R"
; jstr jls_e5d76013c06dc9bd "Diagonal Dn L"
; jstr jls_ea1e34304a5d8ffa "Released"

