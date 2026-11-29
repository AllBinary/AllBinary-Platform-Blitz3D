; jpackage org.allbinary.input.gyro
; jclass OrientationMotionGestureFactory extends Object
; jfield OrientationMotionGestureFactory LEFT RIGHT UP DOWN ROLL_LEFT ROLL_RIGHT
Global OrientationMotionGestureFactory__sinit% = 0
Global OrientationMotionGestureFactory__sv_instance% = 0
Function OrientationMotionGestureFactory__sget_instance%()
    OrientationMotionGestureFactory__clinit()
    Return OrientationMotionGestureFactory__sv_instance
    Return 0
End Function
Function OrientationMotionGestureFactory__sset_instance%(v%)
    OrientationMotionGestureFactory__clinit()
    OrientationMotionGestureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function OrientationMotionGestureFactory__clinit%()
    If (OrientationMotionGestureFactory__sinit <> 0) Then
        Return 0
    EndIf
    OrientationMotionGestureFactory__sinit = 1
    Object__clinit()
    OrientationMotionGestureFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function OrientationMotionGestureFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OrientationMotionGestureFactory__s_getInstance_0%()
    OrientationMotionGestureFactory__clinit()
    If (OrientationMotionGestureFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        OrientationMotionGestureFactory__sset_instance(OrientationMotionGestureFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return OrientationMotionGestureFactory__sget_instance()
    Return 0
    Return 0
End Function
Function OrientationMotionGestureFactory__init_0%(this%)
    Local l_MAX%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrientationMotionGestureFactory__initFields(this)
    l_MAX = jgetf_MAX(InputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrientationMotionGestureFactory__uset_LEFT(this, MotionGestureInput__new_2((l_MAX - 20), jr_str(jls_33bc37deb9010313)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrientationMotionGestureFactory__uset_RIGHT(this, MotionGestureInput__new_2((l_MAX - 21), jr_str(jls_fee8d7ead1c76312)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrientationMotionGestureFactory__uset_UP(this, MotionGestureInput__new_2((l_MAX - 22), jr_str(jls_bb149117280f2e46)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrientationMotionGestureFactory__uset_DOWN(this, MotionGestureInput__new_2((l_MAX - 23), jr_str(jls_ead92ddc4413d6d7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrientationMotionGestureFactory__uset_ROLL_LEFT(this, MotionGestureInput__new_2((l_MAX - 24), jr_str(jls_cc08de598e63ea25)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrientationMotionGestureFactory__uset_ROLL_RIGHT(this, MotionGestureInput__new_2((l_MAX - 25), jr_str(jls_46ec6c84b7bc3211)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrientationMotionGestureFactory__new_0%()
    Local this%
    OrientationMotionGestureFactory__clinit()
    this = jnew(jcid_OrientationMotionGestureFactory, jsize_OrientationMotionGestureFactory)
    OrientationMotionGestureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_33bc37deb9010313 "Left Orient"
; jstr jls_46ec6c84b7bc3211 "Roll Right"
; jstr jls_bb149117280f2e46 "Up Orient"
; jstr jls_cc08de598e63ea25 "Roll Left"
; jstr jls_ead92ddc4413d6d7 "Down Orient"
; jstr jls_fee8d7ead1c76312 "Right Orient"

