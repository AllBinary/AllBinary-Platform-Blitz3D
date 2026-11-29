; jpackage org.allbinary.media.image.comparison.motion
; jclass MotionRectangle extends Object implements Cloneable
; jfield MotionRectangle rectangle pixelDeltaVector
Global MotionRectangle__sinit% = 0
Function MotionRectangle__clinit%()
    If (MotionRectangle__sinit <> 0) Then
        Return 0
    EndIf
    MotionRectangle__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionRectangle__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionRectangle__init_1%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionRectangle__initFields(this)
    jm_setRectangle_1__hO(this, l_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPixelDeltaVector_1__hO(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectangle__new_1%(p_rectangle%)
    Local this%
    MotionRectangle__clinit()
    this = jnew(jcid_MotionRectangle, jsize_MotionRectangle)
    MotionRectangle__init_1(this, p_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionRectangle__m_getRectangle_0%(this%)
    Return MotionRectangle__uget_rectangle(this)
    Return 0
    Return 0
End Function
Function MotionRectangle__m_setRectangle_1__pO%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    MotionRectangle__uset_rectangle(this, l_rectangle)
    Return 0
    Return 0
End Function
Function MotionRectangle__m_getPixelDeltaVector_0%(this%)
    Return MotionRectangle__uget_pixelDeltaVector(this)
    Return 0
    Return 0
End Function
Function MotionRectangle__m_setPixelDeltaVector_1__pO%(this%, p_pixelDeltaVector%)
    Local l_pixelDeltaVector%
    l_pixelDeltaVector = p_pixelDeltaVector
    MotionRectangle__uset_pixelDeltaVector(this, l_pixelDeltaVector)
    Return 0
    Return 0
End Function
Function MotionRectangle__m_clone_0%(this%)
    Local l_motionRectangle%
    l_motionRectangle = MotionRectangle__new_1(jm_clone_0(jm_getRectangle_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPixelDeltaVector_1__hO(l_motionRectangle, jm_clone_0(jm_getPixelDeltaVector_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_motionRectangle
    Return 0
    Return 0
End Function

