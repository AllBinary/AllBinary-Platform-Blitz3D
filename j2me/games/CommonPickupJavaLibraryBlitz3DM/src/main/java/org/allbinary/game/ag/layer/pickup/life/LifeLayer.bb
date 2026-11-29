; jpackage org.allbinary.game.ag.layer.pickup.life
; jclass LifeLayer extends AllBinaryLayer implements LifeVisitorInterface
Global LifeLayer__sinit% = 0
Function LifeLayer__clinit%()
    If (LifeLayer__sinit <> 0) Then
        Return 0
    EndIf
    LifeLayer__sinit = 1
    AllBinaryLayer__clinit()
    Return 0
    Return 0
End Function
Function LifeLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function LifeLayer__init_0%(this%)
    AllBinaryLayer__init_3(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), 0, 0), ViewPosition__s_getInstanceD_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LifeLayer__initFields(this)
    Return 0
    Return 0
End Function
Function LifeLayer__new_0%()
    Local this%
    LifeLayer__clinit()
    this = jnew(jcid_LifeLayer, jsize_LifeLayer)
    LifeLayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LifeLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function LifeLayer__m_visit_1__pO%(this%, p_lifeInterface%)
    Local l_lifeInterface%
    l_lifeInterface = p_lifeInterface
    jm_add_1__hI(l_lifeInterface, jr_i16(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

