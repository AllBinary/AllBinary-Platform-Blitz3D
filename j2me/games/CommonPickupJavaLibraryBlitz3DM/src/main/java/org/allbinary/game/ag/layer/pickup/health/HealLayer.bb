; jpackage org.allbinary.game.ag.layer.pickup.health
; jclass HealLayer extends AllBinaryLayer implements HealthVisitorInterface
Global HealLayer__sinit% = 0
Function HealLayer__clinit%()
    If (HealLayer__sinit <> 0) Then
        Return 0
    EndIf
    HealLayer__sinit = 1
    AllBinaryLayer__clinit()
    Return 0
    Return 0
End Function
Function HealLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function HealLayer__init_0%(this%)
    AllBinaryLayer__init_3(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), 0, 0), ViewPosition__s_getInstanceD_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealLayer__initFields(this)
    Return 0
    Return 0
End Function
Function HealLayer__new_0%()
    Local this%
    HealLayer__clinit()
    this = jnew(jcid_HealLayer, jsize_HealLayer)
    HealLayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function HealLayer__m_visit_1__pO%(this%, p_healthInterface%)
    Local l_healthInterface%
    l_healthInterface = p_healthInterface
    If (jm_isAlive_0(l_healthInterface) <> 0) Then
        jm_healMax_0(l_healthInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(HealLayer__uget_logUtil(this), jr_str(jls_fed3be9587fa3c68), this, jr_str(jls_9de70f6546b2452f))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_9de70f6546b2452f "visit"
; jstr jls_fed3be9587fa3c68 "Heal attempt on dead: Does not currently occur"

