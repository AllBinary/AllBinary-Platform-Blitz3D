; jpackage org.allbinary.graphics.pipeline
; jclass GraphicsPipeline extends BasicGraphicsPipeline
Global GraphicsPipeline__sinit% = 0
Function GraphicsPipeline__clinit%()
    If (GraphicsPipeline__sinit <> 0) Then
        Return 0
    EndIf
    GraphicsPipeline__sinit = 1
    BasicGraphicsPipeline__clinit()
    Return 0
    Return 0
End Function
Function GraphicsPipeline__initFields%(this%)
    Return 0
    Return 0
End Function
Function GraphicsPipeline__init_1%(this%, p_points%)
    Local l_points%
    l_points = p_points
    BasicGraphicsPipeline__init_1(this, l_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsPipeline__initFields(this)
    Return 0
    Return 0
End Function
Function GraphicsPipeline__new_1%(p_points%)
    Local this%
    GraphicsPipeline__clinit()
    this = jnew(jcid_GraphicsPipeline, jsize_GraphicsPipeline)
    GraphicsPipeline__init_1(this, p_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GraphicsPipeline__m_rotateTheta_1__pD%(this%, p_aTheta%)
    Local l_aTheta%, l_newVector%, l_size%, l_index%, jfirst_N67010%, l_secondPoint%, l_secondX%
    Local l_secondY%, l_point%
    l_aTheta = p_aTheta
    l_newVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(GraphicsPipeline__uget_pointBasicArrayList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67010 = 1
    Repeat
        If (Not jfirst_N67010) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67010 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_secondPoint = jm_get_1__hI(GraphicsPipeline__uget_pointBasicArrayList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_secondX = jd((jf((jd((jf(jl2d(jm_getX_0(l_secondPoint))) * jf(Math__s_cos_1(l_aTheta)))))) - jf((jd((jf(jl2d(jm_getY_0(l_secondPoint))) * jf(Math__s_sin_1(l_aTheta))))))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_secondY = jd((jf((jd((jf(jl2d(jm_getX_0(l_secondPoint))) * jf(Math__s_sin_1(l_aTheta)))))) + jf((jd((jf(jl2d(jm_getY_0(l_secondPoint))) * jf(Math__s_cos_1(l_aTheta))))))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_point = jm_createXY_2__hII(PointFactory__s_getInstance_0(), (jr_d2i(l_secondX)), (jr_d2i(l_secondY)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_newVector, l_point)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsPipeline__uset_pointBasicArrayList(this, l_newVector)
    Return 0
    Return 0
End Function

