; jpackage org.allbinary.media.image.comparison.motion
; jclass AllMotionRectangles extends MotionRectangles
Global AllMotionRectangles__sinit% = 0
Global AllMotionRectangles__sv_NAME% = 0
Function AllMotionRectangles__sget_NAME%()
    AllMotionRectangles__clinit()
    Return AllMotionRectangles__sv_NAME
    Return 0
End Function
Function AllMotionRectangles__sset_NAME%(v%)
    AllMotionRectangles__clinit()
    AllMotionRectangles__sv_NAME = v
    Return v
    Return 0
End Function
Function AllMotionRectangles__clinit%()
    If (AllMotionRectangles__sinit <> 0) Then
        Return 0
    EndIf
    AllMotionRectangles__sinit = 1
    MotionRectangles__clinit()
    AllMotionRectangles__sv_NAME = jr_str(jls_2a15ad800b77f79c)
    Return 0
    Return 0
End Function
Function AllMotionRectangles__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllMotionRectangles__init_1%(this%, p_imageComparisonResult%)
    Local l_imageComparisonResult%
    l_imageComparisonResult = p_imageComparisonResult
    MotionRectangles__init_2(this, AllMotionRectangles__uget_NAME(this), l_imageComparisonResult)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllMotionRectangles__initFields(this)
    jm_createMotionRectangles_1__hO(this, l_imageComparisonResult)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllMotionRectangles__new_1%(p_imageComparisonResult%)
    Local this%
    AllMotionRectangles__clinit()
    this = jnew(jcid_AllMotionRectangles, jsize_AllMotionRectangles)
    AllMotionRectangles__init_1(this, p_imageComparisonResult)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllMotionRectangles__m_createMotionRectangles_1__pO%(this%, p_imageComparisonInfo%)
    Local l_imageComparisonInfo%, l_vector%, l_size%, l_index%, jfirst_N67928%, l_pixelDelta%
    l_imageComparisonInfo = p_imageComparisonInfo
    l_vector = jm_getNonMatchingPixelVector_0(l_imageComparisonInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67928 = 1
    Repeat
        If (Not jfirst_N67928) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67928 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_pixelDelta = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addPixelDeltaToAMotionRectangle_1__hO(this, l_pixelDelta)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllMotionRectangles__m_addPixelDeltaToExistingMotionRectangle_1__pO%(this%, p_pixelDelta%)
    Local l_pixelDelta%, l_vector%, l_size%, l_index%, jfirst_N68245%, l_motionRectangle%, l_newWidth%
    Local l_newHeight%
    l_pixelDelta = p_pixelDelta
    l_vector = jm_getVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68245 = 1
    Repeat
        If (Not jfirst_N68245) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68245 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_motionRectangle = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (AllMotionRectangles__u_shouldPixelDeltaPartOfMotionRectangle_2__hOO(this, l_motionRectangle, l_pixelDelta) <> 0) Then
            l_newWidth = (jm_getX_0(jm_getPoint_0(l_pixelDelta)) - jgetf_x(jm_getRectangle_0(l_motionRectangle)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_newHeight = (jm_getY_0(jm_getPoint_0(l_pixelDelta)) - jgetf_y(jm_getRectangle_0(l_motionRectangle)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_newWidth < jgetf_width(jm_getRectangle_0(l_motionRectangle))) Then
                l_newWidth = jgetf_width(jm_getRectangle_0(l_motionRectangle))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (l_newHeight < jgetf_height(jm_getRectangle_0(l_motionRectangle))) Then
                l_newHeight = jgetf_height(jm_getRectangle_0(l_motionRectangle))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_setSize_2__hII(jm_getRectangle_0(l_motionRectangle), l_newWidth, l_newHeight)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AllMotionRectangles__m_addPixelDeltaToAMotionRectangle_1__pO%(this%, p_pixelDelta%)
    Local l_pixelDelta%, l_newRectangle%, l_motionRectangle%
    l_pixelDelta = p_pixelDelta
    If (AllMotionRectangles__u_addPixelDeltaToExistingMotionRectangle_1__hO(this, l_pixelDelta) = 0) Then
        l_newRectangle = Rectangle__new_4(jm_getX_0(jm_getPoint_0(l_pixelDelta)), jm_getY_0(jm_getPoint_0(l_pixelDelta)), 1, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_motionRectangle = MotionRectangle__new_1(l_newRectangle)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(jm_getPixelDeltaVector_0(l_motionRectangle), l_pixelDelta)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(jm_getVector_0(this), l_motionRectangle)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllMotionRectangles__m_shouldPixelDeltaPartOfMotionRectangle_2__pOO%(this%, p_motionRectangle%, p_pixelDelta%)
    Local l_motionRectangle%, l_pixelDelta%, l_isPixelLeftOfTheRectangle%
    l_motionRectangle = p_motionRectangle
    l_pixelDelta = p_pixelDelta
    l_isPixelLeftOfTheRectangle = 0
    If (jgetf_y(jm_getRectangle_0(l_motionRectangle)) > jm_getY_0(jm_getPoint_0(l_pixelDelta))) Then
        jthrow(Exception__new_1(jr_str(jls_2bb6ba66fe0aaa7a)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jgetf_x(jm_getRectangle_0(l_motionRectangle)) > jm_getX_0(jm_getPoint_0(l_pixelDelta))) Then
        l_isPixelLeftOfTheRectangle = 1
    EndIf
    If (l_isPixelLeftOfTheRectangle = 0) Then
        Return jm_isPixelDeltaLikelyPartOfMotionRectangle_2__hOO(this, l_motionRectangle, l_pixelDelta)
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AllMotionRectangles__m_isPixelDeltaLikelyPartOfMotionRectangle_2__pOO%(this%, p_motionRectangle%, p_pixelDelta%)
    Local l_motionRectangle%, l_pixelDelta%, l_maxX%, l_maxY%, l_horizontalDistance%, l_verticalDistance%
    Local jt_0%
    l_motionRectangle = p_motionRectangle
    l_pixelDelta = p_pixelDelta
    l_maxX = (jgetf_x(jm_getRectangle_0(l_motionRectangle)) + jgetf_width(jm_getRectangle_0(l_motionRectangle)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_maxY = (jgetf_y(jm_getRectangle_0(l_motionRectangle)) + jgetf_height(jm_getRectangle_0(l_motionRectangle)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_horizontalDistance = (jm_getX_0(jm_getPoint_0(l_pixelDelta)) - l_maxX)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_verticalDistance = (jm_getY_0(jm_getPoint_0(l_pixelDelta)) - l_maxY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_horizontalDistance < AllMotionRectangles__uget_MAX_PIXEL_DISTANCE_THRESHOLD(this))
    If jt_0 Then
        jt_0 = (l_verticalDistance < AllMotionRectangles__uget_MAX_PIXEL_DISTANCE_THRESHOLD(this))
    EndIf
    If jt_0 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_2a15ad800b77f79c "allMotionRectangles_"
; jstr jls_2bb6ba66fe0aaa7a "PixelAboveTheRectangle"

