; jpackage org.allbinary.animation
; jclass VectorRotationGenerator extends Object
; jfield VectorRotationGenerator logUtil vectorAnimationUtil angleFactory
Global VectorRotationGenerator__sinit% = 0
Global VectorRotationGenerator__sv_instance% = 0
Function VectorRotationGenerator__sget_instance%()
    VectorRotationGenerator__clinit()
    Return VectorRotationGenerator__sv_instance
    Return 0
End Function
Function VectorRotationGenerator__sset_instance%(v%)
    VectorRotationGenerator__clinit()
    VectorRotationGenerator__sv_instance = v
    Return v
    Return 0
End Function
Function VectorRotationGenerator__clinit%()
    If (VectorRotationGenerator__sinit <> 0) Then
        Return 0
    EndIf
    VectorRotationGenerator__sinit = 1
    Object__clinit()
    VectorRotationGenerator__sv_instance = VectorRotationGenerator__new_0()
    Return 0
    Return 0
End Function
Function VectorRotationGenerator__initFields%(this%)
    VectorRotationGenerator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorRotationGenerator__uset_vectorAnimationUtil(this, VectorAnimationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorRotationGenerator__uset_angleFactory(this, AngleFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorRotationGenerator__s_getInstance_0%()
    VectorRotationGenerator__clinit()
    Return VectorRotationGenerator__sget_instance()
    Return 0
    Return 0
End Function
Function VectorRotationGenerator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorRotationGenerator__initFields(this)
    Return 0
    Return 0
End Function
Function VectorRotationGenerator__new_0%()
    Local this%
    VectorRotationGenerator__clinit()
    this = jnew(jcid_VectorRotationGenerator, jsize_VectorRotationGenerator)
    VectorRotationGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorRotationGenerator__m_getInstance_1__pO%(this%, p_vectorRotationInfo%)
    Local l_vectorRotationInfo%
    l_vectorRotationInfo = p_vectorRotationInfo
    Return jm_getInstanceFrames_4__hIIUI(this, jm_getWidth_0(l_vectorRotationInfo), jm_getHeight_0(l_vectorRotationInfo), jm_getPoints_0(l_vectorRotationInfo), jm_getTotalFrames_0(l_vectorRotationInfo))
    Return 0
    Return 0
End Function
Function VectorRotationGenerator__m_getInstanceFrames_4__pIIAI%(this%, p_width%, p_height%, p_points%, p_frames%)
    Local l_width%, l_height%, l_points%, l_frames%, l_totalAngle%, l_angleIncrement%, l_pointsBasicArrayList%
    Local l_pointBasicArrayList%, l_pointFactory%, l_size%, l_index%, jfirst_N69311%, l_newPoints%
    Local jt_0%, l_e%, l_commonStrings%
    l_width = p_width
    l_height = p_height
    l_points = p_points
    l_frames = p_frames
    Repeat
        l_totalAngle = jgetf_TOTAL_ANGLE(VectorRotationGenerator__uget_angleFactory(this))
        l_angleIncrement = jidiv(l_totalAngle, l_frames)
        l_pointsBasicArrayList = BasicArrayListS__new_1(jidiv(l_totalAngle, l_angleIncrement))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pointBasicArrayList = BasicArrayListS__new_1(jr_alen(l_points))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pointFactory = PointFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_points)
        l_index = 0
        jfirst_N69311 = 1
        Repeat
            If (Not jfirst_N69311) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N69311 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_add_1__hU(l_pointBasicArrayList, jm_createXY_2__hUU(l_pointFactory, jr_aget(jr_aget(l_points, l_index), 0), jr_aget(jr_aget(l_points, l_index), 1)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        While (l_index < l_totalAngle)
            jm_add_1__hO(l_pointsBasicArrayList, jm_getListAtAngle_4__hIIOU(this, l_width, l_height, l_pointBasicArrayList, jm_getAt_1__hI(VectorRotationGenerator__uget_angleFactory(this), l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = (l_index + l_angleIncrement)
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newPoints = jm_toAnimationArrayFromListOfPointListWithPointsPerFrame_2__hOI__xBasicArrayList_int(VectorRotationGenerator__uget_vectorAnimationUtil(this), l_pointsBasicArrayList, jm_size_0(l_pointBasicArrayList))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_newPoints
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(VectorRotationGenerator__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_INT_ARRAY_ARRAY_ARRAY(NullUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorRotationGenerator__m_getListAtAngle_4__pIIOO%(this%, p_width%, p_height%, p_pointBasicArrayList%, p_angle%)
    Local l_width%, l_height%, l_pointBasicArrayList%, l_angle%, l_graphicsPipe%
    l_width = p_width
    l_height = p_height
    l_pointBasicArrayList = p_pointBasicArrayList
    l_angle = p_angle
    l_graphicsPipe = BasicGraphicsPipeline__new_1(l_pointBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_createMatrix_0(l_graphicsPipe)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate_2__hII(l_graphicsPipe, (0 - (jishr(l_width, 1))), (0 - (jishr(l_height, 1))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_rotateToAngle_1__hO__xAngle(l_graphicsPipe, l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate_2__hII(l_graphicsPipe, (jishr(l_width, 1)), (jishr(l_height, 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getMatrix_0(l_graphicsPipe)
    Return 0
    Return 0
End Function

