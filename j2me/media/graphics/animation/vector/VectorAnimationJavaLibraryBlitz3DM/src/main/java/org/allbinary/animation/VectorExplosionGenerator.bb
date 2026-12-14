; jpackage org.allbinary.animation
; jclass VectorExplosionGenerator extends Object
; jfield VectorExplosionGenerator RANDOM ROTATION vectorAnimationUtil randomRotationFactory
Global VectorExplosionGenerator__sinit% = 0
Global VectorExplosionGenerator__sv_instance% = 0
Function VectorExplosionGenerator__sget_instance%()
    VectorExplosionGenerator__clinit()
    Return VectorExplosionGenerator__sv_instance
    Return 0
End Function
Function VectorExplosionGenerator__sset_instance%(v%)
    VectorExplosionGenerator__clinit()
    VectorExplosionGenerator__sv_instance = v
    Return v
    Return 0
End Function
Function VectorExplosionGenerator__clinit%()
    If (VectorExplosionGenerator__sinit <> 0) Then
        Return 0
    EndIf
    VectorExplosionGenerator__sinit = 1
    Object__clinit()
    VectorExplosionGenerator__sv_instance = VectorExplosionGenerator__new_0()
    Return 0
    Return 0
End Function
Function VectorExplosionGenerator__initFields%(this%)
    VectorExplosionGenerator__uset_RANDOM(this, VectorExplosionType__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorExplosionGenerator__uset_ROTATION(this, VectorExplosionType__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorExplosionGenerator__uset_vectorAnimationUtil(this, VectorAnimationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorExplosionGenerator__uset_randomRotationFactory(this, RandomRotationFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorExplosionGenerator__s_getInstance_0%()
    VectorExplosionGenerator__clinit()
    Return VectorExplosionGenerator__sget_instance()
    Return 0
    Return 0
End Function
Function VectorExplosionGenerator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorExplosionGenerator__initFields(this)
    Return 0
    Return 0
End Function
Function VectorExplosionGenerator__new_0%()
    Local this%
    VectorExplosionGenerator__clinit()
    this = jnew(jcid_VectorExplosionGenerator, jsize_VectorExplosionGenerator)
    VectorExplosionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorExplosionGenerator__m_createList_3__pOIO%(this%, p_list%, p_howMuch%, p_type%)
    Local l_list%, l_howMuch%, l_type%, l_point%, l_size%, l_points%, l_index%, jfirst_N67412%
    l_list = p_list
    l_howMuch = p_howMuch
    l_type = p_type
    l_point = 0
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_points = jr_newArray2(l_size, 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67412 = 1
    Repeat
        If (Not jfirst_N67412) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67412 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_point = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jr_aget(l_points, l_index), 0, jm_getX_0(l_point))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jr_aget(l_points, l_index), 1, jm_getY_0(l_point))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_createListFromPoints_4__hOAIO(this, l_list, l_points, l_howMuch, l_type)
    Return 0
    Return 0
End Function
Function VectorExplosionGenerator__m_getInstance_3__pAIO%(this%, p_points%, p_howMuch%, p_type%)
    Local l_points%, l_howMuch%, l_type%, l_pointsBasicArrayList%, l_tempBasicArrayList%, l_newPoints%
    l_points = p_points
    l_howMuch = p_howMuch
    l_type = p_type
    l_pointsBasicArrayList = jm_getInstanceStartFrame_4__hAIOZ(this, l_points, l_howMuch, l_type, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tempBasicArrayList = jr_aget(jgetf_objectArray(l_pointsBasicArrayList), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newPoints = jm_toAnimationArrayFromListOfPointListWithPointsPerFrame_2__hOI__xBasicArrayList_int(VectorExplosionGenerator__uget_vectorAnimationUtil(this), l_pointsBasicArrayList, jm_size_0(l_tempBasicArrayList))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newPoints
    Return 0
    Return 0
End Function
Function VectorExplosionGenerator__m_getInstanceStartFrame_4__pAIOZ%(this%, p_points%, p_howMuch%, p_type%, p_startFrame%)
    Local l_points%, l_howMuch%, l_type%, l_startFrame%, l_pointsBasicArrayList%, l_frameIndex%
    Local l_tempBasicArrayList%, l_pointBasicArrayList%, jt_0%, l_e%
    l_points = p_points
    l_howMuch = p_howMuch
    l_type = p_type
    l_startFrame = p_startFrame
    Repeat
        l_pointsBasicArrayList = BasicArrayListS__new_1(l_howMuch)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_pointsBasicArrayList, jm_createPointsBasicArrayList_1__hA(this, l_points))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_frameIndex = 0
        l_tempBasicArrayList = 0
        l_pointBasicArrayList = 0
        While (l_frameIndex < l_howMuch)
            l_tempBasicArrayList = jr_aget(jgetf_objectArray(l_pointsBasicArrayList), l_frameIndex)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_pointBasicArrayList = jm_createListFromPoints_4__hOAIO(this, l_tempBasicArrayList, l_points, l_howMuch, l_type)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO__xBasicArrayList(l_pointsBasicArrayList, l_pointBasicArrayList)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_frameIndex = (l_frameIndex + 1)
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_startFrame = 0) Then
            jm_removeAt_1__hI(l_pointsBasicArrayList, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_pointsBasicArrayList
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorExplosionGenerator__m_createListFromPoints_4__pOAIO%(this%, p_tempBasicArrayList%, p_points%, p_howMuch%, p_type%)
    Local l_tempBasicArrayList%, l_points%, l_howMuch%, l_type%, l_index%, l_pointBasicArrayList%
    Local l_sectionBasicArrayList%, l_size%, l_index2%, jfirst_N69374%
    l_tempBasicArrayList = p_tempBasicArrayList
    l_points = p_points
    l_howMuch = p_howMuch
    l_type = p_type
    l_index = 0
    l_pointBasicArrayList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sectionBasicArrayList = 0
    While (l_index < jr_alen(l_points))
        l_sectionBasicArrayList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jr_aget(jr_aget(l_points, l_index), 0) <> 1000)
            jm_add_1__hU(l_sectionBasicArrayList, jr_aget(jgetf_objectArray(l_tempBasicArrayList), l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = (l_index + 1)
            If (l_index >= jr_alen(l_points)) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        l_sectionBasicArrayList = RandomTranslation__s_getInstance_2__hOI__xBasicArrayList_int(l_sectionBasicArrayList, l_howMuch)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_type = VectorExplosionGenerator__uget_ROTATION(this)) Then
            l_sectionBasicArrayList = jm_getInstanceList_2__hOI__xBasicArrayList_int(VectorExplosionGenerator__uget_randomRotationFactory(this), l_sectionBasicArrayList, l_howMuch)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_size = jm_size_0(l_sectionBasicArrayList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N69374 = 1
        Repeat
            If (Not jfirst_N69374) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N69374 = 0
            If (Not (l_index2 < l_size)) Then
                Exit
            EndIf
            jm_add_1__hU(l_pointBasicArrayList, jr_aget(jgetf_objectArray(l_sectionBasicArrayList), l_index2))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index >= jr_alen(l_points)) Then
            Exit
        ElseIf (jr_aget(jr_aget(l_points, l_index), 0) = 1000) Then
            jm_add_1__hU(l_pointBasicArrayList, jr_aget(jgetf_objectArray(l_tempBasicArrayList), l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = (l_index + 1)
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_pointBasicArrayList
    Return 0
    Return 0
End Function
Function VectorExplosionGenerator__m_createPointsBasicArrayList_1__pA%(this%, p_points%)
    Local l_points%, l_firstPointBasicArrayList%, l_pointFactory%, l_index%, jfirst_N70022%
    l_points = p_points
    If (jr_alen(l_points) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_d2e90197a5761cd6)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_firstPointBasicArrayList = BasicArrayListS__new_1(jr_alen(l_points))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pointFactory = PointFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70022 = 1
    Repeat
        If (Not jfirst_N70022) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70022 = 0
        If (Not (l_index < jr_alen(l_points))) Then
            Exit
        EndIf
        jm_add_1__hU(l_firstPointBasicArrayList, jm_createXY_2__hUU(l_pointFactory, jr_aget(jr_aget(l_points, l_index), 0), jr_aget(jr_aget(l_points, l_index), 1)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_firstPointBasicArrayList
    Return 0
    Return 0
End Function
; jstr jls_d2e90197a5761cd6 "Not Points Provided"

