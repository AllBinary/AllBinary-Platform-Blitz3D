; jpackage org.allbinary.vector
; jclass VectorInfo extends Object
; jfield VectorInfo width height points totalFrames
Global VectorInfo__sinit% = 0
Function VectorInfo__clinit%()
    If (VectorInfo__sinit <> 0) Then
        Return 0
    EndIf
    VectorInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function VectorInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function VectorInfo__init_4%(this%, p_width%, p_height%, p_points%, p_totalFrames%)
    Local l_width%, l_height%, l_points%, l_totalFrames%
    l_width = p_width
    l_height = p_height
    l_points = p_points
    l_totalFrames = p_totalFrames
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorInfo__initFields(this)
    VectorInfo__uset_width(this, l_width)
    VectorInfo__uset_height(this, l_height)
    VectorInfo__uset_points(this, l_points)
    VectorInfo__uset_totalFrames(this, l_totalFrames)
    Return 0
    Return 0
End Function
Function VectorInfo__new_4%(p_width%, p_height%, p_points%, p_totalFrames%)
    Local this%
    VectorInfo__clinit()
    this = jnew(jcid_VectorInfo, jsize_VectorInfo)
    VectorInfo__init_4(this, p_width, p_height, p_points, p_totalFrames)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorInfo__m_getWidth_0%(this%)
    Return VectorInfo__uget_width(this)
    Return 0
    Return 0
End Function
Function VectorInfo__m_setWidth_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    VectorInfo__uset_width(this, l_width)
    Return 0
    Return 0
End Function
Function VectorInfo__m_getHeight_0%(this%)
    Return VectorInfo__uget_height(this)
    Return 0
    Return 0
End Function
Function VectorInfo__m_setHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    VectorInfo__uset_height(this, l_height)
    Return 0
    Return 0
End Function
Function VectorInfo__m_getPoints_0%(this%)
    Return VectorInfo__uget_points(this)
    Return 0
    Return 0
End Function
Function VectorInfo__m_setPoints_1__pA%(this%, p_points%)
    Local l_points%
    l_points = p_points
    VectorInfo__uset_points(this, l_points)
    Return 0
    Return 0
End Function
Function VectorInfo__m_getTotalFrames_0%(this%)
    Return VectorInfo__uget_totalFrames(this)
    Return 0
    Return 0
End Function
Function VectorInfo__m_setTotalFrames_1__pI%(this%, p_totalFrames%)
    Local l_totalFrames%
    l_totalFrames = p_totalFrames
    VectorInfo__uset_totalFrames(this, l_totalFrames)
    Return 0
    Return 0
End Function

