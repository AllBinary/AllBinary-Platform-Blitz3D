; jpackage org.allbinary.media.image.comparison.motion
; jclass MotionRectanglesResultsFrameCacheable extends Object implements CacheableInterface
; jfield MotionRectanglesResultsFrameCacheable motionRectangles frame
Global MotionRectanglesResultsFrameCacheable__sinit% = 0
Function MotionRectanglesResultsFrameCacheable__clinit%()
    If (MotionRectanglesResultsFrameCacheable__sinit <> 0) Then
        Return 0
    EndIf
    MotionRectanglesResultsFrameCacheable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionRectanglesResultsFrameCacheable__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionRectanglesResultsFrameCacheable__init_2%(this%, p_motionRectangles%, p_frame%)
    Local l_motionRectangles%, l_frame%
    l_motionRectangles = p_motionRectangles
    l_frame = p_frame
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionRectanglesResultsFrameCacheable__initFields(this)
    MotionRectanglesResultsFrameCacheable__uset_frame(this, l_frame)
    jm_setMotionRectangles_1__hO(this, l_motionRectangles)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectanglesResultsFrameCacheable__new_2%(p_motionRectangles%, p_frame%)
    Local this%
    MotionRectanglesResultsFrameCacheable__clinit()
    this = jnew(jcid_MotionRectanglesResultsFrameCacheable, jsize_MotionRectanglesResultsFrameCacheable)
    MotionRectanglesResultsFrameCacheable__init_2(this, p_motionRectangles, p_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionRectanglesResultsFrameCacheable__m_getKey_0%(this%)
    Return MotionRectanglesResultsFrameCacheable__uget_frame(this)
    Return 0
    Return 0
End Function
Function MotionRectanglesResultsFrameCacheable__m_getMotionRectangles_0%(this%)
    Return MotionRectanglesResultsFrameCacheable__uget_motionRectangles(this)
    Return 0
    Return 0
End Function
Function MotionRectanglesResultsFrameCacheable__m_setMotionRectangles_1__pO%(this%, p_motionRectangles%)
    Local l_motionRectangles%
    l_motionRectangles = p_motionRectangles
    MotionRectanglesResultsFrameCacheable__uset_motionRectangles(this, l_motionRectangles)
    Return 0
    Return 0
End Function
Function MotionRectanglesResultsFrameCacheable__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_classNameOf(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fcf7755a22a65754))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getKey_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_fcf7755a22a65754 " Frame: "

