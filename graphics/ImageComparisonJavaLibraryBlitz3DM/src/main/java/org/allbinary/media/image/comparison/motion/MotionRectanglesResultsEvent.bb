; jpackage org.allbinary.media.image.comparison.motion
; jclass MotionRectanglesResultsEvent extends AllBinaryEventObject
; jfield MotionRectanglesResultsEvent frame motionRectangles
Global MotionRectanglesResultsEvent__sinit% = 0
Function MotionRectanglesResultsEvent__clinit%()
    If (MotionRectanglesResultsEvent__sinit <> 0) Then
        Return 0
    EndIf
    MotionRectanglesResultsEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function MotionRectanglesResultsEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionRectanglesResultsEvent__init_3%(this%, p_anyType%, p_frame%, p_motionRectangles%)
    Local l_anyType%, l_frame%, l_motionRectangles%
    l_anyType = p_anyType
    l_frame = p_frame
    l_motionRectangles = p_motionRectangles
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionRectanglesResultsEvent__initFields(this)
    MotionRectanglesResultsEvent__uset_frame(this, l_frame)
    jm_setMotionRectangles_1__hO(this, l_motionRectangles)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectanglesResultsEvent__new_3%(p_anyType%, p_frame%, p_motionRectangles%)
    Local this%
    MotionRectanglesResultsEvent__clinit()
    this = jnew(jcid_MotionRectanglesResultsEvent, jsize_MotionRectanglesResultsEvent)
    MotionRectanglesResultsEvent__init_3(this, p_anyType, p_frame, p_motionRectangles)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionRectanglesResultsEvent__m_getMotionRectangles_0%(this%)
    Return MotionRectanglesResultsEvent__uget_motionRectangles(this)
    Return 0
    Return 0
End Function
Function MotionRectanglesResultsEvent__m_setMotionRectangles_1__pO%(this%, p_motionRectangles%)
    Local l_motionRectangles%
    l_motionRectangles = p_motionRectangles
    MotionRectanglesResultsEvent__uset_motionRectangles(this, l_motionRectangles)
    Return 0
    Return 0
End Function
Function MotionRectanglesResultsEvent__m_getFrame_0%(this%)
    Return MotionRectanglesResultsEvent__uget_frame(this)
    Return 0
    Return 0
End Function

