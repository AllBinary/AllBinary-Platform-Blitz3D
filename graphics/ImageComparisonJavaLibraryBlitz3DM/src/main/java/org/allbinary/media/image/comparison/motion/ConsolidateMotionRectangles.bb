; jpackage org.allbinary.media.image.comparison.motion
; jclass ConsolidateMotionRectangles extends MotionRectangles
; jfield ConsolidateMotionRectangles logUtil
Global ConsolidateMotionRectangles__sinit% = 0
Global ConsolidateMotionRectangles__sv_NAME% = 0
Function ConsolidateMotionRectangles__sget_NAME%()
    ConsolidateMotionRectangles__clinit()
    Return ConsolidateMotionRectangles__sv_NAME
    Return 0
End Function
Function ConsolidateMotionRectangles__sset_NAME%(v%)
    ConsolidateMotionRectangles__clinit()
    ConsolidateMotionRectangles__sv_NAME = v
    Return v
    Return 0
End Function
Function ConsolidateMotionRectangles__clinit%()
    If (ConsolidateMotionRectangles__sinit <> 0) Then
        Return 0
    EndIf
    ConsolidateMotionRectangles__sinit = 1
    MotionRectangles__clinit()
    ConsolidateMotionRectangles__sv_NAME = jr_str(jls_3b8c1f61a362ca69)
    Return 0
    Return 0
End Function
Function ConsolidateMotionRectangles__initFields%(this%)
    ConsolidateMotionRectangles__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConsolidateMotionRectangles__init_1%(this%, p_motionRectangles%)
    Local l_motionRectangles%, l_vector%, l_size%, l_index%, jfirst_N69119%, l_motionRectangle%
    l_motionRectangles = p_motionRectangles
    MotionRectangles__init_2(this, ConsolidateMotionRectangles__uget_NAME(this), jm_getImageComparisonResult_0(l_motionRectangles))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ConsolidateMotionRectangles__initFields(this)
    l_vector = jm_getVector_0(l_motionRectangles)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69119 = 1
    Repeat
        If (Not jfirst_N69119) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69119 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_motionRectangle = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_vector, jm_clone_0(l_motionRectangle))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_consolidateMotionRectangles_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConsolidateMotionRectangles__new_1%(p_motionRectangles%)
    Local this%
    ConsolidateMotionRectangles__clinit()
    this = jnew(jcid_ConsolidateMotionRectangles, jsize_ConsolidateMotionRectangles)
    ConsolidateMotionRectangles__init_1(this, p_motionRectangles)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ConsolidateMotionRectangles__m_consolidateMotionRectangles_0%(this%)
    Local l_vector%, l_removeVector%, l_size%, l_index%, jfirst_N69561%, l_motionRectangle%
    Local l_i%, jfirst_N69635%, l_motionRectangle2%, l_rectangle%, l_rectangle2%, l_x2%, l_y2%
    Local l_rightX%, l_bottomY%, jt_0%
    l_vector = jm_getVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ConsolidateMotionRectangles__uget_logUtil(this), jr_concat(jr_str(jls_beb974e2bd11cc27), jr_strOfLong(jm_size_0(l_vector))), this, jr_str(jls_97d474d2c76587f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_removeVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69561 = 1
    Repeat
        If (Not jfirst_N69561) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69561 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_motionRectangle = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_i = (l_index + 1)
        jfirst_N69635 = 1
        Repeat
            If (Not jfirst_N69635) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N69635 = 0
            If (Not (l_i < jm_size_0(l_vector))) Then
                Exit
            EndIf
            l_motionRectangle2 = jm_get_1__hI(l_vector, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_rectangle = jm_getRectangle_0(l_motionRectangle)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_rectangle2 = jm_getRectangle_0(l_motionRectangle2)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_x2 = (jgetf_x(l_rectangle) + jgetf_width(l_rectangle))
            l_y2 = (jgetf_y(l_rectangle) + jgetf_height(l_rectangle))
            l_rightX = (jgetf_x(l_rectangle2) + jgetf_width(l_rectangle2))
            l_bottomY = (jgetf_y(l_rectangle2) + jgetf_height(l_rectangle2))
            jt_0 = (jgetf_x(l_rectangle) <= jgetf_x(l_rectangle2))
            If jt_0 Then
                jt_0 = (jgetf_y(l_rectangle) <= jgetf_y(l_rectangle2))
            EndIf
            If ((jt_0 And (l_x2 >= l_rightX)) And (l_y2 >= l_bottomY)) Then
                jm_add_1__hO(l_removeVector, l_motionRectangle2)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO(this, l_removeVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConsolidateMotionRectangles__m_remove_1__pO%(this%, p_removeVector%)
    Local l_removeVector%, l_vector%, l_size%, l_index%, jfirst_N70515%
    l_removeVector = p_removeVector
    l_vector = jm_getVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_removeVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70515 = 1
    Repeat
        If (Not jfirst_N70515) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70515 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_remove_1__hU(l_vector, jm_get_1__hI(l_removeVector, l_index))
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
; jstr jls_3b8c1f61a362ca69 "consolidatedMotionRectangles_"
; jstr jls_97d474d2c76587f0 "consolidateMotionRectangleConstraints"
; jstr jls_beb974e2bd11cc27 "Start - Size Before: "

