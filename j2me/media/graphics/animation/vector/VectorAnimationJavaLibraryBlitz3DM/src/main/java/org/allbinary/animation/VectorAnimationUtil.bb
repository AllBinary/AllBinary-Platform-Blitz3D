; jpackage org.allbinary.animation
; jclass VectorAnimationUtil extends Object
Global VectorAnimationUtil__sinit% = 0
Global VectorAnimationUtil__sv_instance% = 0
Function VectorAnimationUtil__sget_instance%()
    VectorAnimationUtil__clinit()
    Return VectorAnimationUtil__sv_instance
    Return 0
End Function
Function VectorAnimationUtil__sset_instance%(v%)
    VectorAnimationUtil__clinit()
    VectorAnimationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function VectorAnimationUtil__clinit%()
    If (VectorAnimationUtil__sinit <> 0) Then
        Return 0
    EndIf
    VectorAnimationUtil__sinit = 1
    Object__clinit()
    VectorAnimationUtil__sv_instance = VectorAnimationUtil__new_0()
    Return 0
    Return 0
End Function
Function VectorAnimationUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function VectorAnimationUtil__s_getInstance_0%()
    VectorAnimationUtil__clinit()
    Return VectorAnimationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function VectorAnimationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorAnimationUtil__initFields(this)
    Return 0
    Return 0
End Function
Function VectorAnimationUtil__new_0%()
    Local this%
    VectorAnimationUtil__clinit()
    this = jnew(jcid_VectorAnimationUtil, jsize_VectorAnimationUtil)
    VectorAnimationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorAnimationUtil__m_toAnimationArrayFromListOfPointListWithPointsPerFrame_2__pOI%(this%, p_vector%, p_pointsPerFrame%)
    Local l_vector%, l_pointsPerFrame%, l_size%, l_points%, l_nextBasicArrayList%, l_framePoints%
    Local l_index%, jfirst_N66680%, l_pointIndex%, jfirst_N66784%
    l_vector = p_vector
    l_pointsPerFrame = p_pointsPerFrame
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_points = jr_newArray3(l_size, l_pointsPerFrame, 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nextBasicArrayList = 0
    l_framePoints = 0
    l_index = 0
    jfirst_N66680 = 1
    Repeat
        If (Not jfirst_N66680) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66680 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextBasicArrayList = jr_aget(jgetf_objectArray(l_vector), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_framePoints = jm_toFrameArrayFromPointBasicArrayList_1__hO__xBasicArrayList(this, l_nextBasicArrayList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pointIndex = 0
        jfirst_N66784 = 1
        Repeat
            If (Not jfirst_N66784) Then
                l_pointIndex = (l_pointIndex + 1)
            EndIf
            jfirst_N66784 = 0
            If (Not (l_pointIndex < jr_alen(l_framePoints))) Then
                Exit
            EndIf
            jr_aset(jr_aget(jr_aget(l_points, l_index), l_pointIndex), 0, jr_aget(jr_aget(l_framePoints, l_pointIndex), 0))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(jr_aget(l_points, l_index), l_pointIndex), 1, jr_aget(jr_aget(l_framePoints, l_pointIndex), 1))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_points
    Return 0
    Return 0
End Function
Function VectorAnimationUtil__m_toAnimationArrayFromListOfPointList_1__pO%(this%, p_vector%)
    Local l_vector%, l_size%, l_points%, l_nextBasicArrayList%, l_framePoints%, l_index%, jfirst_N67376%
    Local l_pointIndex%, jfirst_N67548%
    l_vector = p_vector
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_points = jr_newArray3(l_size, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nextBasicArrayList = 0
    l_framePoints = 0
    l_index = 0
    jfirst_N67376 = 1
    Repeat
        If (Not jfirst_N67376) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67376 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextBasicArrayList = jr_aget(jgetf_objectArray(l_vector), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_framePoints = jm_toFrameArrayFromPointBasicArrayList_1__hO__xBasicArrayList(this, l_nextBasicArrayList)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_points, l_index, jr_newArray2(jr_alen(l_framePoints), 2))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pointIndex = 0
        jfirst_N67548 = 1
        Repeat
            If (Not jfirst_N67548) Then
                l_pointIndex = (l_pointIndex + 1)
            EndIf
            jfirst_N67548 = 0
            If (Not (l_pointIndex < jr_alen(l_framePoints))) Then
                Exit
            EndIf
            jr_aset(jr_aget(jr_aget(l_points, l_index), l_pointIndex), 0, jr_aget(jr_aget(l_framePoints, l_pointIndex), 0))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(jr_aget(l_points, l_index), l_pointIndex), 1, jr_aget(jr_aget(l_framePoints, l_pointIndex), 1))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_points
    Return 0
    Return 0
End Function
Function VectorAnimationUtil__m_toFrameArrayFromPointBasicArrayList_1__pO%(this%, p_list%)
    Local l_list%, l_points%, l_size%, l_index%, jfirst_N68045%, l_nextPoint%
    l_list = p_list
    l_points = jr_newArray2(jm_size_0(l_list), 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68045 = 1
    Repeat
        If (Not jfirst_N68045) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68045 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextPoint = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jr_aget(l_points, l_index), 0, jm_getX_0(l_nextPoint))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jr_aget(l_points, l_index), 1, jm_getY_0(l_nextPoint))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_points
    Return 0
    Return 0
End Function

