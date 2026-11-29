; jpackage org.allbinary.game.combat.damage
; jclass PtsDamageFloaters extends DamageFloaters
; jfield PtsDamageFloaters basicSetColorUtil layerInterface lastDamage lastDamageString lastDamageStringSizeArray circularIndexUtil primitiveLongUtil myRandomFactory
Global PtsDamageFloaters__sinit% = 0
Global PtsDamageFloaters__sv_basicColorArrayIndexer% = 0
Function PtsDamageFloaters__sget_basicColorArrayIndexer%()
    PtsDamageFloaters__clinit()
    Return PtsDamageFloaters__sv_basicColorArrayIndexer
    Return 0
End Function
Function PtsDamageFloaters__sset_basicColorArrayIndexer%(v%)
    PtsDamageFloaters__clinit()
    PtsDamageFloaters__sv_basicColorArrayIndexer = v
    Return v
    Return 0
End Function
Function PtsDamageFloaters__clinit%()
    Local jt_0%
    If (PtsDamageFloaters__sinit <> 0) Then
        Return 0
    EndIf
    PtsDamageFloaters__sinit = 1
    DamageFloaters__clinit()
    jt_0 = jr_newArray(4)
    jr_aput(jt_0, 0, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    jr_aput(jt_0, 1, jgetf_RED(BasicColorFactory__s_getInstance_0()))
    jr_aput(jt_0, 2, jgetf_YELLOW(BasicColorFactory__s_getInstance_0()))
    jr_aput(jt_0, 3, jgetf_BLUE(BasicColorFactory__s_getInstance_0()))
    PtsDamageFloaters__sv_basicColorArrayIndexer = BasicColorArrayIndexer__new_1(jt_0)
    Return 0
    Return 0
End Function
Function PtsDamageFloaters__initFields%(this%)
    PtsDamageFloaters__uset_basicSetColorUtil(this, BasicColorSetUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PtsDamageFloaters__uset_lastDamage(this, jr_newArray(5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PtsDamageFloaters__uset_lastDamageString(this, jr_newArray2(5, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PtsDamageFloaters__uset_lastDamageStringSizeArray(this, jr_newArray(5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PtsDamageFloaters__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PtsDamageFloaters__uset_myRandomFactory(this, MyRandomFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PtsDamageFloaters__init_1%(this%, p_layerInterface%)
    Local l_layerInterface%, l_CHAR_ARRAY%, l_index%, jfirst_N70656%
    l_layerInterface = p_layerInterface
    DamageFloaters__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PtsDamageFloaters__initFields(this)
    PtsDamageFloaters__uset_primitiveLongUtil(this, PrimitiveLongUtil__s_createPowerOfTen_1__hI(100000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PtsDamageFloaters__uset_layerInterface(this, l_layerInterface)
    l_CHAR_ARRAY = jm_getZeroCharArray_0(CharArrayFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(PtsDamageFloaters__uget_lastDamageString(this)) - 1)
    jfirst_N70656 = 1
    Repeat
        If (Not jfirst_N70656) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N70656 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jr_aset(PtsDamageFloaters__uget_lastDamageString(this), l_index, l_CHAR_ARRAY)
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
Function PtsDamageFloaters__new_1%(p_layerInterface%)
    Local this%
    PtsDamageFloaters__clinit()
    this = jnew(jcid_PtsDamageFloaters, jsize_PtsDamageFloaters)
    PtsDamageFloaters__init_1(this, p_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PtsDamageFloaters__m_add_1__pI%(this%, p_damage%)
    Local l_damage%, l_index%
    l_damage = p_damage
    l_index = jm_getIndex_0(PtsDamageFloaters__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(PtsDamageFloaters__uget_lastDamage(this), l_index, l_damage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(PtsDamageFloaters__uget_lastDamageString(this), l_index, jm_getCharArray_1__hI(PtsDamageFloaters__uget_primitiveLongUtil(this), jr_aget(PtsDamageFloaters__uget_lastDamage(this), l_index)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(PtsDamageFloaters__uget_lastDamageStringSizeArray(this), l_index, jm_getCurrentTotalDigits_0(PtsDamageFloaters__uget_primitiveLongUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_next_0(PtsDamageFloaters__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PtsDamageFloaters__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_viewPosition%, l_x%, l_y%, l_index%, jfirst_N71316%, l_delta%
    l_graphics = p_graphics
    l_viewPosition = jm_getViewPosition_0(PtsDamageFloaters__uget_layerInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_x = jm_getX_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getY_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(PtsDamageFloaters__uget_lastDamage(this)) - 1)
    jfirst_N71316 = 1
    Repeat
        If (Not jfirst_N71316) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N71316 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        If (jr_aget(PtsDamageFloaters__uget_lastDamage(this), l_index) <> 0) Then
            l_delta = (10 * ((l_index + 2)))
            jm_setBasicColorP_2__hOU(PtsDamageFloaters__uget_basicSetColorUtil(this), l_graphics, jm_get_0(PtsDamageFloaters__sget_basicColorArrayIndexer()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawChars_6__hAIIIII(l_graphics, jr_aget(PtsDamageFloaters__uget_lastDamageString(this), l_index), 0, jr_aget(PtsDamageFloaters__uget_lastDamageStringSizeArray(this), l_index), (l_x - jm_getNextInt_1__hI(PtsDamageFloaters__uget_myRandomFactory(this), l_delta)), (l_y - l_delta), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_next_0(PtsDamageFloaters__sget_basicColorArrayIndexer())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jr_aset(PtsDamageFloaters__uget_lastDamage(this), l_index, 0)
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

