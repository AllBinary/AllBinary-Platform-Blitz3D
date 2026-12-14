; jpackage org.allbinary.graphics.pipeline
; jclass BasicGraphicsPipeline extends Object
; jfield BasicGraphicsPipeline pointBasicArrayList noDecimalTrigTable
Global BasicGraphicsPipeline__sinit% = 0
Function BasicGraphicsPipeline__clinit%()
    If (BasicGraphicsPipeline__sinit <> 0) Then
        Return 0
    EndIf
    BasicGraphicsPipeline__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicGraphicsPipeline__initFields%(this%)
    BasicGraphicsPipeline__uset_noDecimalTrigTable(this, NoDecimalTrigTable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGraphicsPipeline__init_1%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGraphicsPipeline__initFields(this)
    BasicGraphicsPipeline__uset_pointBasicArrayList(this, l_points)
    Return 0
    Return 0
End Function
Function BasicGraphicsPipeline__new_1%(p_points%)
    Local this%
    BasicGraphicsPipeline__clinit()
    this = jnew(jcid_BasicGraphicsPipeline, jsize_BasicGraphicsPipeline)
    BasicGraphicsPipeline__init_1(this, p_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGraphicsPipeline__m_setInitMatrix_1__pO%(this%, p_points%)
    Local l_points%
    l_points = p_points
    BasicGraphicsPipeline__uset_pointBasicArrayList(this, l_points)
    Return 0
    Return 0
End Function
Function BasicGraphicsPipeline__m_createMatrix_0%(this%)
    Return 0
    Return 0
End Function
Function BasicGraphicsPipeline__m_translate_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%, l_newBasicArrayList%, l_size%, l_pointFactory%, l_secondPoint%, l_index%
    Local jfirst_N67185%
    l_x = p_x
    l_y = p_y
    l_newBasicArrayList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(BasicGraphicsPipeline__uget_pointBasicArrayList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pointFactory = PointFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_secondPoint = 0
    l_index = 0
    jfirst_N67185 = 1
    Repeat
        If (Not jfirst_N67185) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67185 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_secondPoint = jr_aget(jgetf_objectArray(BasicGraphicsPipeline__uget_pointBasicArrayList(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getX_0(l_secondPoint) <> 1000) Then
            jm_add_1__hU(l_newBasicArrayList, jm_createXY_2__hII(l_pointFactory, (jm_getX_0(l_secondPoint) + l_x), (jm_getY_0(l_secondPoint) + l_y)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_add_1__hO__xGPoint(l_newBasicArrayList, l_secondPoint)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGraphicsPipeline__uset_pointBasicArrayList(this, l_newBasicArrayList)
    Return 0
    Return 0
End Function
Function BasicGraphicsPipeline__m_rotateToAngle_1__pO%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_rotate_1__hI(this, jm_getValue_0(l_angle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGraphicsPipeline__m_rotate_1__pI%(this%, p_angle%)
    Local l_angle%, l_newBasicArrayList%, l_secondPoint%, l_y%, l_secondX%, l_secondY%, l_point%
    Local l_pointFactory%, l_size%, l_sin%, l_cos%, l_index%, jfirst_N68031%
    l_angle = p_angle
    l_newBasicArrayList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_secondPoint = 0
    l_y = 0
    l_secondX = 0
    l_secondY = 0
    l_point = 0
    l_pointFactory = PointFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(BasicGraphicsPipeline__uget_pointBasicArrayList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sin = 0
    l_cos = 0
    l_index = 0
    jfirst_N68031 = 1
    Repeat
        If (Not jfirst_N68031) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68031 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_secondPoint = jr_aget(jgetf_objectArray(BasicGraphicsPipeline__uget_pointBasicArrayList(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getX_0(l_secondPoint) <> 1000) Then
            l_sin = jm_sin_1__hI(BasicGraphicsPipeline__uget_noDecimalTrigTable(this), l_angle)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cos = jm_cos_1__hI(BasicGraphicsPipeline__uget_noDecimalTrigTable(this), l_angle)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_y = (jm_getY_0(l_secondPoint) * l_sin)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_secondX = (((jm_getX_0(l_secondPoint) * l_cos)) - l_y)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_secondY = (((jm_getX_0(l_secondPoint) * l_sin)) + ((jm_getY_0(l_secondPoint) * l_cos)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_point = jm_createXY_2__hII(l_pointFactory, jidiv(l_secondX, 10000), jidiv(l_secondY, 10000))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO__xGPoint(l_newBasicArrayList, l_point)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_add_1__hO__xGPoint(l_newBasicArrayList, l_secondPoint)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGraphicsPipeline__uset_pointBasicArrayList(this, l_newBasicArrayList)
    Return 0
    Return 0
End Function
Function BasicGraphicsPipeline__m_mirror_1__pI%(this%, p_width%)
    Local l_width%, l_pointFactory%, l_halfWidth%, l_newBasicArrayList%, l_secondPoint%, l_newX%
    Local l_point%, l_size%, l_index%, jfirst_N69012%
    l_width = p_width
    l_pointFactory = PointFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfWidth = (jishr(l_width, 1))
    l_newBasicArrayList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_secondPoint = 0
    l_newX = 0
    l_point = 0
    l_size = jm_size_0(BasicGraphicsPipeline__uget_pointBasicArrayList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69012 = 1
    Repeat
        If (Not jfirst_N69012) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69012 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_secondPoint = jr_aget(jgetf_objectArray(BasicGraphicsPipeline__uget_pointBasicArrayList(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getX_0(l_secondPoint) <> 1000) Then
            l_newX = 0
            If (jm_getX_0(l_secondPoint) > l_halfWidth) Then
                l_newX = (l_halfWidth - ((jm_getX_0(l_secondPoint) - l_halfWidth)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                l_newX = (l_halfWidth + ((l_halfWidth - jm_getX_0(l_secondPoint))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_point = jm_createXY_2__hII(l_pointFactory, l_newX, jm_getY_0(l_secondPoint))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO__xGPoint(l_newBasicArrayList, l_point)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_add_1__hO__xGPoint(l_newBasicArrayList, l_secondPoint)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGraphicsPipeline__uset_pointBasicArrayList(this, l_newBasicArrayList)
    Return 0
    Return 0
End Function
Function BasicGraphicsPipeline__m_getMatrix_0%(this%)
    Return BasicGraphicsPipeline__uget_pointBasicArrayList(this)
    Return 0
    Return 0
End Function

