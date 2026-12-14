; jpackage org.allbinary.animation
; jclass VectorMirrorGenerator extends Object
; jfield VectorMirrorGenerator logUtil vectorAnimationUtil
Global VectorMirrorGenerator__sinit% = 0
Global VectorMirrorGenerator__sv_instance% = 0
Function VectorMirrorGenerator__sget_instance%()
    VectorMirrorGenerator__clinit()
    Return VectorMirrorGenerator__sv_instance
    Return 0
End Function
Function VectorMirrorGenerator__sset_instance%(v%)
    VectorMirrorGenerator__clinit()
    VectorMirrorGenerator__sv_instance = v
    Return v
    Return 0
End Function
Function VectorMirrorGenerator__clinit%()
    If (VectorMirrorGenerator__sinit <> 0) Then
        Return 0
    EndIf
    VectorMirrorGenerator__sinit = 1
    Object__clinit()
    VectorMirrorGenerator__sv_instance = VectorMirrorGenerator__new_0()
    Return 0
    Return 0
End Function
Function VectorMirrorGenerator__initFields%(this%)
    VectorMirrorGenerator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorMirrorGenerator__uset_vectorAnimationUtil(this, VectorAnimationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorMirrorGenerator__s_getInstance_0%()
    VectorMirrorGenerator__clinit()
    Return VectorMirrorGenerator__sget_instance()
    Return 0
    Return 0
End Function
Function VectorMirrorGenerator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorMirrorGenerator__initFields(this)
    Return 0
    Return 0
End Function
Function VectorMirrorGenerator__new_0%()
    Local this%
    VectorMirrorGenerator__clinit()
    this = jnew(jcid_VectorMirrorGenerator, jsize_VectorMirrorGenerator)
    VectorMirrorGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorMirrorGenerator__m_getInstance_2__pAI%(this%, p_points%, p_width%)
    Local l_points%, l_width%, l_pointFactory%, l_pointBasicArrayList%, l_nextPoints%, l_size2%
    Local l_size%, l_pointsBasicArrayList%, l_frame%, jfirst_N68710%, l_index%, jfirst_N68828%
    Local jfirst_N69097%, l_newPoints%, jt_0%, l_e%, l_commonStrings%
    l_points = p_points
    l_width = p_width
    Repeat
        l_pointFactory = PointFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pointBasicArrayList = 0
        l_nextPoints = 0
        l_size2 = 0
        l_size = jr_alen(l_points)
        l_pointsBasicArrayList = BasicArrayListS__new_1(l_size)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_frame = 0
        jfirst_N68710 = 1
        Repeat
            If (Not jfirst_N68710) Then
                l_frame = (l_frame + 1)
            EndIf
            jfirst_N68710 = 0
            If (Not (l_frame < l_size)) Then
                Exit
            EndIf
            l_nextPoints = jr_aget(l_points, l_frame)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size2 = jr_alen(l_nextPoints)
            l_pointBasicArrayList = BasicArrayListS__new_1(l_size2)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 0
            jfirst_N68828 = 1
            Repeat
                If (Not jfirst_N68828) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N68828 = 0
                If (Not (l_index < l_size2)) Then
                    Exit
                EndIf
                jm_add_1__hU(l_pointBasicArrayList, jm_createXY_2__hUU(l_pointFactory, jr_aget(jr_aget(l_nextPoints, l_index), 0), jr_aget(jr_aget(l_nextPoints, l_index), 1)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO__xBasicArrayList(l_pointsBasicArrayList, l_pointBasicArrayList)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N69097 = 1
        Repeat
            If (Not jfirst_N69097) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N69097 = 0
            If (Not (l_index < jr_alen(l_points))) Then
                Exit
            EndIf
            jm_add_1__hU(l_pointsBasicArrayList, jm_getInstance_2__hOI__xBasicArrayList_int(this, jr_aget(jgetf_objectArray(l_pointsBasicArrayList), l_index), l_width))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newPoints = jm_toAnimationArrayFromListOfPointList_1__hO__xBasicArrayList(VectorMirrorGenerator__uget_vectorAnimationUtil(this), l_pointsBasicArrayList)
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
        jm_put_4__hSOSU(VectorMirrorGenerator__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
Function VectorMirrorGenerator__m_getInstance_2__pOI%(this%, p_pointBasicArrayList%, p_width%)
    Local l_pointBasicArrayList%, l_width%, l_graphicsPipe%
    l_pointBasicArrayList = p_pointBasicArrayList
    l_width = p_width
    l_graphicsPipe = BasicGraphicsPipeline__new_1(l_pointBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_createMatrix_0(l_graphicsPipe)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_mirror_1__hI(l_graphicsPipe, l_width)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getMatrix_0(l_graphicsPipe)
    Return 0
    Return 0
End Function

