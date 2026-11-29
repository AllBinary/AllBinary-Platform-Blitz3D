; jpackage org.allbinary.media.image.comparison.motion
; jclass ConstrainedMotionRectangles extends MotionRectangles
; jfield ConstrainedMotionRectangles logUtil motionRectangleConstraintsInterface
Global ConstrainedMotionRectangles__sinit% = 0
Global ConstrainedMotionRectangles__sv_NAME% = 0
Function ConstrainedMotionRectangles__sget_NAME%()
    ConstrainedMotionRectangles__clinit()
    Return ConstrainedMotionRectangles__sv_NAME
    Return 0
End Function
Function ConstrainedMotionRectangles__sset_NAME%(v%)
    ConstrainedMotionRectangles__clinit()
    ConstrainedMotionRectangles__sv_NAME = v
    Return v
    Return 0
End Function
Function ConstrainedMotionRectangles__clinit%()
    If (ConstrainedMotionRectangles__sinit <> 0) Then
        Return 0
    EndIf
    ConstrainedMotionRectangles__sinit = 1
    MotionRectangles__clinit()
    ConstrainedMotionRectangles__sv_NAME = jr_str(jls_af1c895701646bd4)
    Return 0
    Return 0
End Function
Function ConstrainedMotionRectangles__initFields%(this%)
    ConstrainedMotionRectangles__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConstrainedMotionRectangles__init_2%(this%, p_motionRectangleConstraintsInterface%, p_motionRectangles%)
    Local l_motionRectangleConstraintsInterface%, l_motionRectangles%
    l_motionRectangleConstraintsInterface = p_motionRectangleConstraintsInterface
    l_motionRectangles = p_motionRectangles
    MotionRectangles__init_2(this, ConstrainedMotionRectangles__uget_NAME(this), jm_getImageComparisonResult_0(l_motionRectangles))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ConstrainedMotionRectangles__initFields(this)
    jm_setMotionRectangleConstraintsInterface_1__hO(this, l_motionRectangleConstraintsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConstrainedMotionRectangles__new_2%(p_motionRectangleConstraintsInterface%, p_motionRectangles%)
    Local this%
    ConstrainedMotionRectangles__clinit()
    this = jnew(jcid_ConstrainedMotionRectangles, jsize_ConstrainedMotionRectangles)
    ConstrainedMotionRectangles__init_2(this, p_motionRectangleConstraintsInterface, p_motionRectangles)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ConstrainedMotionRectangles__m_applyMotionRectangleConstraints_1__pO%(this%, p_motionRectangles%)
    Local l_motionRectangles%, l_bufferedImageArray%, l_bufferedImage%, l_vector%, l_vector2%
    Local l_size%, l_index%, jfirst_N69578%, l_motionRectangle%, l_rectangle%, l_isTooSmall%
    Local l_isAreaTooSmall%, l_isTooBig%, l_isValid%
    l_motionRectangles = p_motionRectangles
    jm_putF_3__hSOS(ConstrainedMotionRectangles__uget_logUtil(this), jr_concat(jr_str(jls_beb974e2bd11cc27), jr_strOfLong(jm_size_0(jm_getVector_0(l_motionRectangles)))), this, jr_str(jls_0ede9b86a26e75a6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImageArray = jm_getBufferedImages_0(jm_getImageComparisonResult_0(l_motionRectangles))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImage = jr_aget(l_bufferedImageArray, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector2 = jm_getVector_0(l_motionRectangles)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69578 = 1
    Repeat
        If (Not jfirst_N69578) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69578 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_motionRectangle = jm_get_1__hI(l_vector2, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rectangle = jm_getRectangle_0(l_motionRectangle)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_isTooSmall = jm_isTooSmall_1__hO(jm_getMotionRectangleConstraintsInterface_0(this), l_rectangle)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_isTooSmall <> 0) Then
            Goto jlbl_0
        EndIf
        l_isAreaTooSmall = jm_isAreaTooSmall_1__hO(jm_getMotionRectangleConstraintsInterface_0(this), l_rectangle)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_isAreaTooSmall <> 0) Then
            Goto jlbl_0
        EndIf
        l_isTooBig = jm_isTooBig_1__hO(jm_getMotionRectangleConstraintsInterface_0(this), l_rectangle)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_isTooBig <> 0) Then
            Goto jlbl_0
        EndIf
        l_isValid = jm_isValid_3__hUOU(jm_getMotionRectangleConstraintsInterface_0(this), jm_getFrameTwo_0(jm_getImageComparisonResult_0(this)), l_bufferedImage, jm_getRectangle_0(l_motionRectangle))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_isValid = 0) Then
            Goto jlbl_0
        EndIf
        If ((((l_isTooSmall = 0) And (l_isAreaTooSmall = 0)) And (l_isTooBig = 0)) And (l_isValid <> 0)) Then
            jm_add_1__hO(l_vector, l_motionRectangle)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        .jlbl_0
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVector_1__hO(this, l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConstrainedMotionRectangles__m_getMotionRectangleConstraintsInterface_0%(this%)
    Return ConstrainedMotionRectangles__uget_motionRectangleConstraintsInterface(this)
    Return 0
    Return 0
End Function
Function ConstrainedMotionRectangles__m_setMotionRectangleConstraintsInterface_1__pO%(this%, p_motionRectangleConstraintsInterface%)
    Local l_motionRectangleConstraintsInterface%
    l_motionRectangleConstraintsInterface = p_motionRectangleConstraintsInterface
    ConstrainedMotionRectangles__uset_motionRectangleConstraintsInterface(this, l_motionRectangleConstraintsInterface)
    Return 0
    Return 0
End Function
; jstr jls_0ede9b86a26e75a6 "applyMotionRectangleConstraints"
; jstr jls_af1c895701646bd4 "constrainedMotionRectangles_"
; jstr jls_beb974e2bd11cc27 "Start - Size Before: "

