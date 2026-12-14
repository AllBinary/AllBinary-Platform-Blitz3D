; jpackage org.allbinary.game.displayable.canvas
; jclass MyFormUtil extends Object
; jfield MyFormUtil logUtil commonStrings popupMenuRectangle
Global MyFormUtil__sinit% = 0
Global MyFormUtil__sv_instance% = 0
Function MyFormUtil__sget_instance%()
    MyFormUtil__clinit()
    Return MyFormUtil__sv_instance
    Return 0
End Function
Function MyFormUtil__sset_instance%(v%)
    MyFormUtil__clinit()
    MyFormUtil__sv_instance = v
    Return v
    Return 0
End Function
Function MyFormUtil__clinit%()
    If (MyFormUtil__sinit <> 0) Then
        Return 0
    EndIf
    MyFormUtil__sinit = 1
    Object__clinit()
    MyFormUtil__sv_instance = MyFormUtil__new_0()
    Return 0
    Return 0
End Function
Function MyFormUtil__initFields%(this%)
    MyFormUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFormUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFormUtil__uset_popupMenuRectangle(this, RectangleFactory__sget_SINGLETON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFormUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MyFormUtil__initFields(this)
    Return 0
End Function
Function MyFormUtil__new_0%()
    Local this%
    MyFormUtil__clinit()
    this = jnew(jcid_MyFormUtil, jsize_MyFormUtil)
    MyFormUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFormUtil__s_getInstance_0%()
    MyFormUtil__clinit()
    Return MyFormUtil__sget_instance()
    Return 0
    Return 0
End Function
Function MyFormUtil__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%, l_displayInfo%, l_features%, l_isOpenGL%, jt_0%, l_TOTAL_CHAR_WIDTH%
    Local l_width%, l_pointFactory%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_isOpenGL = jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((jm_isJOGL_0(SWTJOGLProcessor__s_getInstance_0()) <> 0) And (l_isOpenGL <> 0)) Then
        jt_0 = 2
    Else
        jt_0 = 3
    EndIf
    l_TOTAL_CHAR_WIDTH = jt_0
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int(l_font, l_TOTAL_CHAR_WIDTH)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pointFactory = PointFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getLastHeight_0(l_displayInfo) < 320) Then
        MyFormUtil__uset_popupMenuRectangle(this, Rectangle__new_3(jm_createXY_2__hII(l_pointFactory, 0, 25), l_width, (((jm_getHeight_0(l_font) * 4)) + 2)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        MyFormUtil__uset_popupMenuRectangle(this, Rectangle__new_3(jm_createXY_2__hII(l_pointFactory, 0, (jm_getLastHalfHeight_0(l_displayInfo) - 70)), l_width, ((jm_getHeight_0(l_font) * 5))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MyFormUtil__m_getPopupMenuRectangle_0%(this%)
    Return MyFormUtil__uget_popupMenuRectangle(this)
    Return 0
    Return 0
End Function

