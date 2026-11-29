; jpackage org.allbinary.input.motion.gesture
; jclass TrackballMotionGestureFactory extends Object
; jfield TrackballMotionGestureFactory LEFT RIGHT UP DOWN
Global TrackballMotionGestureFactory__sinit% = 0
Global TrackballMotionGestureFactory__sv_instance% = 0
Function TrackballMotionGestureFactory__sget_instance%()
    TrackballMotionGestureFactory__clinit()
    Return TrackballMotionGestureFactory__sv_instance
    Return 0
End Function
Function TrackballMotionGestureFactory__sset_instance%(v%)
    TrackballMotionGestureFactory__clinit()
    TrackballMotionGestureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TrackballMotionGestureFactory__clinit%()
    If (TrackballMotionGestureFactory__sinit <> 0) Then
        Return 0
    EndIf
    TrackballMotionGestureFactory__sinit = 1
    Object__clinit()
    TrackballMotionGestureFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function TrackballMotionGestureFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TrackballMotionGestureFactory__s_getInstance_0%()
    TrackballMotionGestureFactory__clinit()
    If (TrackballMotionGestureFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        TrackballMotionGestureFactory__sset_instance(TrackballMotionGestureFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return TrackballMotionGestureFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TrackballMotionGestureFactory__init_0%(this%)
    Local l_MAX%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackballMotionGestureFactory__initFields(this)
    l_MAX = jgetf_MAX(InputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackballMotionGestureFactory__uset_LEFT(this, MotionGestureInput__new_2((l_MAX - 26), jr_str(jls_e8978f09b569566c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackballMotionGestureFactory__uset_RIGHT(this, MotionGestureInput__new_2((l_MAX - 27), jr_str(jls_f9cfb0624b4204bd)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackballMotionGestureFactory__uset_UP(this, MotionGestureInput__new_2((l_MAX - 28), jr_str(jls_8b7f32d87a80e963)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackballMotionGestureFactory__uset_DOWN(this, MotionGestureInput__new_2((l_MAX - 29), jr_str(jls_dade2ca291c20b67)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrackballMotionGestureFactory__new_0%()
    Local this%
    TrackballMotionGestureFactory__clinit()
    this = jnew(jcid_TrackballMotionGestureFactory, jsize_TrackballMotionGestureFactory)
    TrackballMotionGestureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_8b7f32d87a80e963 "Up Trackball"
; jstr jls_dade2ca291c20b67 "D Trackball"
; jstr jls_e8978f09b569566c "L Trackball"
; jstr jls_f9cfb0624b4204bd "R Trackball"

