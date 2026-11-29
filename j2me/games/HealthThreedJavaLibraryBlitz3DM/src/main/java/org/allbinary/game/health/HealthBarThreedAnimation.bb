; jpackage org.allbinary.game.health
; jclass HealthBarThreedAnimation extends HealthBarAnimation
; jfield HealthBarThreedAnimation rectangle basicColorFactory object3dProcessor
Global HealthBarThreedAnimation__sinit% = 0
Function HealthBarThreedAnimation__clinit%()
    If (HealthBarThreedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    HealthBarThreedAnimation__sinit = 1
    HealthBarAnimation__clinit()
    Return 0
    Return 0
End Function
Function HealthBarThreedAnimation__initFields%(this%)
    HealthBarThreedAnimation__uset_basicColorFactory(this, BasicColorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthBarThreedAnimation__uset_object3dProcessor(this, jm_getInstanceObject3dProcessor_0(Object3dProcessorUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthBarThreedAnimation__init_2%(this%, p_layerInterface%, p_location%)
    Local l_layerInterface%, l_location%
    l_layerInterface = p_layerInterface
    l_location = p_location
    HealthBarAnimation__init_2(this, l_layerInterface, l_location)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthBarThreedAnimation__initFields(this)
    HealthBarThreedAnimation__uset_basicColor(this, jgetf_GREEN(HealthBarThreedAnimation__uget_basicColorFactory(this)))
    HealthBarThreedAnimation__uset_colorP(this, jm_intValue_0(HealthBarThreedAnimation__uget_basicColor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthBarThreedAnimation__uset_rectangle(this, Rectangle__new_5(0, 0, 1, 1, HealthBarThreedAnimation__uget_basicColor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDoubleSidedEnabled_1__hZ(HealthBarThreedAnimation__uget_rectangle(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setNormalsEnabled_1__hZ(HealthBarThreedAnimation__uget_rectangle(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTexturesEnabled_1__hZ(HealthBarThreedAnimation__uget_rectangle(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthBarThreedAnimation__new_2%(p_layerInterface%, p_location%)
    Local this%
    HealthBarThreedAnimation__clinit()
    this = jnew(jcid_HealthBarThreedAnimation, jsize_HealthBarThreedAnimation)
    HealthBarThreedAnimation__init_2(this, p_layerInterface, p_location)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealthBarThreedAnimation__m_updateColor_0%(this%)
    Local l_colorBufferList%, l_size%, l_index%, jfirst_N73483%
    l_colorBufferList = jm_getColor4BufferList_0(jm_getVertices_0(HealthBarThreedAnimation__uget_rectangle(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_colorBufferList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = l_size
    jfirst_N73483 = 1
    Repeat
        jfirst_N73483 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_set_2__hIU(l_colorBufferList, l_index, HealthBarThreedAnimation__uget_basicColor(this))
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
Function HealthBarThreedAnimation__m_updateSize_0%(this%)
    Local l_number3dBufferList%, l_width%, l_height%, l_segsH%, l_segsW%, l_row%, l_col%, l_w%
    Local l_h%, l_width5%, l_height5%, l_index%, jfirst_N74046%, jfirst_N74054%, jt_0%, jt_1%
    l_number3dBufferList = jm_getPointsOnFacesNumber3dBufferList_0(jm_getVertices_0(HealthBarThreedAnimation__uget_rectangle(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = HealthBarThreedAnimation__uget_x2(this)
    l_height = (HealthBarThreedAnimation__uget_thickness(this) * 2)
    l_segsH = 1
    l_segsW = 1
    l_row = 0
    l_col = 0
    l_w = jl2d(jidiv(l_width, l_segsW))
    l_h = jl2d(jidiv(l_height, l_segsH))
    l_width5 = jd((jf(jl2d(l_width)) / jf(1073741824)))
    l_height5 = jd((jf(jl2d(l_height)) / jf(1073741824)))
    l_index = 0
    l_row = 0
    jfirst_N74046 = 1
    Repeat
        If (Not jfirst_N74046) Then
            l_row = (l_row + 1)
        EndIf
        jfirst_N74046 = 0
        If (Not (l_row <= l_segsH)) Then
            Exit
        EndIf
        l_col = 0
        jfirst_N74054 = 1
        Repeat
            If (Not jfirst_N74054) Then
                l_col = (l_col + 1)
            EndIf
            jfirst_N74054 = 0
            If (Not (l_col <= l_segsW)) Then
                Exit
            EndIf
            jt_1 = l_number3dBufferList
            jt_0 = l_index
            l_index = l_index + 1
            jm_set_4__hIDDD(jt_1, jt_0, jd((jf(jd((jf(jl2d(l_col)) * jf(l_w)))) - jf(l_width5))), jd((jf(jd((jf(jl2d(l_row)) * jf(l_h)))) - jf(l_height5))), 0)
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
    Return 0
    Return 0
End Function
Function HealthBarThreedAnimation__m_onHealthChange_1__pI%(this%, p_newX2%)
    Local l_newX2%
    l_newX2 = p_newX2
    HealthBarAnimation__m_onHealthChange_1__hI(this, l_newX2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateColor_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateSize_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthBarThreedAnimation__m_paintThreedXYZ_4__pOIII%(this%, p_graphics%, p_x%, p_y%, p_z%)
    Local l_graphics%, l_x%, l_y%, l_z%, l_openGLESGraphics%, l_gl%, l_viewPosition%, l_positionNumber3d%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_z = p_z
    l_openGLESGraphics = l_graphics
    l_gl = jm_getGl10_0(l_openGLESGraphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewPosition = jm_getViewPosition_0(HealthBarThreedAnimation__uget_allbinaryLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_positionNumber3d = jm_getPosition_0(HealthBarThreedAnimation__uget_rectangle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_x(l_positionNumber3d, jd((0.0 - jf((jl2d(jm_getX_0(l_viewPosition)))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_z(l_positionNumber3d, jd((0.0 - jf((jl2d(jm_getY_0(l_viewPosition)))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_y(l_positionNumber3d, jl2d((jm_getZ_0(l_viewPosition) + jm_getHeight_0(HealthBarThreedAnimation__uget_allbinaryLayer(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawObject_2__hOO(HealthBarThreedAnimation__uget_object3dProcessor(this), l_gl, HealthBarThreedAnimation__uget_rectangle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

