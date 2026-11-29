; jpackage org.allbinary.graphics.j2me.workarea.tools
; jclass LinesGraphicItem extends Object implements GraphicItemInterface
; jfield LinesGraphicItem logUtil commonStrings gameInputStrings treeNode pointTreeNodeVector currentMousePoint fulcrumPoint active theta color points
Global LinesGraphicItem__sinit% = 0
Global LinesGraphicItem__sv_RECT% = 0
Function LinesGraphicItem__sget_RECT%()
    LinesGraphicItem__clinit()
    Return LinesGraphicItem__sv_RECT
    Return 0
End Function
Function LinesGraphicItem__sset_RECT%(v%)
    LinesGraphicItem__clinit()
    LinesGraphicItem__sv_RECT = v
    Return v
    Return 0
End Function
Global LinesGraphicItem__sv_ARC% = 0
Function LinesGraphicItem__sget_ARC%()
    LinesGraphicItem__clinit()
    Return LinesGraphicItem__sv_ARC
    Return 0
End Function
Function LinesGraphicItem__sset_ARC%(v%)
    LinesGraphicItem__clinit()
    LinesGraphicItem__sv_ARC = v
    Return v
    Return 0
End Function
Global LinesGraphicItem__sv_STRING% = 0
Function LinesGraphicItem__sget_STRING%()
    LinesGraphicItem__clinit()
    Return LinesGraphicItem__sv_STRING
    Return 0
End Function
Function LinesGraphicItem__sset_STRING%(v%)
    LinesGraphicItem__clinit()
    LinesGraphicItem__sv_STRING = v
    Return v
    Return 0
End Function
Global LinesGraphicItem__sv_CHAR% = 0
Function LinesGraphicItem__sget_CHAR%()
    LinesGraphicItem__clinit()
    Return LinesGraphicItem__sv_CHAR
    Return 0
End Function
Function LinesGraphicItem__sset_CHAR%(v%)
    LinesGraphicItem__clinit()
    LinesGraphicItem__sv_CHAR = v
    Return v
    Return 0
End Function
Global LinesGraphicItem__sv_IMAGE% = 0
Function LinesGraphicItem__sget_IMAGE%()
    LinesGraphicItem__clinit()
    Return LinesGraphicItem__sv_IMAGE
    Return 0
End Function
Function LinesGraphicItem__sset_IMAGE%(v%)
    LinesGraphicItem__clinit()
    LinesGraphicItem__sv_IMAGE = v
    Return v
    Return 0
End Function
Global LinesGraphicItem__sv_item% = 0
Function LinesGraphicItem__sget_item%()
    LinesGraphicItem__clinit()
    Return LinesGraphicItem__sv_item
    Return 0
End Function
Function LinesGraphicItem__sset_item%(v%)
    LinesGraphicItem__clinit()
    LinesGraphicItem__sv_item = v
    Return v
    Return 0
End Function
Global LinesGraphicItem__sv_NAME% = 0
Function LinesGraphicItem__sget_NAME%()
    LinesGraphicItem__clinit()
    Return LinesGraphicItem__sv_NAME
    Return 0
End Function
Function LinesGraphicItem__sset_NAME%(v%)
    LinesGraphicItem__clinit()
    LinesGraphicItem__sv_NAME = v
    Return v
    Return 0
End Function
Function LinesGraphicItem__clinit%()
    If (LinesGraphicItem__sinit <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__sinit = 1
    Object__clinit()
    LinesGraphicItem__sv_RECT = jr_str(jls_2676d7b68ff2c97c)
    LinesGraphicItem__sv_ARC = jr_str(jls_909ba4ad2bda46b1)
    LinesGraphicItem__sv_STRING = jr_str(jls_b45cffe084dd3d20)
    LinesGraphicItem__sv_CHAR = jr_str(jls_a87deb01c5f539e6)
    LinesGraphicItem__sv_IMAGE = jr_str(jls_78805a221a988e79)
    LinesGraphicItem__sv_item = 0
    LinesGraphicItem__sv_NAME = jr_str(jls_55c595cfb7a5cc3b)
    Return 0
    Return 0
End Function
Function LinesGraphicItem__initFields%(this%)
    LinesGraphicItem__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__uset_gameInputStrings(this, GameInputStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__uset_active(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__uset_theta(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__uset_color(this, Color__new_1(jm_intValue_0(jgetf_WHITE(BasicColorFactory__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinesGraphicItem__init_0%(this%)
    Local jt_0%, l_e%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__initFields(this)
    LinesGraphicItem__uset_points(this, Points__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_init_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        LinesGraphicItem__uset_active(this, 1)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(LinesGraphicItem__uget_logUtil(this), jgetf_EXCEPTION(LinesGraphicItem__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(LinesGraphicItem__uget_commonStrings(this)), l_e)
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
Function LinesGraphicItem__new_0%()
    Local this%
    LinesGraphicItem__clinit()
    this = jnew(jcid_LinesGraphicItem, jsize_LinesGraphicItem)
    LinesGraphicItem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LinesGraphicItem__init_1%(this%, p_linesNode%)
    Local l_linesNode%, l_lineNodes%, l_numberOfLines%, l_index%, jfirst_N77546%, l_lineNode%
    Local l_pointNodes%, l_pointOneNode%, l_pointTwoNode%
    l_linesNode = p_linesNode
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__initFields(this)
    LinesGraphicItem__uset_points(this, Points__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__uset_active(this, 0)
    l_lineNodes = jm_getWithoutTextNodes_1__hU(DomHelper__s_getInstance_0(), jm_getChildNodes_0(l_linesNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_numberOfLines = jm_size_0(l_lineNodes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N77546 = 1
    Repeat
        If (Not jfirst_N77546) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77546 = 0
        If (Not (l_index < l_numberOfLines)) Then
            Exit
        EndIf
        l_lineNode = jm_get_1__hI(l_lineNodes, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pointNodes = jm_getWithoutTextNodes_1__hU(DomHelper__s_getInstance_0(), jm_getChildNodes_0(l_lineNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pointOneNode = jm_searchNodeList_2__hSO(DomHelper__s_getInstance_0(), jgetf_POINTONE(PointsDomUtil__s_getInstance_0()), l_pointNodes)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addPoint_1__hU(this, jm_getChildNodes_0(l_pointOneNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index = (l_numberOfLines - 1)) Then
            l_pointTwoNode = jm_searchNodeList_2__hSO(DomHelper__s_getInstance_0(), jgetf_POINTTWO(PointsDomUtil__s_getInstance_0()), l_pointNodes)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addPoint_1__hU(this, jm_getChildNodes_0(l_pointTwoNode))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_numberOfLines = 0) Then
        jthrow(Exception__new_1(jr_str(jls_7f186a29a017f168)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LinesGraphicItem__new_1%(p_linesNode%)
    Local this%
    LinesGraphicItem__clinit()
    this = jnew(jcid_LinesGraphicItem, jsize_LinesGraphicItem)
    LinesGraphicItem__init_1(this, p_linesNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LinesGraphicItem__m_init_0%(this%)
    LinesGraphicItem__uset_treeNode(this, DefaultMutableTreeNode__new_1(jr_concat(jgetf_LINES(PointsDomUtil__s_getInstance_0()), jr_strOfLong(LinesGraphicItem__sget_item()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__sset_item((LinesGraphicItem__sget_item() + 1))
    jm_init_0(LinesGraphicItem__uget_points(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__uset_pointTreeNodeVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__uset_fulcrumPoint(this, jm_createXY_2__hII(PointFactory__s_getInstance_0(), 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_translate_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%, l_basicGraphicsPipeline%
    l_x = p_x
    l_y = p_y
    jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_concat(jr_str(jls_bb1df51399442257), jr_strOf(jm_getPoints_0(LinesGraphicItem__uget_points(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicGraphicsPipeline = BasicGraphicsPipeline__new_1(jm_getPoints_0(LinesGraphicItem__uget_points(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate_2__hII(l_basicGraphicsPipeline, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinesGraphicItem__uset_points(this, Points__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPoints_1__hU(LinesGraphicItem__uget_points(this), jm_getMatrix_0(l_basicGraphicsPipeline))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_setRotate_1__pD%(this%, p_theta%)
    Local l_theta%
    l_theta = p_theta
    While (jf(l_theta) > jf(jd((jf(1073741824) * jf(Math__sget_PI())))))
        l_theta = jd((jf(l_theta) - jf(jd((jf(1073741824) * jf(Math__sget_PI()))))))
    Wend
    While (jf(l_theta) < jf(0))
        l_theta = jd((jf(l_theta) + jf(jd((jf(1073741824) * jf(Math__sget_PI()))))))
    Wend
    LinesGraphicItem__uset_theta(this, l_theta)
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_addRotate_1__pD%(this%, p_theta%)
    Local l_theta%
    l_theta = p_theta
    jm_setRotate_1__hD(this, jd((jf(LinesGraphicItem__uget_theta(this)) + jf(l_theta))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_setAngle_1__pD%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_setRotate_1__hD(this, Math__s_toRadians_1(l_angle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_addAngle_1__pD%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_setRotate_1__hD(this, jd((jf(LinesGraphicItem__uget_theta(this)) + jf(Math__s_toRadians_1(l_angle)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_getTreeNode_0%(this%)
    Return LinesGraphicItem__uget_treeNode(this)
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_getName_0%(this%)
    Return LinesGraphicItem__sget_NAME()
    Return 0
    Return 0
End Function
Function LinesGraphicItem__s_getStaticName_0%()
    LinesGraphicItem__clinit()
    Return LinesGraphicItem__sget_NAME()
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_addPoint_1__pO%(this%, p_pointNodes%)
    Local l_pointNodes%, l_list%, l_xNode%, l_xTextNode%, l_xInteger%, l_yNode%, l_yTextNode%
    Local l_yInteger%, l_point%
    l_pointNodes = p_pointNodes
    l_list = jm_getWithoutTextNodes_1__hO(DomHelper__s_getInstance_0(), l_pointNodes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xNode = jm_searchNodeList_2__hSO(DomHelper__s_getInstance_0(), jgetf_X(PositionStrings__s_getInstance_0()), l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xTextNode = jm_getFirstChild_0(l_xNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xInteger = Integer__new_1(jm_getNodeValue_0(l_xTextNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yNode = jm_searchNodeList_2__hSO(DomHelper__s_getInstance_0(), jgetf_Y(PositionStrings__s_getInstance_0()), l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yTextNode = jm_getFirstChild_0(l_yNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yInteger = Integer__new_1(jm_getNodeValue_0(l_yTextNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_point = jm_createXY_2__hII(PointFactory__s_getInstance_0(), jm_intValue_0(l_xInteger), jm_intValue_0(l_yInteger))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPoint_1__hO(this, l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_addPoint_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    jm_add_1__hO(jm_getPoints_0(LinesGraphicItem__uget_points(this)), l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(LinesGraphicItem__uget_logUtil(this), jm_toString_0(l_point), this, jr_str(jls_6daab5407abbc472))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(LinesGraphicItem__uget_pointTreeNodeVector(this), DefaultMutableTreeNode__new_1(jm_toString_0(l_point)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(LinesGraphicItem__uget_treeNode(this), jm_get_1__hI(LinesGraphicItem__uget_pointTreeNodeVector(this), (jm_size_0(LinesGraphicItem__uget_pointTreeNodeVector(this)) - 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_removePoint_0%(this%)
    Local l_point%, l_lastPoint%, l_index%
    l_point = 0
    If (jm_getSize_0(LinesGraphicItem__uget_points(this)) > 0) Then
        l_lastPoint = (jm_getSize_0(LinesGraphicItem__uget_points(this)) - 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_point = jm_removeAt_1__hI(jm_getPoints_0(LinesGraphicItem__uget_points(this)), l_lastPoint)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = (jm_size_0(LinesGraphicItem__uget_pointTreeNodeVector(this)) - 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_index > 0) Then
            jm_remove_1__hO(LinesGraphicItem__uget_treeNode(this), jm_get_1__hI(LinesGraphicItem__uget_pointTreeNodeVector(this), l_index))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_removeAt_1(LinesGraphicItem__uget_pointTreeNodeVector(this), l_index)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return l_point
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_isActive_0%(this%)
    Return LinesGraphicItem__uget_active(this)
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_deactivate_0%(this%)
    LinesGraphicItem__uset_active(this, 0)
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_activate_0%(this%)
    LinesGraphicItem__uset_active(this, 1)
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_duplicatePoints_1__pO%(this%, p_list%)
    Local l_list%, l_size%, l_index%, jfirst_N80879%, l_point%
    l_list = p_list
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N80879 = 1
    Repeat
        If (Not jfirst_N80879) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N80879 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_point = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_point <> 0) Then
            jm_add_1__hU(jm_getPoints_0(LinesGraphicItem__uget_points(this)), jm_createXY_2__hII(PointFactory__s_getInstance_0(), jm_getX_0(l_point), jm_getY_0(l_point)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(LinesGraphicItem__uget_pointTreeNodeVector(this), DefaultMutableTreeNode__new_1(jm_toString_0(l_point)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(LinesGraphicItem__uget_treeNode(this), jm_get_1__hI(LinesGraphicItem__uget_pointTreeNodeVector(this), (jm_size_0(LinesGraphicItem__uget_pointTreeNodeVector(this)) - 1)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_duplicate_0%(this%)
    Local l_linesGraphicItem%
    l_linesGraphicItem = LinesGraphicItem__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_duplicatePoints_1__hU(l_linesGraphicItem, jm_getPoints_0(LinesGraphicItem__uget_points(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_deactivate_0(l_linesGraphicItem)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_linesGraphicItem
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_getAngle_0%(this%)
    Return Math__s_toDegrees_1(LinesGraphicItem__uget_theta(this))
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_setFulcrumPoint_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    LinesGraphicItem__uset_fulcrumPoint(this, l_point)
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_paint_5__pOOOII%(this%, p_g%, p_canvasAngle%, p_dimension%, p_x%, p_y%)
    Local l_g%, l_canvasAngle%, l_dimension%, l_x%, l_y%, l_graphics%, jt_0%, l_tempPointVector%
    Local jt_1%, l_size%, l_firstPoint%, l_index%, jfirst_N82275%, l_secondPoint%, jt_2%, l_e%
    l_g = p_g
    l_canvasAngle = p_canvasAngle
    l_dimension = p_dimension
    l_x = p_x
    l_y = p_y
    Repeat
        l_graphics = l_g
        jm_setColor_1__hO(l_graphics, LinesGraphicItem__u_getColor_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setStroke_1__hO(l_graphics, BasicStroke__new_1(l_x))
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (jm_isActive_0(this) <> 0)
        If jt_0 Then
            jt_0 = (LinesGraphicItem__uget_currentMousePoint(this) <> 0)
        EndIf
        If jt_0 Then
            jm_add_1__hO(jm_getPoints_0(LinesGraphicItem__uget_points(this)), LinesGraphicItem__uget_currentMousePoint(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_tempPointVector = jm_doTransforms_3__hUOU(PointsUtil__s_getInstance_0(), jm_getPoints_0(LinesGraphicItem__uget_points(this)), l_canvasAngle, jm_createXY_2__hII(PointFactory__s_getInstance_0(), jm_getWidth_0(l_dimension), jm_getHeight_0(l_dimension)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = (jm_isActive_0(this) <> 0)
        If jt_1 Then
            jt_1 = (LinesGraphicItem__uget_currentMousePoint(this) <> 0)
        EndIf
        If jt_1 Then
            LinesGraphicItem__uset_currentMousePoint(this, jm_removeAt_1__hI(jm_getPoints_0(LinesGraphicItem__uget_points(this)), (jm_getSize_0(LinesGraphicItem__uget_points(this)) - 1)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_size = jm_size_0(l_tempPointVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_firstPoint = 0
        If (l_size > 0) Then
            l_firstPoint = jm_get_1__hI(l_tempPointVector, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_index = 1
        jfirst_N82275 = 1
        Repeat
            If (Not jfirst_N82275) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N82275 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_secondPoint = jm_get_1__hI(l_tempPointVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawLine_4__hIIII(l_graphics, (((jm_getX_0(l_firstPoint) * l_x)) - (jidiv(l_x, 4))), (((jm_getY_0(l_firstPoint) * l_y)) - (jidiv(l_y, 4))), (((jm_getX_0(l_secondPoint) * l_x)) - (jidiv(l_x, 4))), (((jm_getY_0(l_secondPoint) * l_y)) - (jidiv(l_y, 4))))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_firstPoint = l_secondPoint
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_Exception))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(LinesGraphicItem__uget_logUtil(this), jgetf_EXCEPTION(LinesGraphicItem__uget_commonStrings(this)), this, jr_str(jls_2b4ac83c9b6710eb), l_e)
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
Function LinesGraphicItem__m_toDom_1__pO%(this%, p_canvasDom%)
    Local l_canvasDom%
    l_canvasDom = p_canvasDom
    Return jm_toDom_2__hOU(PointsDomUtil__s_getInstance_0(), l_canvasDom, jm_getPoints_0(LinesGraphicItem__uget_points(this)))
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_isValid_0%(this%)
    Return jm_isValid_0(LinesGraphicItem__uget_points(this))
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_getPointsInterface_0%(this%)
    Return LinesGraphicItem__uget_points(this)
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_setPointsInterface_1__pO%(this%, p_points%)
    Local l_points%
    l_points = p_points
    LinesGraphicItem__uset_points(this, l_points)
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_getColor_0%(this%)
    Return LinesGraphicItem__uget_color(this)
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_setColor_1__pO%(this%, p_color%)
    Local l_color%
    l_color = p_color
    LinesGraphicItem__uset_color(this, l_color)
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_mouseClicked_3__pOII%(this%, p_mouseEvent%, p_x%, p_y%)
    Local l_mouseEvent%, l_x%, l_y%, l_mousePoint%, l_point%, jt_0%, l_e%
    l_mouseEvent = p_mouseEvent
    l_x = p_x
    l_y = p_y
    Repeat
        l_mousePoint = jm_createXY_2__hII(PointFactory__s_getInstance_0(), jgetf_x(jm_getPoint_0(l_mouseEvent)), jgetf_y(jm_getPoint_0(l_mouseEvent)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If ((((jm_getModifiers_0(l_mouseEvent) And jgetf_BUTTON1_MASK(l_mouseEvent)))) = jgetf_BUTTON1_MASK(l_mouseEvent)) Then
            l_point = jm_createXY_2__hII(PointFactory__s_getInstance_0(), jidiv(jm_getX_0(l_mousePoint), l_x), jidiv(jm_getY_0(l_mousePoint), l_y))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_concat(jr_str(jls_a8ae1318c3183fc5), jm_toString_0(l_point)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addPoint_1__hO(this, l_point)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf ((((jm_getModifiers_0(l_mouseEvent) And jgetf_BUTTON3_MASK(l_mouseEvent)))) = jgetf_BUTTON3_MASK(l_mouseEvent)) Then
            jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_str(jls_705ec9552c947a36))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_removePoint_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        LinesGraphicItem__uset_currentMousePoint(this, l_mousePoint)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(LinesGraphicItem__uget_logUtil(this), jgetf_EXCEPTION(LinesGraphicItem__uget_commonStrings(this)), this, jr_str(jls_2b4ac83c9b6710eb), l_e)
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
Function LinesGraphicItem__m_mouseEntered_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%
    l_mouseEvent = p_mouseEvent
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_mouseExited_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%
    l_mouseEvent = p_mouseEvent
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_mousePressed_3__pOII%(this%, p_mouseEvent%, p_xPixelsPerCell%, p_yPixelsPerCell%)
    Local l_mouseEvent%, l_xPixelsPerCell%, l_yPixelsPerCell%
    l_mouseEvent = p_mouseEvent
    l_xPixelsPerCell = p_xPixelsPerCell
    l_yPixelsPerCell = p_yPixelsPerCell
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_mouseReleased_3__pOII%(this%, p_mouseEvent%, p_xPixelsPerCell%, p_yPixelsPerCell%)
    Local l_mouseEvent%, l_xPixelsPerCell%, l_yPixelsPerCell%
    l_mouseEvent = p_mouseEvent
    l_xPixelsPerCell = p_xPixelsPerCell
    l_yPixelsPerCell = p_yPixelsPerCell
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_mouseDragged_3__pOII%(this%, p_mouseEvent%, p_xPixelsPerCell%, p_yPixelsPerCell%)
    Local l_mouseEvent%, l_xPixelsPerCell%, l_yPixelsPerCell%
    l_mouseEvent = p_mouseEvent
    l_xPixelsPerCell = p_xPixelsPerCell
    l_yPixelsPerCell = p_yPixelsPerCell
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_mouseMoved_3__pOII%(this%, p_mouseEvent%, p_x%, p_y%)
    Local l_mouseEvent%, l_x%, l_y%, l_mousePoint%, l_point%, jt_0%, l_e%
    l_mouseEvent = p_mouseEvent
    l_x = p_x
    l_y = p_y
    Repeat
        l_mousePoint = jm_createXY_2__hII(PointFactory__s_getInstance_0(), jgetf_x(jm_getPoint_0(l_mouseEvent)), jgetf_y(jm_getPoint_0(l_mouseEvent)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_point = jm_createXY_2__hII(PointFactory__s_getInstance_0(), jidiv(jm_getX_0(l_mousePoint), l_x), jidiv(jm_getY_0(l_mousePoint), l_y))
        If (jexc <> 0) Then
            Exit
        EndIf
        LinesGraphicItem__uset_currentMousePoint(this, l_point)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(LinesGraphicItem__uget_logUtil(this), jgetf_EXCEPTION(LinesGraphicItem__uget_commonStrings(this)), this, jr_str(jls_2b4ac83c9b6710eb), l_e)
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
Function LinesGraphicItem__m_keyPressed_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%, l_keyCode%, jt_0%, l_e%
    l_keyEvent = p_keyEvent
    Repeat
        l_keyCode = jm_getKeyCode_0(l_keyEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_keyCode = jgetf_VK_ESCAPE(l_keyEvent)) Then
            jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_str(jls_43c7582c40594c3f))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_deactivate_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_keyCode = jgetf_VK_UP(l_keyEvent)) Then
            jm_translate_2__hII(this, 0, ($FFFFFFFF))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_keyCode = jgetf_VK_DOWN(l_keyEvent)) Then
            jm_translate_2__hII(this, 0, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_keyCode = jgetf_VK_LEFT(l_keyEvent)) Then
            jm_translate_2__hII(this, ($FFFFFFFF), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_keyCode = jgetf_VK_RIGHT(l_keyEvent)) Then
            jm_translate_2__hII(this, 1, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_put_4__hSOUU(LinesGraphicItem__uget_logUtil(this), jgetf_EXCEPTION(LinesGraphicItem__uget_commonStrings(this)), this, jgetf_KEY_PRESSED(LinesGraphicItem__uget_gameInputStrings(this)), l_e)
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
Function LinesGraphicItem__m_keyReleased_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    Return 0
    Return 0
End Function
Function LinesGraphicItem__m_keyTyped_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    Return 0
    Return 0
End Function
; jstr jls_2676d7b68ff2c97c "rect"
; jstr jls_2b4ac83c9b6710eb "mouseMoved"
; jstr jls_43c7582c40594c3f "Deactivated"
; jstr jls_55c595cfb7a5cc3b "Line Tool"
; jstr jls_6daab5407abbc472 "addPoint"
; jstr jls_705ec9552c947a36 "Line Point Removed"
; jstr jls_78805a221a988e79 "image"
; jstr jls_7f186a29a017f168 "Lines node does not contain a line"
; jstr jls_909ba4ad2bda46b1 "arc"
; jstr jls_a87deb01c5f539e6 "char"
; jstr jls_a8ae1318c3183fc5 "Line Point Added: "
; jstr jls_b45cffe084dd3d20 "string"
; jstr jls_bb1df51399442257 "Translating: "

