; jpackage org.allbinary.animation.vector
; jclass VectorCenterGenerator extends Object
; jfield VectorCenterGenerator logUtil commonStrings minX minY maxX maxY dx dy width height
Global VectorCenterGenerator__sinit% = 0
Function VectorCenterGenerator__clinit%()
    If (VectorCenterGenerator__sinit <> 0) Then
        Return 0
    EndIf
    VectorCenterGenerator__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function VectorCenterGenerator__initFields%(this%)
    VectorCenterGenerator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorCenterGenerator__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorCenterGenerator__uset_minX(this, Integer__sget_MAX_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorCenterGenerator__uset_minY(this, Integer__sget_MAX_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorCenterGenerator__uset_maxX(this, Integer__sget_MIN_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorCenterGenerator__uset_maxY(this, Integer__sget_MIN_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorCenterGenerator__uset_dx(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorCenterGenerator__uset_dy(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorCenterGenerator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorCenterGenerator__initFields(this)
    Return 0
    Return 0
End Function
Function VectorCenterGenerator__new_0%()
    Local this%
    VectorCenterGenerator__clinit()
    this = jnew(jcid_VectorCenterGenerator, jsize_VectorCenterGenerator)
    VectorCenterGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorCenterGenerator__m_calculate_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, l_graphicItemArray%, l_size%, l_index%, jfirst_N69946%, l_item%, l_max%
    Local l_middle%, l_commonLabels%, l_s%, l_currentMiddleX%, l_currentMiddleY%
    l_hashMap = p_hashMap
    l_graphicItemArray = jm_toArray_0(jm_keySet_0(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_graphicItemArray)
    l_index = 0
    jfirst_N69946 = 1
    Repeat
        If (Not jfirst_N69946) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69946 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jm_get_1__hO(l_hashMap, jr_aget(l_graphicItemArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getName_0(l_item) = LinesGraphicItem__s_getStaticName_0()) Then
            jm_getInstance_1__hU(this, jm_getPoints_0(jm_getPointsInterface_0(l_item)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(VectorCenterGenerator__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_7d08bdafbb92396b), jr_strOfLong(VectorCenterGenerator__uget_minX(this))), jr_str(jls_6002fe7ea53586de)), jr_strOfLong(VectorCenterGenerator__uget_minY(this))), jr_str(jls_6dc79ae274644da3)), jr_strOfLong(VectorCenterGenerator__uget_maxX(this))), jr_str(jls_b00410a3a32b15c9)), jr_strOfLong(VectorCenterGenerator__uget_maxY(this))), this, jgetf_GET_INSTANCE(VectorCenterGenerator__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setWidth_1__hI(this, (VectorCenterGenerator__uget_maxX(this) - VectorCenterGenerator__uget_minX(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHeight_1__hI(this, (VectorCenterGenerator__uget_maxY(this) - VectorCenterGenerator__uget_minY(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_max = jm_getWidth_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (VectorCenterGenerator__u_getHeight_0(this) > l_max) Then
        l_max = jm_getHeight_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_middle = jidiv(l_max, 2)
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_s = jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_WIDTH_LABEL(l_commonLabels)), VectorCenterGenerator__u_getWidth_0(this)), jgetf_HEIGHT_LABEL(l_commonLabels)), VectorCenterGenerator__u_getHeight_0(this)), jr_str(jls_8c938580510ce7fb)), l_max), jr_str(jls_2df1594a347775ed)), l_middle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(VectorCenterGenerator__uget_logUtil(this), l_s, this, jgetf_GET_INSTANCE(VectorCenterGenerator__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_currentMiddleX = (VectorCenterGenerator__uget_minX(this) + jidiv(jm_getWidth_0(this), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_currentMiddleY = (VectorCenterGenerator__uget_minY(this) + jidiv(jm_getHeight_0(this), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorCenterGenerator__uset_dx(this, (l_middle - l_currentMiddleX))
    VectorCenterGenerator__uset_dy(this, (l_middle - l_currentMiddleY))
    Return 0
    Return 0
End Function
Function VectorCenterGenerator__m_transform_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, l_graphicItemArray%, l_size%, l_index%, jfirst_N71412%, l_item%, l_list%
    Local l_newPoints%
    l_hashMap = p_hashMap
    jm_calculate_1__hO(this, l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(VectorCenterGenerator__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_51ce2a32b408ea7d)), VectorCenterGenerator__uget_dx(this)), jr_str(jls_269d629d502ef1e4)), VectorCenterGenerator__uget_dy(this))), this, jgetf_GET_INSTANCE(VectorCenterGenerator__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItemArray = jm_toArray_0(jm_keySet_0(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_graphicItemArray)
    l_index = 0
    jfirst_N71412 = 1
    Repeat
        If (Not jfirst_N71412) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71412 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jm_get_1__hO(l_hashMap, jr_aget(l_graphicItemArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = VectorCenterGenerator__s_translate_3__hUII(jm_getPoints_0(jm_getPointsInterface_0(l_item)), VectorCenterGenerator__uget_dx(this), VectorCenterGenerator__uget_dy(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newPoints = Points__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addPoints_1__hO(l_newPoints, l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setPointsInterface_1__hO(l_item, l_newPoints)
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
Function VectorCenterGenerator__m_getInstance_1__pO%(this%, p_pointVector%)
    Local l_pointVector%, l_size%, l_index%, jfirst_N71861%, l_point%, jt_0%, l_e%
    l_pointVector = p_pointVector
    Repeat
        l_size = jm_size_0(l_pointVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N71861 = 1
        Repeat
            If (Not jfirst_N71861) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71861 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_point = jm_get_1__hI(l_pointVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getX_0(l_point) < VectorCenterGenerator__uget_minX(this)) Then
                VectorCenterGenerator__uset_minX(this, jm_getX_0(l_point))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jm_getX_0(l_point) > VectorCenterGenerator__uget_maxX(this)) Then
                VectorCenterGenerator__uset_maxX(this, jm_getX_0(l_point))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jm_getY_0(l_point) < VectorCenterGenerator__uget_minY(this)) Then
                VectorCenterGenerator__uset_minY(this, jm_getY_0(l_point))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jm_getY_0(l_point) > VectorCenterGenerator__uget_maxY(this)) Then
                VectorCenterGenerator__uset_maxY(this, jm_getY_0(l_point))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(VectorCenterGenerator__uget_logUtil(this), jgetf_EXCEPTION(VectorCenterGenerator__uget_commonStrings(this)), this, jgetf_GET_INSTANCE(VectorCenterGenerator__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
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
Function VectorCenterGenerator__s_translate_3__pOII%(p_list%, p_x%, p_y%)
    Local l_list%, l_x%, l_y%, l_graphicsPipe%
    VectorCenterGenerator__clinit()
    l_list = p_list
    l_x = p_x
    l_y = p_y
    l_graphicsPipe = BasicGraphicsPipeline__new_1(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_createMatrix_0(l_graphicsPipe)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate_2__hII(l_graphicsPipe, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getMatrix_0(l_graphicsPipe)
    Return 0
    Return 0
End Function
Function VectorCenterGenerator__m_getWidth_0%(this%)
    Return VectorCenterGenerator__uget_width(this)
    Return 0
    Return 0
End Function
Function VectorCenterGenerator__m_setWidth_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    VectorCenterGenerator__uset_width(this, l_width)
    Return 0
    Return 0
End Function
Function VectorCenterGenerator__m_getHeight_0%(this%)
    Return VectorCenterGenerator__uget_height(this)
    Return 0
    Return 0
End Function
Function VectorCenterGenerator__m_setHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    VectorCenterGenerator__uset_height(this, l_height)
    Return 0
    Return 0
End Function
; jstr jls_269d629d502ef1e4 " dy: "
; jstr jls_2df1594a347775ed " middle: "
; jstr jls_51ce2a32b408ea7d " dx: "
; jstr jls_6002fe7ea53586de " minY: "
; jstr jls_6dc79ae274644da3 " maxX: "
; jstr jls_7d08bdafbb92396b "minX: "
; jstr jls_8c938580510ce7fb " max: "
; jstr jls_b00410a3a32b15c9 " maxY: "

